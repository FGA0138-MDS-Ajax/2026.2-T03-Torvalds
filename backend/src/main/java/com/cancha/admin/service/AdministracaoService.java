package com.cancha.admin.service;

import com.cancha.admin.dto.ContaResponse;
import com.cancha.admin.dto.DisciplinaAdminResponse;
import com.cancha.admin.dto.DisciplinaRequest;
import com.cancha.admin.exception.OperacaoNaoPermitidaException;
import com.cancha.auth.model.Papel;
import com.cancha.auth.model.Usuario;
import com.cancha.auth.repository.UsuarioRepository;
import com.cancha.auth.service.UsuarioAutenticado;
import com.cancha.common.exception.DadosInvalidosException;
import com.cancha.common.exception.RecursoNaoEncontradoException;
import com.cancha.discipline.model.Disciplina;
import com.cancha.discipline.repository.DisciplinaRepository;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Regras da US12: o Administrador lista contas, troca perfis, desativa, exclui e mantém as
 * disciplinas. Nenhuma operação vale para a própria conta, para que o sistema nunca fique sem
 * Administrador por engano.
 */
@Service
public class AdministracaoService {

  /** Tabela filha de cada perfil (herança por junção, V1 e V12). */
  private static final Map<Papel, String> TABELA_DO_PERFIL =
      Map.of(
          Papel.ALUNO, "aluno",
          Papel.REPRESENTANTE_ESCOLAR, "representante_escolar",
          Papel.ADMINISTRADOR_SISTEMA, "administrador_sistema");

  private final UsuarioRepository usuarios;
  private final DisciplinaRepository disciplinas;
  private final UsuarioAutenticado usuarioAutenticado;
  private final EntityManager entityManager;

  public AdministracaoService(
      UsuarioRepository usuarios,
      DisciplinaRepository disciplinas,
      UsuarioAutenticado usuarioAutenticado,
      EntityManager entityManager) {
    this.usuarios = usuarios;
    this.disciplinas = disciplinas;
    this.usuarioAutenticado = usuarioAutenticado;
    this.entityManager = entityManager;
  }

  @Transactional(readOnly = true)
  public List<ContaResponse> listarContas() {
    return usuarios.findAll(Sort.by("id")).stream().map(ContaResponse::de).toList();
  }

  /**
   * Troca o perfil da conta. A linha da tabela do perfil antigo é apagada e uma nova é criada na
   * do novo perfil; o id, o e-mail e a senha continuam os mesmos.
   *
   * <p>Quem deixa de ser Aluno perde o que só existe para alunos (matrícula UnB, matrículas nas
   * disciplinas, progresso nas entregas e anotações), porque essas tabelas apontam para {@code
   * aluno} com {@code ON DELETE CASCADE}. Quem passa a ser Aluno começa sem matrícula UnB e sem
   * disciplinas.
   */
  @Transactional
  public ContaResponse alterarPapel(Long id, Papel novoPapel) {
    proibirAPropriaConta(id, "Você não pode alterar o perfil da própria conta.");
    Usuario conta = buscar(id);
    Papel atual = conta.getPapel();
    if (atual == novoPapel) {
      return ContaResponse.de(conta);
    }

    // As mudanças são feitas em SQL porque o JPA não troca a subclasse de uma entidade.
    entityManager.flush();
    entityManager.clear();
    executar("DELETE FROM " + TABELA_DO_PERFIL.get(atual) + " WHERE id = ?1", id);
    if (atual == Papel.REPRESENTANTE_ESCOLAR) {
      // Deixa de cuidar das turmas que tinha.
      executar("DELETE FROM disciplina_representante WHERE representante_id = ?1", id);
    }
    executar("INSERT INTO " + TABELA_DO_PERFIL.get(novoPapel) + " (id) VALUES (?1)", id);
    entityManager
        .createNativeQuery("UPDATE usuario SET papel = ?1 WHERE id = ?2")
        .setParameter(1, novoPapel.name())
        .setParameter(2, id)
        .executeUpdate();
    entityManager.clear();
    return ContaResponse.de(buscar(id));
  }

