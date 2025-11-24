package utn.backend.logistica.dto.request.external;

import lombok.Builder;

@Builder
public record finRutaDTO(
        Double costoTotal,
        Integer tiempoFinalDias
) {
}
