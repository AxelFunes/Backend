package utn.backend.solicitudes.dto.response;

import lombok.Builder;

@Builder
public record EstadoContenedorDTO(
        String identificador,
        String estado
) {
}