  @Transactional
  public ContaResponse alterarAtivo(Long id, boolean ativo) {
    proibirAPropriaConta(id, "Você não pode desativar a própria conta.");
    Usuario conta = buscar(id);
    conta.setAtivo(ativo);
    return ContaResponse.de(conta);
  }

  /** Exclui a conta. O que é só dela é apagado; o que ela publicou fica, sem autor. */
  @Transactional
  public void excluir(Long id) {
    proibirAPropriaConta(id, "Você não pode excluir a própria conta.");
    usuarios.delete(buscar(id));
    // Grava já, para que um erro do banco apareça nesta chamada e não só no fim da transação.
    usuarios.flush();
  }

  @Transactional(readOnly = true)
  public List<DisciplinaAdminResponse> listarDisciplinas() {
    return disciplinas.findAll(Sort.by("periodoLetivo", "nome")).stream()
        .map(DisciplinaAdminResponse::de)
        .toList();
  }

  @Transactional
  public DisciplinaAdminResponse criarDisciplina(DisciplinaRequest pedido) {
    String nome = pedido.nome().trim();
    proibirDisciplinaRepetida(nome, pedido.periodoLetivo(), null);
    return DisciplinaAdminResponse.de(
        disciplinas.save(new Disciplina(nome, pedido.periodoLetivo())));
  }

  @Transactional
  public DisciplinaAdminResponse editarDisciplina(Long id, DisciplinaRequest pedido) {
    Disciplina disciplina = buscarDisciplina(id);
    String nome = pedido.nome().trim();
    proibirDisciplinaRepetida(nome, pedido.periodoLetivo(), id);
    disciplina.setNome(nome);
    disciplina.setPeriodoLetivo(pedido.periodoLetivo());
    return DisciplinaAdminResponse.de(disciplina);
  }

  /**
   * Define quem cuida da turma: a lista substitui a anterior. Toda conta da lista precisa ser
   * de Representante Escolar (400 se não for).
   */
  @Transactional
  public DisciplinaAdminResponse definirRepresentantes(Long id, List<Long> representanteIds) {
    Disciplina disciplina = buscarDisciplina(id);
    var escolhidos = new java.util.LinkedHashSet<Usuario>();
    for (Long representanteId : new java.util.LinkedHashSet<>(representanteIds)) {
      Usuario conta = buscar(representanteId);
      if (conta.getPapel() != Papel.REPRESENTANTE_ESCOLAR) {
        throw new DadosInvalidosException(
            conta.getNome() + " não é Representante Escolar.");
      }
      escolhidos.add(conta);
    }
    disciplina.getRepresentantes().clear();
    disciplina.getRepresentantes().addAll(escolhidos);
    return DisciplinaAdminResponse.de(disciplina);
  }

  private Disciplina buscarDisciplina(Long id) {
    return disciplinas
        .findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina não encontrada."));
  }

  private void proibirDisciplinaRepetida(String nome, String periodo, Long idAtual) {
    disciplinas
        .findByNomeAndPeriodoLetivo(nome, periodo)
        .filter(existente -> !existente.getId().equals(idAtual))
        .ifPresent(
            existente -> {
              throw new OperacaoNaoPermitidaException(
                  "Já existe uma disciplina com esse nome nesse período.");
            });
  }

  private void proibirAPropriaConta(Long id, String mensagem) {
    if (id.equals(usuarioAutenticado.id())) {
      throw new OperacaoNaoPermitidaException(mensagem);
    }
  }

  private Usuario buscar(Long id) {
    return usuarios
        .findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Conta não encontrada."));
  }

  private void executar(String sql, Long id) {
    entityManager.createNativeQuery(sql).setParameter(1, id).executeUpdate();
  }
}
