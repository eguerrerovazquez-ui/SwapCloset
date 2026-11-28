package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.InformeActividadResponse;
import java.util.List;

public interface InformeService {
    List<InformeActividadResponse> obtenerActividad(String desde, String hasta);
}