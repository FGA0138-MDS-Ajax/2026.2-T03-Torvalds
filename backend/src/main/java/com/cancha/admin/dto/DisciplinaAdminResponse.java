package com.cancha.admin.dto;

import com.cancha.discipline.model.Disciplina;
import java.util.Comparator;
import java.util.List;

/** Turma como o Administrador a vê, com os Representantes que cuidam dela. */
public record DisciplinaAdminResponse(
    Long id, String nome, String periodoLetivo, List<RepresentanteResumo> representantes) {

  /** Representante de uma turma. */
  public record RepresentanteResumo(Long id, String nome, String email) {}

  public static DisciplinaAdminResponse de(Disciplina disciplina) {
    return new DisciplinaAdminResponse(
        disciplina.getId(),
        disciplina.getNome(),
        disciplina.getPeriodoLetivo(),
        disciplina.getRepresentantes().stream()
            .map(r -> new RepresentanteResumo(r.getId(), r.getNome(), r.getEmail()))
            .sorted(Comparator.comparing(RepresentanteResumo::nome))
            .toList());
  }
}
