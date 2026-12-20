package es.safareyes.swapcloset.DTO.response;

import java.math.BigDecimal;

public record PropietarioResponse(
        Integer idUsuario,
        Integer idPerfil,
        String nombre,
        BigDecimal reputacion
) {}