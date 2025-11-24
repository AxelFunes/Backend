package utn.backend.solicitudes.dto.request;

import lombok.Builder;

@Builder
public record finRutaDTO(
        Double costoTotal,
        Integer tiempoFinalDias
) {
}