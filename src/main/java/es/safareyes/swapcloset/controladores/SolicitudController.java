package es.safareyes.swapcloset.controladores;

import es.safareyes.swapcloset.DTO.request.MensajeRequest;
import es.safareyes.swapcloset.DTO.request.SolicitudRequest;
import es.safareyes.swapcloset.DTO.request.ValoracionRequest;
import es.safareyes.swapcloset.DTO.response.MensajeResponse;
import es.safareyes.swapcloset.DTO.response.SolicitudResponse;
import es.safareyes.swapcloset.DTO.response.ValoracionResponse;
import es.safareyes.swapcloset.modelos.Estados;
import es.safareyes.swapcloset.servicios.MensajeService;
import es.safareyes.swapcloset.servicios.SolicitudService;
import es.safareyes.swapcloset.servicios.ValoracionService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;
    private final MensajeService mensajeService;
    private final ValoracionService valoracionService;

    public SolicitudController(SolicitudService solicitudService, MensajeService mensajeService, ValoracionService valoracionService) {
        this.solicitudService = solicitudService;
        this.mensajeService = mensajeService;
        this.valoracionService = valoracionService;
    }

    @PostMapping
    public ResponseEntity<SolicitudResponse> crearSolicitud(@RequestBody SolicitudRequest solicitudRequest, @RequestParam Integer idPerfil) {
        SolicitudResponse nueva = solicitudService.crearSolicitud(solicitudRequest, idPerfil);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    @GetMapping
    public ResponseEntity<Page<SolicitudResponse>> obtenerMisSolicitudes(
            @RequestParam Integer idPerfil,
            @RequestParam(required = false) String bandeja,
            @RequestParam(required = false) Estados estado,
            @ParameterObject Pageable pageable
    ) {
        Page<SolicitudResponse> solicitudes = solicitudService.obtenerMisSolicitudes(idPerfil, bandeja, estado, pageable);
        return ResponseEntity.ok(solicitudes);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<SolicitudResponse> cambiarEstadoSolicitud(
            @PathVariable Integer id,
            @RequestParam String nuevoEstado
    ) {
        return ResponseEntity.ok(solicitudService.cambiarEstadoSolicitud(id, nuevoEstado));
    }

    @PostMapping("/{id}/mensaje")
    public ResponseEntity<MensajeResponse> enviarMensaje(
            @PathVariable Integer id,
            @RequestBody MensajeRequest request,
            @RequestParam Integer idReceptor,
            @RequestParam Integer idEmisor
    ){
        MensajeResponse nuevo = mensajeService.enviarMensaje(id, request, idReceptor, idEmisor);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }


    @GetMapping("/{id}/mensajes")
    public ResponseEntity<Page<MensajeResponse>> obtenerConversacion(
            @PathVariable Integer id,
            @RequestParam Integer idPerfil1,
            @RequestParam Integer idPerfil2,
            @ParameterObject Pageable pageable
    ){
        Page<MensajeResponse> mensajes = mensajeService.obtenerConversacion(idPerfil1, idPerfil2, pageable);
        return ResponseEntity.ok(mensajes);
    }

    @PostMapping("/{id}/valoraciones")
    public ResponseEntity<ValoracionResponse> crearValoracion(
            @PathVariable Integer id,
            @RequestBody ValoracionRequest request,
            @RequestParam Integer idPerfilValorado
    ){
        ValoracionResponse nueva = valoracionService.crearValoracion(id, request, idPerfilValorado);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }
}