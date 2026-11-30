package com.cancha.auth.service;

import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

/** Identifica a conta da requisição pelo subject do JWT, qualquer que seja o perfil. */
@Component
public class UsuarioAutenticado {

  /** Id da conta dona do token da requisição em andamento. */
  public Long id() {
    var autenticacao = SecurityContextHolder.getContext().getAuthentication();
    if (!(autenticacao instanceof JwtAuthenticationToken jwt) || !jwt.isAuthenticated()) {
      throw new AuthenticationCredentialsNotFoundException("Usuário não autenticado.");
    }
    try {
      long id = Long.parseLong(jwt.getToken().getSubject());
      if (id <= 0) {
        throw new NumberFormatException();
      }
      return id;
    } catch (NumberFormatException exception) {
      throw new AuthenticationCredentialsNotFoundException(
          "Identificação do usuário inválida.", exception);
    }
  }
}
