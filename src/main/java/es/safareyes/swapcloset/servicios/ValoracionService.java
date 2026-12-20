package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.request.ValoracionRequest;
import es.safareyes.swapcloset.DTO.response.ValoracionResponse;

public interface ValoracionService {
    ValoracionResponse crearValoracion(Integer idSolicitud, ValoracionRequest request, Integer idPerfilValorado);
}