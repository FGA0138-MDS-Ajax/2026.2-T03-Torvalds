package com.cancha.auth.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/** Responsável por manter contas, perfis e disciplinas (US12). */
@Entity
@DiscriminatorValue("ADMINISTRADOR_SISTEMA")
@Table(name = "administrador_sistema")
public class Administrador extends Usuario {

  protected Administrador() {}

  public Administrador(String nome, String email, String senhaHash) {
    super(nome, email, senhaHash);
  }

  @Override
  public Papel getPapel() {
    return Papel.ADMINISTRADOR_SISTEMA;
  }
}
