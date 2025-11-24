package utn.backend.solicitudes.dto.response;

import lombok.Builder;

@Builder
public record ContenedorResponseDTO(
        String identificador,
        double peso,
        double volumen,
        String estado,
        UbicacionResponseDTO ubicacion
) {
}
