package es.safareyes.swapcloset.DTO.request;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank String nombre
) {}