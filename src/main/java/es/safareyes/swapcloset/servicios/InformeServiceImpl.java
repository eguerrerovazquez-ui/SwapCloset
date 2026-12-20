package es.safareyes.swapcloset.servicios;

import es.safareyes.swapcloset.DTO.response.InformeActividadResponse;
import es.safareyes.swapcloset.repositorio.IPrendaRepository;
import es.safareyes.swapcloset.repositorio.ISolicitudRepository;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InformeServiceImpl implements InformeService {

    IPrendaRepository prendaRepository;
    ISolicitudRepository solicitudRepository;

    public InformeServiceImpl(IPrendaRepository prendaRepository, ISolicitudRepository solicitudRepository) {
        this.prendaRepository = prendaRepository;
        this.solicitudRepository = solicitudRepository;
    }

    @Override
    public List<InformeActividadResponse> obtenerActividad(String desde, String hasta) {
        List<Object[]> resultados = solicitudRepository.informeActividad();

        return resultados.stream().map(fila -> new InformeActividadResponse(
                (Integer) fila[0],
                (String) fila[1],
                YearMonth.parse((String) fila[2]),
                ((Number) fila[5]).longValue(),
                ((Number) fila[3]).longValue(),
                ((Number) fila[4]).longValue()
        ))
                .collect(Collectors.toList());
    }
}