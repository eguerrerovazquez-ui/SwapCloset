package es.safareyes.swapcloset.DTO.response;

public record CategoriaResponse(
        Integer id,
        String nombre,
        long prendasDisponibles
) {}