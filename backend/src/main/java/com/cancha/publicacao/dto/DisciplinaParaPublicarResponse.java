package com.cancha.publicacao.dto;

import java.util.List;

/** Turma do Representante com tudo o que já foi publicado nela. */
public record DisciplinaParaPublicarResponse(
    Long id,
    String nome,
    String periodoLetivo,
    List<AtividadePublicadaResponse> atividades,
    List<MaterialPublicadoResponse> materiais) {}
