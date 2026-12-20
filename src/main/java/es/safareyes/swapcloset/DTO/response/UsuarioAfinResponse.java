package es.safareyes.swapcloset.DTO.response;

import java.math.BigDecimal;

public record UsuarioAfinResponse(
        Integer idUsuario,
        Integer idPerfil,
        String nombre,
        BigDecimal reputacion,
        long estilosEnComun
) {}