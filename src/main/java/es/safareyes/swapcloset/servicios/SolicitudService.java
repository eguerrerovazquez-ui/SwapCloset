package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.request.SolicitudRequest;
import es.safareyes.swapcloset.DTO.response.SolicitudResponse;
import es.safareyes.swapcloset.modelos.Estados;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SolicitudService {
    SolicitudResponse crearSolicitud(SolicitudRequest solicitudRequest, Integer idPerfil);

    Page<SolicitudResponse> obtenerMisSolicitudes(Integer id, String bandeja, Estados estado, Pageable pageable);

    SolicitudResponse cambiarEstadoSolicitud(Integer id, String nuevoEstado);
}