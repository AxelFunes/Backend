package utn.backend.solicitudes.dto.response.external;

import lombok.Builder;

@Builder
public record TarifaDTO(
        Double cargoGestionPorTramo,
        Double precioLitroCombustible
) {
}
