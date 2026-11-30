package com.cancha.auth.dto;

import com.cancha.auth.model.Papel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.Objects;

/**
 * Dados públicos para criar uma conta. O {@code papel} escolhe o perfil: Aluno (padrão, quando
 * omitido) ou Representante Escolar. O perfil Administrador não pode ser escolhido no cadastro
 * (US13a, #222).
 */
public record CadastroRequest(
    @NotBlank @Size(max = 120) String nome,
    @NotBlank @Email @Size(max = 160) String email,
    @NotBlank @Size(min = 8, max = 72) String senha,
    @NotBlank String confirmacaoSenha,
    @Pattern(regexp = "(?:[0-9]{9})?") String matriculaUnB,
    Papel papel) {

  /** Cadastro de aluno, para quem não informa o perfil. */
  public CadastroRequest(
      String nome, String email, String senha, String confirmacaoSenha, String matriculaUnB) {
    this(nome, email, senha, confirmacaoSenha, matriculaUnB, null);
  }

  /** Perfil escolhido; sem escolha, a conta é de aluno. */
  public Papel papelEscolhido() {
    return papel == null ? Papel.ALUNO : papel;
  }

  @AssertTrue(message = "O perfil Administrador não pode ser escolhido no cadastro.")
  @JsonIgnore
  public boolean isPapelPermitido() {
    return papelEscolhido() != Papel.ADMINISTRADOR_SISTEMA;
  }

  @AssertTrue(message = "A matrícula UnB só pode ser informada no perfil Aluno.")
  @JsonIgnore
  public boolean isMatriculaSoDeAluno() {
    return papelEscolhido() == Papel.ALUNO || matriculaUnB == null || matriculaUnB.isEmpty();
  }

  @AssertTrue(message = "A senha deve ser igual à confirmação.")
  @JsonIgnore
  public boolean isSenhaConfirmada() {
    return Objects.equals(senha, confirmacaoSenha);
  }
}
