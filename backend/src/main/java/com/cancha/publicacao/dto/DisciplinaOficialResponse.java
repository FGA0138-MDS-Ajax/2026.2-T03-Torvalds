package com.cancha.publicacao.dto;

import com.cancha.discipline.model.Disciplina;

/** Turma de que o Representante cuida. */
public record DisciplinaOficialResponse(Long id, String nome, String periodoLetivo) {

  public static DisciplinaOficialResponse de(Disciplina disciplina) {
    return new DisciplinaOficialResponse(
        disciplina.getId(), disciplina.getNome(), disciplina.getPeriodoLetivo());
  }
}
