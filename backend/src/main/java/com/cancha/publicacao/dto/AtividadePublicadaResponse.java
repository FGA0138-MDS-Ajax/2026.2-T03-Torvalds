package com.cancha.publicacao.dto;

import com.cancha.agenda.model.Entrega;
import java.time.LocalDateTime;

/** Atividade vista pelo Representante; {@code minha} diz se ele pode editá-la. */
public record AtividadePublicadaResponse(
    Long id, String titulo, String descricao, String tipo, LocalDateTime prazo, boolean minha) {

  public static AtividadePublicadaResponse de(Entrega entrega, Long usuarioId) {
    return new AtividadePublicadaResponse(
        entrega.getId(),
        entrega.getTitulo(),
        entrega.getDescricao(),
        entrega.getTipo(),
        entrega.getPrazo(),
        entrega.getAutor() != null && entrega.getAutor().getId().equals(usuarioId));
  }
}
