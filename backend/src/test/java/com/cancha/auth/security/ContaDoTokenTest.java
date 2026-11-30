package com.cancha.auth.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.cancha.auth.model.RepresentanteEscolar;
import com.cancha.auth.repository.UsuarioRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;

/** A conta do token é conferida no banco a cada requisição (#223). */
class ContaDoTokenTest {

  private final UsuarioRepository usuarios = mock(UsuarioRepository.class);
  private final ContaDoToken conversor = new ContaDoToken(usuarios);

  private static Jwt token(String subject) {
    return Jwt.withTokenValue("t").header("alg", "HS256").subject(subject).claim("papel", "ALUNO")
        .build();
  }

  @Test
  void usaOPerfilDoBancoENaoOdoToken() {
    when(usuarios.findById(7L))
        .thenReturn(Optional.of(new RepresentanteEscolar("Rep", "rep@cancha.test", "hash")));

    var autenticacao = conversor.convert(token("7"));

    assertThat(autenticacao.getAuthorities())
        .extracting(GrantedAuthority::getAuthority)
        .containsExactly("ROLE_REPRESENTANTE_ESCOLAR");
    assertThat(autenticacao.getName()).isEqualTo("7");
  }

  @Test
  void recusaContaDesativadaOuInexistente() {
    var desativada = new RepresentanteEscolar("Rep", "rep@cancha.test", "hash");
    desativada.setAtivo(false);
    when(usuarios.findById(7L)).thenReturn(Optional.of(desativada));
    when(usuarios.findById(8L)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> conversor.convert(token("7"))).isInstanceOf(DisabledException.class);
    assertThatThrownBy(() -> conversor.convert(token("8")))
        .isInstanceOf(InvalidBearerTokenException.class);
  }

  @Test
  void recusaIdentificacaoInvalida() {
    assertThatThrownBy(() -> conversor.convert(token("abc")))
        .isInstanceOf(InvalidBearerTokenException.class);
    assertThatThrownBy(() -> conversor.convert(token("0")))
        .isInstanceOf(InvalidBearerTokenException.class);
  }
}
