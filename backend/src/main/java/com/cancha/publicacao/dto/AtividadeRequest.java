package com.cancha.publicacao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/** Atividade (entrega) que o Representante publica ou edita. */
public record AtividadeRequest(
    @NotBlank @Size(max = 120) String titulo,
    @Size(max = 2000) String descricao,
    @NotBlank @Size(max = 50) String tipo,
    @NotNull LocalDateTime prazo) {}
