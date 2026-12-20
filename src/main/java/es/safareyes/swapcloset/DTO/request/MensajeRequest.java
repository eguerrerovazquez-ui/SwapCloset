package es.safareyes.swapcloset.DTO.request;

import jakarta.validation.constraints.NotBlank;

public record MensajeRequest(@NotBlank String contenido) {}