package com.cancha.auth.security;

import com.cancha.auth.model.Usuario;
import com.cancha.auth.repository.UsuarioRepository;
import java.util.List;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

/**
 * Confere, a cada requisição, a conta dona do token. O perfil vem do banco, não da claim
 * "papel": assim a troca de perfil e a desativação feitas pelo Administrador (US12) valem na hora,
 * sem esperar o token expirar. Conta excluída ou desativada recebe 401.
 */
@Component
public class ContaDoToken implements Converter<Jwt, AbstractAuthenticationToken> {

  private final UsuarioRepository usuarios;

  public ContaDoToken(UsuarioRepository usuarios) {
    this.usuarios = usuarios;
  }

  @Override
  public AbstractAuthenticationToken convert(Jwt jwt) {
    Usuario conta =
        usuarios
            .findById(idDoToken(jwt))
            .orElseThrow(() -> new InvalidBearerTokenException("Conta não encontrada."));
    if (!conta.isAtivo()) {
      throw new DisabledException("Conta desativada.");
    }
    return new JwtAuthenticationToken(
        jwt,
        List.of(new SimpleGrantedAuthority(conta.getPapel().autoridade())),
        jwt.getSubject());
  }

  private static Long idDoToken(Jwt jwt) {
    try {
      long id = Long.parseLong(jwt.getSubject());
      if (id > 0) {
        return id;
      }
    } catch (NumberFormatException ignorado) {
      // tratado abaixo
    }
    throw new InvalidBearerTokenException("Identificação do usuário inválida.");
  }
}
