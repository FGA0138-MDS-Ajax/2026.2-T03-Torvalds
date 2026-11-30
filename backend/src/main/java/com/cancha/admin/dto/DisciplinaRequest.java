package com.cancha.admin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Nome e período letivo (ex.: 2026.2) de uma disciplina. */
public record DisciplinaRequest(
    @NotBlank @Size(max = 120) String nome,
    @NotBlank @Pattern(regexp = "[0-9]{4}\\.[12]", message = "Use o formato AAAA.1 ou AAAA.2.")
        String periodoLetivo) {}
