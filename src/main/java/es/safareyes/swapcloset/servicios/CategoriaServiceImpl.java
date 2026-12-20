package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.response.CategoriaResponse;
import es.safareyes.swapcloset.repositorio.ICategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    ICategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(ICategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<CategoriaResponse> obtenerTodasConConteo() {
        return categoriaRepository.findAllConConteo();
    }
}