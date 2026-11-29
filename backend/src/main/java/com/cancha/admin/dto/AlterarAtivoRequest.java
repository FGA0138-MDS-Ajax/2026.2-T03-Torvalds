package com.cancha.admin.dto;

import jakarta.validation.constraints.NotNull;

/** {@code false} desativa a conta; {@code true} a reativa. */
public record AlterarAtivoRequest(@NotNull Boolean ativo) {}
