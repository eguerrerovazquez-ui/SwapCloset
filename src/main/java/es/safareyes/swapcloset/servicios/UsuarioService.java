package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.request.UsuarioRequest;
import es.safareyes.swapcloset.DTO.response.UsuarioResponse;
import es.safareyes.swapcloset.DTO.response.UsuariosAfinesResponse;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse obtenerPerfilPublico(Integer id);

    UsuarioResponse actualizacionDePerfil(Integer id, UsuarioRequest request );

    List<UsuariosAfinesResponse> obtenerUsuariosAfines(Integer id);
}