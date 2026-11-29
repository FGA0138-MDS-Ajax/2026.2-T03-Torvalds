package com.cancha.publicacao.controller;

import com.cancha.auth.service.UsuarioAutenticado;
import com.cancha.publicacao.dto.AlunoCadastradoResponse;
import com.cancha.publicacao.dto.AlunoDaTurmaResponse;
import com.cancha.publicacao.dto.MatricularAlunoRequest;
import com.cancha.publicacao.dto.AtividadePublicadaResponse;
import com.cancha.publicacao.dto.AtividadeRequest;
import com.cancha.publicacao.dto.DisciplinaOficialResponse;
import com.cancha.publicacao.dto.DisciplinaParaPublicarResponse;
import com.cancha.publicacao.dto.MaterialPublicadoResponse;
import com.cancha.publicacao.dto.MaterialRequest;
import com.cancha.publicacao.service.PublicacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Rotas do Representante Escolar (US11), sempre nas turmas que o Administrador lhe deu. Aluno e
 * Administrador recebem 403. Os alunos continuam
 * vendo o que foi publicado pelas rotas de sempre (atividades e conteúdos da disciplina).
 */
@RestController
@PreAuthorize("hasRole('REPRESENTANTE_ESCOLAR')")
@Tag(name = "Publicação (Representante)")
public class PublicacaoController {

  private final PublicacaoService service;
  private final UsuarioAutenticado usuario;

  public PublicacaoController(PublicacaoService service, UsuarioAutenticado usuario) {
    this.service = service;
    this.usuario = usuario;
  }

  @GetMapping("/representante/disciplinas")
  @Operation(
      summary = "Lista as turmas de que o Representante cuida")
  public List<DisciplinaOficialResponse> listarDisciplinas() {
    return service.listarDisciplinas(usuario.id());
  }

  @GetMapping("/representante/disciplinas/{disciplinaId}/alunos")
  @Operation(summary = "Lista os alunos matriculados na turma")
  public List<AlunoDaTurmaResponse> listarAlunos(@PathVariable Long disciplinaId) {
    return service.listarAlunos(disciplinaId, usuario.id());
  }

  @GetMapping("/representante/alunos")
  @Operation(summary = "Lista os alunos cadastrados (ativos), para escolher quem matricular")
  public List<AlunoCadastradoResponse> listarAlunosCadastrados() {
    return service.listarAlunosCadastrados();
  }

  @PostMapping("/representante/disciplinas/{disciplinaId}/alunos")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(
      summary = "Matricula um aluno na turma",
      description = "O aluno passa a ver a turma ao entrar. 409 se ele já estiver nela.")
  public AlunoDaTurmaResponse matricularAluno(
      @PathVariable Long disciplinaId, @Valid @RequestBody MatricularAlunoRequest pedido) {
    return service.matricularAluno(disciplinaId, pedido.alunoId(), usuario.id());
  }

  @DeleteMapping("/representante/disciplinas/{disciplinaId}/alunos/{alunoId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(
      summary = "Tira um aluno da turma",
      description = "Apaga a matrícula e o progresso dele na turma.")
  public void removerAluno(@PathVariable Long disciplinaId, @PathVariable Long alunoId) {
    service.removerAluno(disciplinaId, alunoId, usuario.id());
  }

  @GetMapping("/representante/disciplinas/{disciplinaId}")
  @Operation(
      summary = "Mostra o código, as atividades e os materiais de uma turma do Representante",
      description = "Cada item traz \"minha\": true quando foi publicado por quem pede.")
  public DisciplinaParaPublicarResponse detalhar(@PathVariable Long disciplinaId) {
    return service.detalhar(disciplinaId, usuario.id());
  }

  @PostMapping("/disciplinas/{disciplinaId}/atividades")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Publica uma atividade numa turma do Representante")
  public AtividadePublicadaResponse publicarAtividade(
      @PathVariable Long disciplinaId, @Valid @RequestBody AtividadeRequest pedido) {
    return service.publicarAtividade(disciplinaId, pedido, usuario.id());
  }

  @PutMapping("/atividades/{id}")
  @Operation(summary = "Edita uma atividade publicada pelo próprio Representante")
  public AtividadePublicadaResponse editarAtividade(
      @PathVariable Long id, @Valid @RequestBody AtividadeRequest pedido) {
    return service.editarAtividade(id, pedido, usuario.id());
  }

  @DeleteMapping("/atividades/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Exclui uma atividade publicada pelo próprio Representante")
  public void excluirAtividade(@PathVariable Long id) {
    service.excluirAtividade(id, usuario.id());
  }

  @PostMapping("/disciplinas/{disciplinaId}/conteudos")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Publica um material numa turma do Representante")
  public MaterialPublicadoResponse publicarMaterial(
      @PathVariable Long disciplinaId, @Valid @RequestBody MaterialRequest pedido) {
    return service.publicarMaterial(disciplinaId, pedido, usuario.id());
  }

  @PutMapping("/conteudos/{id}")
  @Operation(summary = "Edita um material publicado pelo próprio Representante")
  public MaterialPublicadoResponse editarMaterial(
      @PathVariable Long id, @Valid @RequestBody MaterialRequest pedido) {
    return service.editarMaterial(id, pedido, usuario.id());
  }

  @DeleteMapping("/conteudos/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Exclui um material publicado pelo próprio Representante")
  public void excluirMaterial(@PathVariable Long id) {
    service.excluirMaterial(id, usuario.id());
  }
}
