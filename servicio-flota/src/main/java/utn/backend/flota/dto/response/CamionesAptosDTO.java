package utn.backend.flota.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record CamionesAptosDTO(
        Double peso,
        Double volumen,
        List<CamionResponseDTO> camiones
) {
}
