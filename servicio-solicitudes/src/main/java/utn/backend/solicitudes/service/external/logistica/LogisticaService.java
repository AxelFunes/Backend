package utn.backend.solicitudes.service.external.logistica;

import utn.backend.solicitudes.dto.request.UbicacionRequestDTO;
import utn.backend.solicitudes.dto.response.RutaResponseDTO;
import utn.backend.solicitudes.dto.response.UbicacionResponseDTO;

public interface LogisticaService {

    RutaResponseDTO crearRuta(UbicacionRequestDTO ubicacionOrigen,
                              UbicacionRequestDTO ubicacionDestino);

    UbicacionResponseDTO obtenerUbicacion(Integer idUbicacion);
}
