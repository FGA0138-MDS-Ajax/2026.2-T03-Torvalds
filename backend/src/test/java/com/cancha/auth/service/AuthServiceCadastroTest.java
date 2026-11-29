package com.cancha.auth.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.cancha.auth.dto.CadastroRequest;
import com.cancha.auth.exception.CadastroDuplicadoException;
import com.cancha.auth.model.Aluno;
import com.cancha.auth.model.Papel;
import com.cancha.auth.model.RepresentanteEscolar;
import com.cancha.auth.repository.AlunoRepository;
import com.cancha.auth.repository.UsuarioRepository;
import com.cancha.auth.security.JwtService;
import com.cancha.discipline.model.Disciplina;
import com.cancha.discipline.repository.DisciplinaRepository;
import com.cancha.discipline.repository.MatriculaRepository;
import java.sql.SQLException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;

class AuthServiceCadastroTest {

  private final AlunoRepository alunos = mock(AlunoRepository.class);
  private final DisciplinaRepository disciplinas = mock(DisciplinaRepository.class);
  private final MatriculaRepository matriculas = mock(MatriculaRepository.class);
  private final UsuarioRepository usuarios = mock(UsuarioRepository.class);
  private final AuthService service =
      new AuthService(
          alunos,
          usuarios,
          disciplinas,
          matriculas,
          mock(JwtService.class),
          mock(UsuarioAutenticado.class));

  @BeforeEach
  void prepararCadastro() {
    when(usuarios.existsByEmail("novo@cancha.test")).thenReturn(false);
    when(alunos.existsByMatriculaUnB("260000099")).thenReturn(false);
    when(disciplinas.findByNomeIn(anyCollection())).thenReturn(disciplinasDeExemplo());
  }

  @Test
  void falhaExplicitamenteSeDisciplinasDeExemploEstaoAusentes() {
    when(disciplinas.findByNomeIn(anyCollection())).thenReturn(List.of());

    assertThatThrownBy(() -> service.cadastrar(request("260000099")))
        .isInstanceOf(IllegalStateException.class)
        .hasMessageContaining("cinco disciplinas de exemplo");
  }

  @Test
  void conflitoDeUnicidadeNoBancoRetornaErroDeCadastroDuplicado() {
    var causa = new SQLException("duplicate key", "23505");
    when(alunos.saveAndFlush(any(Aluno.class)))
        .thenThrow(new DataIntegrityViolationException("duplicate key", causa));

    assertThatThrownBy(() -> service.cadastrar(request("260000099")))
        .isInstanceOf(CadastroDuplicadoException.class)
        .hasMessageContaining("já cadastrados");
  }

  @Test
  void violacaoDeIntegridadeQueNaoEhUnicidadeContinuaComoErroDoBanco() {
    var causa = new SQLException("foreign key", "23503");
    var erro = new DataIntegrityViolationException("foreign key", causa);
    when(alunos.saveAndFlush(any(Aluno.class))).thenThrow(erro);

    assertThatThrownBy(() -> service.cadastrar(request("260000099"))).isSameAs(erro);
  }

  @Test
  void servicoRecusaPerfilAdministradorMesmoSemPassarPelaValidacao() {
    var pedido =
        new CadastroRequest(
            "Novo Admin",
            "novo@cancha.test",
            "senha-segura-123",
            "senha-segura-123",
            null,
            Papel.ADMINISTRADOR_SISTEMA);

    assertThatThrownBy(() -> service.cadastrar(pedido))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void conflitoDeUnicidadeNoCadastroDeRepresentanteRetornaErroDeCadastroDuplicado() {
    var causa = new SQLException("duplicate key", "23505");
    when(usuarios.saveAndFlush(any(RepresentanteEscolar.class)))
        .thenThrow(new DataIntegrityViolationException("duplicate key", causa));

    assertThatThrownBy(() -> service.cadastrar(representante()))
        .isInstanceOf(CadastroDuplicadoException.class);
  }

  @Test
  void outraViolacaoNoCadastroDeRepresentanteContinuaComoErroDoBanco() {
    var erro =
        new DataIntegrityViolationException("foreign key", new SQLException("fk", "23503"));
    when(usuarios.saveAndFlush(any(RepresentanteEscolar.class))).thenThrow(erro);

    assertThatThrownBy(() -> service.cadastrar(representante())).isSameAs(erro);
  }

  private CadastroRequest representante() {
    return new CadastroRequest(
        "Nova Representante",
        "novo@cancha.test",
        "senha-segura-123",
        "senha-segura-123",
        null,
        Papel.REPRESENTANTE_ESCOLAR);
  }

  private CadastroRequest request(String matriculaUnB) {
    return new CadastroRequest(
        "Novo Aluno",
        "novo@cancha.test",
        "senha-segura-123",
        "senha-segura-123",
        matriculaUnB);
  }

  private List<Disciplina> disciplinasDeExemplo() {
    return List.of(
        new Disciplina("Compiladores", "2026.2"),
        new Disciplina("Gestão e Produção da Qualidade", "2026.2"),
        new Disciplina("Projeto Integrador em Engenharia", "2026.2"),
        new Disciplina("Teoria dos Números", "2026.2"),
        new Disciplina("Métodos de Desenvolvimento de Software", "2026.2"));
  }
}
