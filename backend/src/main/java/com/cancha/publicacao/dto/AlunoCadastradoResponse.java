package com.cancha.publicacao.dto;

import com.cancha.auth.model.Aluno;

/** Aluno cadastrado que o Representante pode matricular. Nunca traz a senha. */
public record AlunoCadastradoResponse(Long id, String nome, String email, String matriculaUnB) {

  public static AlunoCadastradoResponse de(Aluno aluno) {
    return new AlunoCadastradoResponse(
        aluno.getId(), aluno.getNome(), aluno.getEmail(), aluno.getMatriculaUnB());
  }
}
