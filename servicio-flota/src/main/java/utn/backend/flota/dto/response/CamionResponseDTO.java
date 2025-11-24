package utn.backend.flota.dto.response;

import lombok.Builder;

@Builder
public record CamionResponseDTO(
        Integer id,
        String patente,
        Double capacidadPeso,
        Double capacidadVolumen,
        Boolean disponible,
        Double costoBaseKm,
        Double consumoCombustiblePromedio
) {
}
