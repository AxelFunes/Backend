package utn.backend.solicitudes.dto.request;

import lombok.Builder;

@Builder
public record AsignarRutaDTO(
        Integer idRuta
) {
}
