package com.cancha.auth.service;

import com.cancha.auth.model.Administrador;
import com.cancha.auth.repository.AdministradorRepository;
import com.cancha.auth.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Cria o primeiro Administrador ao iniciar a API, a partir das variáveis de ambiente
 * {@code CANCHA_ADMIN_EMAIL}, {@code CANCHA_ADMIN_SENHA} e, opcionalmente, {@code
 * CANCHA_ADMIN_NOME}. Assim nenhuma senha de administrador fica no repositório.
 *
 * <p>Só age quando ainda não existe nenhum Administrador. Sem as variáveis, não faz nada.
 */
@Component
public class PrimeiroAdministrador implements ApplicationRunner {

  private static final Logger log = LoggerFactory.getLogger(PrimeiroAdministrador.class);
  private static final int TAMANHO_MINIMO_DA_SENHA = 8;

  private final AdministradorRepository administradores;
  private final UsuarioRepository usuarios;
  private final String email;
  private final String senha;
  private final String nome;
  private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  public PrimeiroAdministrador(
      AdministradorRepository administradores,
      UsuarioRepository usuarios,
      @Value("${cancha.admin.email:}") String email,
      @Value("${cancha.admin.senha:}") String senha,
      @Value("${cancha.admin.nome:Administrador}") String nome) {
    this.administradores = administradores;
    this.usuarios = usuarios;
    this.email = email == null ? "" : email.trim();
    this.senha = senha == null ? "" : senha;
    this.nome = nome == null || nome.isBlank() ? "Administrador" : nome.trim();
  }

  @Override
  @Transactional
  public void run(ApplicationArguments args) {
    criarSeNecessario();
  }

  /** Cria o Administrador quando as variáveis estão definidas e ainda não há nenhum. */
  @Transactional
  public boolean criarSeNecessario() {
    if (email.isEmpty() || senha.isEmpty()) {
      return false;
    }
    if (administradores.count() > 0) {
      return false;
    }
    if (senha.length() < TAMANHO_MINIMO_DA_SENHA) {
      log.warn(
          "CANCHA_ADMIN_SENHA tem menos de {} caracteres; o primeiro Administrador não foi criado.",
          TAMANHO_MINIMO_DA_SENHA);
      return false;
    }
    if (usuarios.existsByEmail(email)) {
      log.warn(
          "O e-mail de CANCHA_ADMIN_EMAIL já pertence a outra conta; "
              + "o primeiro Administrador não foi criado.");
      return false;
    }

    administradores.save(new Administrador(nome, email, passwordEncoder.encode(senha)));
    log.info("Primeiro Administrador criado a partir das variáveis de ambiente.");
    return true;
  }
}
