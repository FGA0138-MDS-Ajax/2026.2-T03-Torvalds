package com.cancha.auth.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/** Preposto da instituição que publica entregas e materiais nas disciplinas (US11). */
@Entity
@DiscriminatorValue("REPRESENTANTE_ESCOLAR")
@Table(name = "representante_escolar")
public class RepresentanteEscolar extends Usuario {

  protected RepresentanteEscolar() {}

  public RepresentanteEscolar(String nome, String email, String senhaHash) {
    super(nome, email, senhaHash);
  }

  @Override
  public Papel getPapel() {
    return Papel.REPRESENTANTE_ESCOLAR;
  }
}
