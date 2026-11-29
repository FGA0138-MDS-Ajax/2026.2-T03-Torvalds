package com.cancha.publicacao.service;

import com.cancha.agenda.model.Entrega;
import com.cancha.agenda.repository.EntregaRepository;
import com.cancha.auth.model.Usuario;
import com.cancha.auth.repository.UsuarioRepository;
import com.cancha.common.exception.RecursoNaoEncontradoException;
import com.cancha.discipline.model.Conteudo;
import com.cancha.discipline.model.Disciplina;
import com.cancha.discipline.repository.ConteudoRepository;
import com.cancha.discipline.repository.DisciplinaRepository;
import com.cancha.discipline.repository.MatriculaRepository;
import com.cancha.auth.model.Aluno;
import com.cancha.auth.repository.AlunoRepository;
import com.cancha.discipline.exception.JaNaTurmaException;
import com.cancha.discipline.model.Matricula;
import com.cancha.publicacao.dto.AlunoCadastradoResponse;
import org.springframework.data.domain.Sort;
import com.cancha.agenda.repository.ProgressoAtividadeRepository;
import com.cancha.publicacao.dto.AlunoDaTurmaResponse;
import com.cancha.publicacao.dto.AtividadePublicadaResponse;
import com.cancha.publicacao.dto.AtividadeRequest;
import com.cancha.publicacao.dto.DisciplinaOficialResponse;
import com.cancha.publicacao.dto.DisciplinaParaPublicarResponse;
import com.cancha.publicacao.dto.MaterialPublicadoResponse;
import com.cancha.publicacao.dto.MaterialRequest;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Regras da US11. O Representante cuida só das turmas que o Administrador lhe deu: nelas publica
 * atividades e materiais, edita ou exclui o que ele mesmo publicou, e matricula ou tira alunos
 * (escolhendo entre os alunos cadastrados). O que veio da carga de exemplo não tem autor, então
 * ninguém o altera por aqui.
 */
@Service
public class PublicacaoService {

  private final DisciplinaRepository disciplinas;
  private final EntregaRepository entregas;
  private final ConteudoRepository conteudos;
  private final UsuarioRepository usuarios;
  private final MatriculaRepository matriculas;
  private final ProgressoAtividadeRepository progressos;
  private final AlunoRepository alunos;

  public PublicacaoService(
      DisciplinaRepository disciplinas,
      EntregaRepository entregas,
      ConteudoRepository conteudos,
      UsuarioRepository usuarios,
      MatriculaRepository matriculas,
      ProgressoAtividadeRepository progressos,
      AlunoRepository alunos) {
    this.disciplinas = disciplinas;
    this.entregas = entregas;
    this.conteudos = conteudos;
    this.usuarios = usuarios;
    this.matriculas = matriculas;
    this.progressos = progressos;
    this.alunos = alunos;
  }

  @Transactional(readOnly = true)
  public List<DisciplinaOficialResponse> listarDisciplinas(Long usuarioId) {
    return disciplinas.listarDoRepresentante(usuarioId).stream()
        .map(DisciplinaOficialResponse::de)
        .toList();
  }

  @Transactional(readOnly = true)
  public DisciplinaParaPublicarResponse detalhar(Long disciplinaId, Long usuarioId) {
    Disciplina disciplina = daTurma(disciplinaId, usuarioId);
    var atividades =
        entregas.findByDisciplina_Id(disciplinaId).stream()
            .sorted(Comparator.comparing(Entrega::getPrazo))
            .map(entrega -> AtividadePublicadaResponse.de(entrega, usuarioId))
            .toList();
    var materiais =
        conteudos.listarDaDisciplina(disciplinaId).stream()
            .map(conteudo -> MaterialPublicadoResponse.de(conteudo, usuarioId))
            .toList();
    return new DisciplinaParaPublicarResponse(
        disciplina.getId(),
        disciplina.getNome(),
        disciplina.getPeriodoLetivo(),
        atividades,
        materiais);
  }

  @Transactional
  public AtividadePublicadaResponse publicarAtividade(
      Long disciplinaId, AtividadeRequest pedido, Long usuarioId) {
    var entrega =
        new Entrega(
            daTurma(disciplinaId, usuarioId),
            pedido.titulo().trim(),
            semTextoVazio(pedido.descricao()),
            pedido.tipo().trim(),
            pedido.prazo());
    entrega.setAutor(autor(usuarioId));
    return AtividadePublicadaResponse.de(entregas.save(entrega), usuarioId);
  }

  @Transactional
  public AtividadePublicadaResponse editarAtividade(
      Long id, AtividadeRequest pedido, Long usuarioId) {
    Entrega entrega = atividadeDoAutor(id, usuarioId);
    entrega.setTitulo(pedido.titulo().trim());
    entrega.setDescricao(semTextoVazio(pedido.descricao()));
    entrega.setTipo(pedido.tipo().trim());
    entrega.setPrazo(pedido.prazo());
    return AtividadePublicadaResponse.de(entrega, usuarioId);
  }

  /** Exclui a atividade; o progresso dos alunos nela vai junto (ON DELETE CASCADE). */
  @Transactional
  public void excluirAtividade(Long id, Long usuarioId) {
    entregas.delete(atividadeDoAutor(id, usuarioId));
    entregas.flush();
  }

