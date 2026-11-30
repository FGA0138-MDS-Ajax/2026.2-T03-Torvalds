package com.cancha.admin.dto;

import com.cancha.auth.model.Aluno;
import com.cancha.auth.model.Papel;
import com.cancha.auth.model.Usuario;

/** Conta como o Administrador a vê. Nunca inclui a senha. */
public record ContaResponse(
    Long id, String nome, String email, String matriculaUnB, Papel papel, boolean ativo) {

  public static ContaResponse de(Usuario usuario) {
    String matricula = usuario instanceof Aluno aluno ? aluno.getMatriculaUnB() : null;
    return new ContaResponse(
        usuario.getId(),
        usuario.getNome(),
        usuario.getEmail(),
        matricula,
        usuario.getPapel(),
        usuario.isAtivo());
  }
}
