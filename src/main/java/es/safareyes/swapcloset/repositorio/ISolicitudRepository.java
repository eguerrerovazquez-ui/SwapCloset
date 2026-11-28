package es.safareyes.swapcloset.repositorio;

import es.safareyes.swapcloset.modelos.Solicitud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ISolicitudRepository extends JpaRepository<Solicitud, Integer> {
    @Query(value = """
                    SELECT tipo, estado, fechaCreacion
                    FROM Solicitud
                    WHERE id_perfil = :idPerfil
                    """, nativeQuery = true)
    List<Object[]> solicitudesEnCurso(@Param("idPerfil")Integer id);

    //Estos dos son para la consulta grande final

    @Query(value = """
    SELECT c.nombre                          AS categoria,
           TO_CHAR(s.fechaFin, 'YYYY-MM')    AS mes,
           COUNT(*)                          AS total
    FROM solicitud s
    JOIN prenda pr           ON pr.id_perfil = s.id_perfil
    JOIN prenda_categoria pc ON pc.id_prenda = pr.id
    JOIN categoria c         ON c.id = pc.id_categoria
    WHERE s.tipo = 'INTERCAMBIO'
      AND s.estado = 'FINALIZADA'
      AND s.fechaFin IS NOT NULL
    GROUP BY c.nombre, TO_CHAR(s.fechaFin, 'YYYY-MM')
    ORDER BY c.nombre, mes
    """, nativeQuery = true)
    List<Object[]> intercambiosPorCategoriaYMes();

    @Query(value = """
    SELECT c.nombre                          AS categoria,
           TO_CHAR(s.fechaFin, 'YYYY-MM')    AS mes,
           COUNT(*)                          AS total
    FROM solicitud s
    JOIN prenda pr           ON pr.id_perfil = s.id_perfil
    JOIN prenda_categoria pc ON pc.id_prenda = pr.id
    JOIN categoria c         ON c.id = pc.id_categoria
    WHERE s.tipo = 'PRESTAMO'
      AND s.estado = 'FINALIZADA'
      AND s.fechaFin IS NOT NULL
    GROUP BY c.nombre, TO_CHAR(s.fechaFin, 'YYYY-MM')
    ORDER BY c.nombre, mes
    """, nativeQuery = true)
    List<Object[]> prestamosPorCategoriaYMes();

    @Query("SELECT s FROM Solicitud s WHERE s.id_perfil.id = :idPerfil")
    Page<Solicitud> findByIdPerfil(@Param("idPerfil") Integer idPerfil, Pageable pageable);

    @Query("SELECT s FROM Solicitud s JOIN Prenda p ON p.id = :idPrendaSolicitada WHERE p.perfil.id = :idPerfil")
    Page<Solicitud> findSolicitudesRecibidas(@Param("idPerfil") Integer idPerfil, Pageable pageable);

    @Modifying
    @Query("UPDATE Solicitud s SET s.estado = 'RECHAZADA' WHERE s.id != :idSolicitud AND s.id_perfil.id = :idPerfil AND s.estado = 'PENDIENTE'")
    int rechazarOtrasSolicitudes(@Param("idSolicitud") Integer idSolicitud, @Param("idPerfil") Integer idPerfil);

    @Query(value = """
    WITH actividad AS (
        SELECT 
            c.id AS id_categoria,
            c.nombre AS categoria,
            TO_CHAR(s.fechafin, 'YYYY-MM') AS mes,
            SUM(CASE WHEN s.tipo = 'INTERCAMBIO' AND s.estado = 'ACEPTADA' THEN 1 ELSE 0 END) AS intercambios,
            SUM(CASE WHEN s.tipo = 'PRESTAMO' AND s.estado = 'ACEPTADA' THEN 1 ELSE 0 END) AS prestamos
        FROM solicitud s
        JOIN perfil p ON p.id = s.id_perfil
        JOIN prenda pr ON pr.id_perfil = p.id
        JOIN prenda_categoria pc ON pc.id_prenda = pr.id
        JOIN categoria c ON c.id = pc.id_categoria
        WHERE s.fechafin IS NOT NULL
        GROUP BY c.id, c.nombre, TO_CHAR(s.fechafin, 'YYYY-MM')
    ),
    publicaciones AS (
        SELECT 
            pc.id_categoria,
            TO_CHAR(p.fechaalta, 'YYYY-MM') AS mes,
            COUNT(*) AS total
        FROM prenda p
        JOIN prenda_categoria pc ON pc.id_prenda = p.id
        GROUP BY pc.id_categoria, TO_CHAR(p.fechaalta, 'YYYY-MM')
    )
    SELECT 
        a.id_categoria,
        a.categoria,
        a.mes,
        a.intercambios,
        a.prestamos,
        COALESCE(pu.total, 0) AS publicaciones
    FROM actividad a
    LEFT JOIN publicaciones pu ON pu.id_categoria = a.id_categoria AND pu.mes = a.mes
    ORDER BY a.categoria, a.mes
    """, nativeQuery = true)
    List<Object[]> informeActividad();
}
