package com.cancha.admin.dto;

import com.cancha.auth.model.Papel;
import jakarta.validation.constraints.NotNull;

/** Novo perfil da conta. Aceita os três perfis, inclusive o de Administrador. */
public record AlterarPapelRequest(@NotNull Papel papel) {}
