package utn.backend.logistica.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record RutaDTO(
        @NotNull @Valid UbicacionRequestDTO ubicacionOrigen,
        @NotNull @Valid UbicacionRequestDTO ubicacionDestino
) {
}
