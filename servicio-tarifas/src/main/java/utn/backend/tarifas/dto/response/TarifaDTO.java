package utn.backend.tarifas.dto.response;

import lombok.Builder;

@Builder
public record TarifaDTO(
        Double cargoGestionPorTramo,
        Double precioLitroCombustible
) {
}
