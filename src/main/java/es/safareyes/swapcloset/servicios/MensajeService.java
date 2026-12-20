package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.request.MensajeRequest;
import es.safareyes.swapcloset.DTO.response.MensajeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MensajeService {
    MensajeResponse enviarMensaje(Integer idSolicitud, MensajeRequest request, Integer idEmisor, Integer idReceptor);

    Page<MensajeResponse> obtenerConversacion(Integer idPerfil1, Integer idPerfil2, Pageable pageable);
}