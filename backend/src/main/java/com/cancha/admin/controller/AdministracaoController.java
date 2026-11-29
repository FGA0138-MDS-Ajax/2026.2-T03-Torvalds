package com.cancha.admin.controller;

import com.cancha.admin.dto.AlterarAtivoRequest;
import com.cancha.admin.dto.AlterarPapelRequest;
import com.cancha.admin.dto.ContaResponse;
import com.cancha.admin.dto.DisciplinaAdminResponse;
import com.cancha.admin.dto.DisciplinaRequest;
import com.cancha.admin.dto.RepresentantesDaTurmaRequest;
import com.cancha.admin.service.AdministracaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Rotas do Administrador (US12). Todo {@code /admin/**} já exige o perfil no {@code
 * SecurityConfig}; o {@code @PreAuthorize} repete a regra junto do código.
 */
@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMINISTRADOR_SISTEMA')")
@Tag(name = "Administração")
public class AdministracaoController {

  private final AdministracaoService service;

  public AdministracaoController(AdministracaoService service) {
    this.service = service;
  }

  @GetMapping("/usuarios")
  @Operation(summary = "Lista todas as contas")
  public List<ContaResponse> listarContas() {
    return service.listarContas();
  }

  @PatchMapping("/usuarios/{id}/papel")
  @Operation(
      summary = "Altera o perfil de uma conta, inclusive para Administrador",
      description =
          "Quem deixa de ser Aluno perde a matrícula UnB, as matrículas, o progresso e as "
              + "anotações. Não vale para a própria conta (409).")
  public ContaResponse alterarPapel(
      @PathVariable Long id, @Valid @RequestBody AlterarPapelRequest pedido) {
    return service.alterarPapel(id, pedido.papel());
  }

  @PatchMapping("/usuarios/{id}/ativo")
  @Operation(summary = "Desativa ou reativa uma conta; conta desativada não entra")
  public ContaResponse alterarAtivo(
      @PathVariable Long id, @Valid @RequestBody AlterarAtivoRequest pedido) {
    return service.alterarAtivo(id, pedido.ativo());
  }

  @DeleteMapping("/usuarios/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Exclui uma conta")
  public void excluir(@PathVariable Long id) {
    service.excluir(id);
  }

  @GetMapping("/disciplinas")
  @Operation(summary = "Lista todas as disciplinas")
  public List<DisciplinaAdminResponse> listarDisciplinas() {
    return service.listarDisciplinas();
  }

  @PostMapping("/disciplinas")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Cria uma turma; depois escolha os Representantes dela")
  public DisciplinaAdminResponse criarDisciplina(@Valid @RequestBody DisciplinaRequest pedido) {
    return service.criarDisciplina(pedido);
  }

  @PutMapping("/disciplinas/{id}/representantes")
  @Operation(
      summary = "Define os Representantes que cuidam da turma",
      description = "A lista substitui a anterior; lista vazia tira todos. Só contas de Representante.")
  public DisciplinaAdminResponse definirRepresentantes(
      @PathVariable Long id, @Valid @RequestBody RepresentantesDaTurmaRequest pedido) {
    return service.definirRepresentantes(id, pedido.representanteIds());
  }

  @PutMapping("/disciplinas/{id}")
  @Operation(summary = "Edita o nome e o período de uma disciplina")
  public DisciplinaAdminResponse editarDisciplina(
      @PathVariable Long id, @Valid @RequestBody DisciplinaRequest pedido) {
    return service.editarDisciplina(id, pedido);
  }
}
