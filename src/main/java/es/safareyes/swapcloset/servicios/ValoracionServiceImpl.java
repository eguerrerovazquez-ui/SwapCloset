package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.request.ValoracionRequest;
import es.safareyes.swapcloset.DTO.response.ValoracionResponse;
import es.safareyes.swapcloset.excepciones.RecursosNoEncontrados;
import es.safareyes.swapcloset.modelos.Perfil;
import es.safareyes.swapcloset.modelos.Solicitud;
import es.safareyes.swapcloset.modelos.Valoracion;
import es.safareyes.swapcloset.repositorio.IPerfilRepository;
import es.safareyes.swapcloset.repositorio.ISolicitudRepository;
import es.safareyes.swapcloset.repositorio.IValoracionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
public class ValoracionServiceImpl implements ValoracionService {

    IValoracionRepository valoracionRepository;
    ISolicitudRepository solicitudRepository;
    IPerfilRepository perfilRepository;

    public ValoracionServiceImpl(IValoracionRepository valoracionRepository, ISolicitudRepository solicitudRepository, IPerfilRepository perfilRepository) {
        this.valoracionRepository = valoracionRepository;
        this.solicitudRepository = solicitudRepository;
        this.perfilRepository = perfilRepository;
    }

    @Override
    @Transactional
    public ValoracionResponse crearValoracion(Integer idSolicitud, ValoracionRequest request, Integer idPerfilValorado) {
        Solicitud solicitud = solicitudRepository.findById(idSolicitud).orElseThrow(() -> new RecursosNoEncontrados("Solicitud no encontrada con id: " + idSolicitud));
        Perfil perfilValorado = perfilRepository.findById(idPerfilValorado).orElseThrow(() -> new RecursosNoEncontrados("Perfil no encontrado con id: " + idPerfilValorado));

        Valoracion valoracion = new Valoracion();
        valoracion.setId_perfil(perfilValorado);
        valoracion.setId_solicitud(solicitud);
        valoracion.setPuntuacion(request.puntuacion());
        valoracion.setComentario(request.comentario());
        valoracion.setFecha(new Timestamp(System.currentTimeMillis()));

        Valoracion valoracionGuardada = valoracionRepository.save(valoracion);

        return new ValoracionResponse(
                valoracionGuardada.getId(),
                idSolicitud,
                idPerfilValorado,
                valoracionGuardada.getPuntuacion(),
                valoracionGuardada.getComentario(),
                valoracionGuardada.getFecha().toLocalDateTime()
        );
    }
}