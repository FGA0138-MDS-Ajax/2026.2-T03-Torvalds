package com.cancha.discipline.exception;

/** O aluno já está matriculado na turma do código; vira HTTP 409. */
public class JaNaTurmaException extends RuntimeException {
  public JaNaTurmaException(String mensagem) {
    super(mensagem);
  }
}
