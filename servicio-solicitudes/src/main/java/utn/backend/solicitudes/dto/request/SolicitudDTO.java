package utn.backend.solicitudes.dto.request;

import lombok.Builder;

@Builder
public record SolicitudDTO(
        Integer id,
        Double costoEstimado,
        Integer tiempoEstimadoDias,
        UbicacionRequestDTO ubicacionOrigen,
        UbicacionRequestDTO ubicacionDestino,
        ContenedorDTO contenedor,
        ClienteDTO cliente,
        Integer idTarifa
) {
}
