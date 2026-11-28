package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.SolicitudRequest;
import es.safareyes.swapcloset.DTO.SolicitudResponse;
import es.safareyes.swapcloset.modelos.Estados;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SolicitudService {
    SolicitudResponse crearSolicitud(SolicitudRequest solicitudRequest, Integer idPerfil);

    Page<SolicitudResponse> obtenerMisSolicitudes(Integer id, String bandeja, Estados estado, Pageable pageable);

    SolicitudResponse cambiarEstadoSolicitud(Integer id, String nuevoEstado);
}