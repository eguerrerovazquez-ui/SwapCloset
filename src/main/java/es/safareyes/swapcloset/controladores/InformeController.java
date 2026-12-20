package es.safareyes.swapcloset.controladores;

import es.safareyes.swapcloset.DTO.response.InformeActividadResponse;
import es.safareyes.swapcloset.servicios.InformeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/informes")
public class InformeController {

    private final InformeService informeService;

    public InformeController(InformeService informeService) {
        this.informeService = informeService;
    }

    @GetMapping("/actividad")
    public ResponseEntity<List<InformeActividadResponse>> obtenerActividad(
            @RequestParam(required = false) String desde,
            @RequestParam(required = false) String hasta) {
        return ResponseEntity.ok(informeService.obtenerActividad(desde, hasta));
    }
}