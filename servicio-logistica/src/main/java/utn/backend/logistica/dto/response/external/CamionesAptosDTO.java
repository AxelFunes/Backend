package utn.backend.logistica.dto.response.external;

import lombok.Builder;

import java.util.List;

@Builder
public record CamionesAptosDTO(
        Double peso,
        Double volumen,
        List<CamionResponseDTO> camiones
) {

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
}
