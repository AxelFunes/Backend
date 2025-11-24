package utn.backend.solicitudes.dto.request;

import lombok.Builder;

@Builder
public record RutaDTO(
        UbicacionRequestDTO ubicacionOrigen,
        UbicacionRequestDTO ubicacionDestino
) {
}
