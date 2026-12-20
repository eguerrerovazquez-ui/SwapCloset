package es.safareyes.swapcloset.servicios;

import org.springframework.web.multipart.MultipartFile;

public interface CloudinaryService {
    String subir(MultipartFile archivo);
}
