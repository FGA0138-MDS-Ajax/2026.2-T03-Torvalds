package com.cancha.publicacao.dto;

import com.cancha.discipline.model.Matricula;
import java.time.LocalDate;

/** Aluno matriculado numa turma, como o Representante o vê. Nunca traz a senha. */
public record AlunoDaTurmaResponse(
    Long id, String nome, String email, String matriculaUnB, LocalDate dataMatricula) {

  public static AlunoDaTurmaResponse de(Matricula matricula) {
    var aluno = matricula.getAluno();
    return new AlunoDaTurmaResponse(
        aluno.getId(),
        aluno.getNome(),
        aluno.getEmail(),
        aluno.getMatriculaUnB(),
        matricula.getDataMatricula());
  }
}
