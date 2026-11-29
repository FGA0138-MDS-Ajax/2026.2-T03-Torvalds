package com.cancha.publicacao.dto;

import jakarta.validation.constraints.NotNull;

/** Aluno que o Representante coloca na turma. */
public record MatricularAlunoRequest(@NotNull Long alunoId) {}
