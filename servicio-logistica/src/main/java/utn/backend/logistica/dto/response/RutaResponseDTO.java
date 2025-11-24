package utn.backend.logistica.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record RutaResponseDTO(
        Integer id,
        String ubicacionOrigen,
        String ubicacionDestino,
        List<TramoResponseDTO> tramos
) {
}