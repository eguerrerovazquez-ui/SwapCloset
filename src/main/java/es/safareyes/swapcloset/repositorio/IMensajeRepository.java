package es.safareyes.swapcloset.repositorio;

import es.safareyes.swapcloset.modelos.Mensaje;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IMensajeRepository extends JpaRepository<Mensaje, Integer> {
    @Query(value = """
                    SELECT
                        m.contenido
                    FROM Mensaje m
                    WHERE (m.id_perfilE = :idA AND m.id_perfilR = :idB)
                       OR (m.id_perfilE = :idB AND m.id_perfilR = :idA)
                    ORDER BY m.fechaEnvio ASC;
                    """,nativeQuery = true)
    List<Object[]> mensajes(@Param("idA")Integer idA, @Param("idB")Integer idB);

    @Query("SELECT m FROM Mensaje m WHERE (m.perfile.id = :idPerfil1 AND m.perfilr.id = :idPerfil2) OR (m.perfile.id = :idPerfil2 AND m.perfilr.id = :idPerfil1) ORDER BY m.feachaenvio ASC")
    Page<Mensaje> findConversacion(@Param("idPerfil1") Integer idPerfil1, @Param("idPerfil2") Integer idPerfil2, Pageable pageable);
}

