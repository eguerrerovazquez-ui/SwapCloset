package es.safareyes.swapcloset.repositorio;

import es.safareyes.swapcloset.modelos.Estados;
import es.safareyes.swapcloset.modelos.EstadosMensajes;
import es.safareyes.swapcloset.modelos.Prenda;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IPrendaRepository extends JpaRepository<Prenda, Integer>, JpaSpecificationExecutor<Prenda> {

    List<Prenda> findByEstado(EstadosMensajes estado);

    @Query(value = """
                    select p.id, f.url, u.nombre, v.puntuacion from prenda p
                    left join fotoprenda f
                    on p.id = f.id_prenda
                    left join perfil pe
                    on pe.id = p.id_perfil
                    left join usuario u
                    on u.id = pe.id_usuario
                    left join valoracion v\s
                    on pe.id = v.id_perfil
                    where p.id = :id
                """, nativeQuery = true)
    List<Object[]> detalleDePrenda(@Param("id")Integer id);

    @Query(value = """
    SELECT c.nombre                          AS categoria,
           TO_CHAR(p.fechaAlta, 'YYYY-MM')   AS mes,
           COUNT(*)                          AS total
    FROM prenda p
    JOIN prenda_categoria pc ON pc.id_prenda = p.id
    JOIN categoria c         ON c.id = pc.id_categoria
    GROUP BY c.nombre, TO_CHAR(p.fechaAlta, 'YYYY-MM')
    ORDER BY c.nombre, mes
    """, nativeQuery = true)
    List<Object[]> publicacionesPorCategoriaYMes();

    @EntityGraph(attributePaths = {"perfil", "perfil.id_usuario"})
    Optional<Prenda> findWithPerfilById(Integer id);


    @Modifying
    @Query(value = "INSERT INTO prenda_categoria (id_prenda, id_categoria) VALUES (:idPrenda, :idCategoria)", nativeQuery = true)
    void insertarPrendaCategoria(@Param("idPrenda") Integer idPrenda, @Param("idCategoria") Integer idCategoria);
}
