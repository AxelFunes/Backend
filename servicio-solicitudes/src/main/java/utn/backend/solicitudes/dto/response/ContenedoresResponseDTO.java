package utn.backend.solicitudes.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record ContenedoresResponseDTO(
        int page,
        int size,
        String estado,
        double pesoMinimo,
        double pesoMaximo,
        double volumenMinimo,
        double volumenMaximo,
        List<ContenedorResponseDTO> contenedores
) {
}
