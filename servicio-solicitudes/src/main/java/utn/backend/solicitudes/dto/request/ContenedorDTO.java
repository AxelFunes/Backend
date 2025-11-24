package utn.backend.solicitudes.dto.request;

import lombok.Builder;

@Builder
public record ContenedorDTO(
        Integer idContenedor,
        String identificador,
        Double volumen,
        Double peso
) {
}
