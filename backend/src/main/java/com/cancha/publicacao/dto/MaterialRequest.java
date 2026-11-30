package com.cancha.publicacao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Material que o Representante publica ou edita. O endereço precisa começar com http:// ou
 * https://, porque o aluno o abre numa nova aba (assim não entra um "javascript:").
 */
public record MaterialRequest(
    @NotBlank @Size(max = 120) String titulo,
    @NotBlank @Size(max = 50) String tipo,
    @NotBlank
        @Size(max = 2048)
        @Pattern(regexp = "https?://\\S+", message = "Informe um endereço que comece com http:// ou https://.")
        String urlOuArquivo) {}
