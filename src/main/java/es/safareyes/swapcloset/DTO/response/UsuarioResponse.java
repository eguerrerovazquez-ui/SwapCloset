package es.safareyes.swapcloset.DTO.response;

public record UsuarioResponse(
        Integer id,
        String nombre,
        PerfilResponse perfil
) {}