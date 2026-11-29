package com.cancha.publicacao.dto;

import com.cancha.discipline.model.Conteudo;
import java.time.LocalDate;

/** Material visto pelo Representante; {@code minha} diz se ele pode editá-lo. */
public record MaterialPublicadoResponse(
    Long id,
    String titulo,
    String tipo,
    String urlOuArquivo,
    LocalDate dataPublicacao,
    boolean minha) {

  public static MaterialPublicadoResponse de(Conteudo conteudo, Long usuarioId) {
    return new MaterialPublicadoResponse(
        conteudo.getId(),
        conteudo.getTitulo(),
        conteudo.getTipo(),
        conteudo.getUrlOuArquivo(),
        conteudo.getDataPublicacao(),
        conteudo.getAutor() != null && conteudo.getAutor().getId().equals(usuarioId));
  }
}
