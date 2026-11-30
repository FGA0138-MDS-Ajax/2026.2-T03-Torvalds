package com.cancha.auth.dto;

import com.cancha.auth.model.Aluno;
import com.cancha.auth.model.Papel;
import com.cancha.auth.model.Usuario;

/** Dados públicos da conta autenticada, com o perfil de acesso e sem credenciais. */
public record UsuarioResponse(
    Long id, String nome, String email, String matriculaUnB, Papel papel) {

  public static UsuarioResponse de(Usuario usuario) {
    String matricula = usuario instanceof Aluno aluno ? aluno.getMatriculaUnB() : null;
    return new UsuarioResponse(
        usuario.getId(), usuario.getNome(), usuario.getEmail(), matricula, usuario.getPapel());
  }
}
