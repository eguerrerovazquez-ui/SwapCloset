package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.MensajeRequest;
import es.safareyes.swapcloset.DTO.MensajeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MensajeService {
    MensajeResponse enviarMensaje(Integer idSolicitud, MensajeRequest request, Integer idEmisor, Integer idReceptor);

    Page<MensajeResponse> obtenerConversacion(Integer idPerfil1, Integer idPerfil2, Pageable pageable);
}