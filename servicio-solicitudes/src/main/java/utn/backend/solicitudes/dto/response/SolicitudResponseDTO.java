package utn.backend.solicitudes.dto.response;

import lombok.Builder;
import utn.backend.solicitudes.dto.request.ClienteDTO;
import utn.backend.solicitudes.dto.request.ContenedorDTO;
import utn.backend.solicitudes.dto.response.external.TarifaDTO;

@Builder
public record SolicitudResponseDTO(
        Integer id,
        Double costoEstimado,
        Integer tiempoEstimadoDias,
        String ubicacionOrigen,
        String ubicacionDestino,
        ContenedorDTO contenedor,
        ClienteDTO cliente,
        TarifaDTO tarifa
) {
}
