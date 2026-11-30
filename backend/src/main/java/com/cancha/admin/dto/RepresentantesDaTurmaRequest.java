package com.cancha.admin.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

/** Lista completa dos Representantes da turma; vazia tira todos. */
public record RepresentantesDaTurmaRequest(@NotNull List<@NotNull Long> representanteIds) {}
