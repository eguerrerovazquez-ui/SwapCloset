package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.ValoracionRequest;
import es.safareyes.swapcloset.DTO.ValoracionResponse;

public interface ValoracionService {
    ValoracionResponse crearValoracion(Integer idSolicitud, ValoracionRequest request, Integer idPerfilValorado);
}