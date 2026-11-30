package com.cancha.auth.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.cancha.auth.model.Administrador;
import com.cancha.auth.repository.AdministradorRepository;
import com.cancha.auth.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/** Regras da criação do primeiro Administrador pelas variáveis de ambiente (#213). */
class PrimeiroAdministradorTest {

  private final AdministradorRepository administradores = mock(AdministradorRepository.class);
  private final UsuarioRepository usuarios = mock(UsuarioRepository.class);

  private PrimeiroAdministrador com(String email, String senha) {
    return new PrimeiroAdministrador(administradores, usuarios, email, senha, "Admin");
  }

  @Test
  void criaOAdministradorComASenhaEmHash() {
    when(administradores.count()).thenReturn(0L);
    when(usuarios.existsByEmail("admin@cancha.test")).thenReturn(false);

    assertThat(com("admin@cancha.test", "senha-forte-123").criarSeNecessario()).isTrue();

    var salvo = ArgumentCaptor.forClass(Administrador.class);
    verify(administradores).save(salvo.capture());
    assertThat(salvo.getValue().getEmail()).isEqualTo("admin@cancha.test");
    assertThat(salvo.getValue().getSenhaHash()).isNotEqualTo("senha-forte-123");
    assertThat(
            new BCryptPasswordEncoder().matches("senha-forte-123", salvo.getValue().getSenhaHash()))
        .isTrue();
  }

  @Test
  void naoFazNadaSemAsVariaveis() {
    assertThat(com("", "").criarSeNecessario()).isFalse();
    assertThat(com("admin@cancha.test", "").criarSeNecessario()).isFalse();
    verify(administradores, never()).save(any());
  }

  @Test
  void naoCriaOutroQuandoJaExisteAdministrador() {
    when(administradores.count()).thenReturn(1L);

    assertThat(com("admin@cancha.test", "senha-forte-123").criarSeNecessario()).isFalse();
    verify(administradores, never()).save(any());
  }

  @Test
  void naoCriaComSenhaCurta() {
    when(administradores.count()).thenReturn(0L);

    assertThat(com("admin@cancha.test", "curta").criarSeNecessario()).isFalse();
    verify(administradores, never()).save(any());
  }

  @Test
  void naoCriaQuandoOEmailJaEhDeOutraConta() {
    when(administradores.count()).thenReturn(0L);
    when(usuarios.existsByEmail("aluno1@cancha.test")).thenReturn(true);

    assertThat(com("aluno1@cancha.test", "senha-forte-123").criarSeNecessario()).isFalse();
    verify(administradores, never()).save(any());
  }
}
