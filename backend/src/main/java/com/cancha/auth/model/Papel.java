package com.cancha.auth.model;

/**
 * Perfis de acesso (Documento de Visão, seção 4.2). Os nomes são os mesmos gravados na coluna
 * {@code usuario.papel} e viram a autoridade {@code ROLE_<papel>} no Spring Security.
 */
public enum Papel {
  ALUNO,
  REPRESENTANTE_ESCOLAR,
  ADMINISTRADOR_SISTEMA;

  /** Autoridade usada nas regras de acesso, por exemplo {@code ROLE_ALUNO}. */
  public String autoridade() {
    return "ROLE_" + name();
  }
}
