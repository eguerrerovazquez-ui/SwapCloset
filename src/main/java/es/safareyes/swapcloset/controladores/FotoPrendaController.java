package es.safareyes.swapcloset.controladores;

import es.safareyes.swapcloset.excepciones.RecursosNoEncontrados;
import es.safareyes.swapcloset.servicios.CloudinaryServiceImpl;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/fotoprenda")
public class FotoPrendaController {

    private CloudinaryServiceImpl cloudinaryServiceImpl;

    public FotoPrendaController(CloudinaryServiceImpl cloudinaryServiceImpl) {
        this.cloudinaryServiceImpl = cloudinaryServiceImpl;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String subir(
            @RequestParam("imagen") MultipartFile imagen){
        try{
        return cloudinaryServiceImpl.subir(imagen);
        }catch (IOException e){
            throw new RecursosNoEncontrados("Error al subir la imagen");
        }
    }

}