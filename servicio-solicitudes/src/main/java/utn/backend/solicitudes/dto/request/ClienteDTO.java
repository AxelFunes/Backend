package utn.backend.solicitudes.dto.request;

import lombok.Builder;

@Builder
public record ClienteDTO(
        Integer id,
        String nombre,
        String apellido,
        String email
) {
}