  @Transactional
  public MaterialPublicadoResponse publicarMaterial(
      Long disciplinaId, MaterialRequest pedido, Long usuarioId) {
    var conteudo =
        new Conteudo(
            daTurma(disciplinaId, usuarioId),
            pedido.titulo().trim(),
            pedido.tipo().trim(),
            pedido.urlOuArquivo().trim(),
            LocalDate.now());
    conteudo.setAutor(autor(usuarioId));
    return MaterialPublicadoResponse.de(conteudos.save(conteudo), usuarioId);
  }

  @Transactional
  public MaterialPublicadoResponse editarMaterial(Long id, MaterialRequest pedido, Long usuarioId) {
    Conteudo conteudo = materialDoAutor(id, usuarioId);
    conteudo.setTitulo(pedido.titulo().trim());
    conteudo.setTipo(pedido.tipo().trim());
    conteudo.setUrlOuArquivo(pedido.urlOuArquivo().trim());
    return MaterialPublicadoResponse.de(conteudo, usuarioId);
  }

  @Transactional
  public void excluirMaterial(Long id, Long usuarioId) {
    conteudos.delete(materialDoAutor(id, usuarioId));
    conteudos.flush();
  }

  /** Alunos matriculados na turma, em ordem alfabética. */
  @Transactional(readOnly = true)
  public List<AlunoDaTurmaResponse> listarAlunos(Long disciplinaId, Long usuarioId) {
    daTurma(disciplinaId, usuarioId);
    return matriculas.listarDaDisciplinaComAluno(disciplinaId).stream()
        .map(AlunoDaTurmaResponse::de)
        .toList();
  }

  /** Todos os alunos ativos cadastrados, em ordem alfabética, para escolher quem matricular. */
  @Transactional(readOnly = true)
  public List<AlunoCadastradoResponse> listarAlunosCadastrados() {
    return alunos.findAll(Sort.by("nome")).stream()
        .filter(Aluno::isAtivo)
        .map(AlunoCadastradoResponse::de)
        .toList();
  }

  /**
   * Matricula o aluno na turma; ele passa a vê-la ao entrar. Conta que não é de aluno ativo dá
   * 404; aluno que já está na turma, 409.
   */
  @Transactional
  public AlunoDaTurmaResponse matricularAluno(Long disciplinaId, Long alunoId, Long usuarioId) {
    Disciplina disciplina = daTurma(disciplinaId, usuarioId);
    Aluno aluno =
        alunos
            .findById(alunoId)
            .filter(Aluno::isAtivo)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));
    if (matriculas.existsByAluno_IdAndDisciplina_Id(alunoId, disciplinaId)) {
      throw new JaNaTurmaException(aluno.getNome() + " já está na turma.");
    }
    return AlunoDaTurmaResponse.de(matriculas.save(new Matricula(aluno, disciplina)));
  }

  /** Tira o aluno da turma: some a matrícula, e com ela o progresso dele nas atividades dela. */
  @Transactional
  public void removerAluno(Long disciplinaId, Long alunoId, Long usuarioId) {
    daTurma(disciplinaId, usuarioId);
    var matricula =
        matriculas
            .findByAluno_IdAndDisciplina_Id(alunoId, disciplinaId)
            .orElseThrow(
                () -> new RecursoNaoEncontradoException("Esse aluno não está na turma."));
    matriculas.delete(matricula);
    progressos.deleteAll(progressos.findByAluno_IdAndEntrega_Disciplina_Id(alunoId, disciplinaId));
    matriculas.flush();
  }

  /** A turma existe (404) e o Administrador a deu a este Representante (403). */
  private Disciplina daTurma(Long disciplinaId, Long usuarioId) {
    Disciplina disciplina =
        disciplinas
            .findById(disciplinaId)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina não encontrada."));
    if (!disciplina.temRepresentante(usuarioId)) {
      throw new AccessDeniedException("Você não é Representante desta turma.");
    }
    return disciplina;
  }

  private Entrega atividadeDoAutor(Long id, Long usuarioId) {
    Entrega entrega =
        entregas
            .findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Atividade não encontrada."));
    exigirAutor(entrega.getAutor(), usuarioId);
    daTurma(entrega.getDisciplina().getId(), usuarioId);
    return entrega;
  }

  private Conteudo materialDoAutor(Long id, Long usuarioId) {
    Conteudo conteudo =
        conteudos
            .findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Material não encontrado."));
    exigirAutor(conteudo.getAutor(), usuarioId);
    daTurma(conteudo.getDisciplina().getId(), usuarioId);
    return conteudo;
  }

  private static void exigirAutor(Usuario autor, Long usuarioId) {
    if (autor == null || !autor.getId().equals(usuarioId)) {
      throw new AccessDeniedException("Você só pode alterar o que você mesmo publicou.");
    }
  }

  private Usuario autor(Long usuarioId) {
    return usuarios.getReferenceById(usuarioId);
  }

  private static String semTextoVazio(String texto) {
    return texto == null || texto.isBlank() ? null : texto.trim();
  }
}
