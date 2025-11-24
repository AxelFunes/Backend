package utn.backend.solicitudes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UbicacionRequestDTO(
        @NotBlank
        String direccion,
        @NotNull
        Double latitud,
        @NotNull
        Double longitud
) {
}
