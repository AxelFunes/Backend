package utn.backend.solicitudes.dto.response;

import lombok.Builder;

@Builder
public record UbicacionResponseDTO(
        String direccion,
        double latitud,
        double longitud
) {
}
