package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.request.MensajeRequest;
import es.safareyes.swapcloset.DTO.response.MensajeResponse;
import es.safareyes.swapcloset.excepciones.RecursosNoEncontrados;
import es.safareyes.swapcloset.modelos.Mensaje;
import es.safareyes.swapcloset.modelos.Perfil;
import es.safareyes.swapcloset.repositorio.IMensajeRepository;
import es.safareyes.swapcloset.repositorio.IPerfilRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;


@Service
public class MensajeServiceImpl implements MensajeService {

    IMensajeRepository mensajeRepository;
    IPerfilRepository perfilRepository;

    public MensajeServiceImpl(IMensajeRepository mensajeRepository, IPerfilRepository perfilRepository) {
        this.mensajeRepository = mensajeRepository;
        this.perfilRepository = perfilRepository;
    }


    @Override
    @Transactional
    public MensajeResponse enviarMensaje(Integer idSolicitud, MensajeRequest request, Integer idEmisor, Integer idReceptor) {
         Perfil emisor = perfilRepository.findById(idEmisor).orElseThrow(() -> new RecursosNoEncontrados("Perfil emisor no encontrado con id: " + idEmisor));
         Perfil receptor = perfilRepository.findById(idReceptor).orElseThrow(() -> new RecursosNoEncontrados("Perfil receptor no encontrado con id: " + idReceptor));

         Mensaje mensaje = new Mensaje();
         mensaje.setPerfile(emisor);
         mensaje.setPerfilr(receptor);
         if (request.contenido().isEmpty())
         {
             throw new RecursosNoEncontrados("El contenido del mensaje no puede estar vacío");
         }
         mensaje.setContenido(request.contenido());
         mensaje.setFeachaenvio(new Timestamp(System.currentTimeMillis()));

         Mensaje mensajeGuardado = mensajeRepository.save(mensaje);

         return new MensajeResponse(
                 mensajeGuardado.getId(),
                 emisor.getId(),
                 receptor.getId(),
                 mensajeGuardado.getFeachaenvio().toLocalDateTime(),
                 mensajeGuardado.getContenido()
         );
    }

    @Override
    public Page<MensajeResponse> obtenerConversacion(Integer idPerfil1, Integer idPerfil2, Pageable pageable) {
        Page<Mensaje> mensajes = mensajeRepository.findConversacion(idPerfil1, idPerfil2, pageable);
        return mensajes.map(mensaje -> new MensajeResponse(
                mensaje.getId(),
                mensaje.getPerfile().getId(),
                mensaje.getPerfilr().getId(),
                mensaje.getFeachaenvio().toLocalDateTime(),
                mensaje.getContenido()
        ));
    }
}