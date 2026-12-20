package es.safareyes.swapcloset.DTO.response;

import es.safareyes.swapcloset.modelos.TipoEstilo;

public record EstiloResponse(
        Integer id,
        TipoEstilo tipo
) {}