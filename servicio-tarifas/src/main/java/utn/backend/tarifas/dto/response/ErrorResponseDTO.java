package utn.backend.tarifas.dto.response;

import lombok.Builder;

@Builder
public record ErrorResponseDTO(
        String status,
        String message
) {
}
