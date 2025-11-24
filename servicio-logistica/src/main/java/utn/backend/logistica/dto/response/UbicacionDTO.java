package utn.backend.logistica.dto.response;

import lombok.Builder;
import utn.backend.logistica.entity.enums.TipoUbicacion;

@Builder
public record UbicacionDTO(
        String direccion,
        TipoUbicacion tipo,
        Double latitud,
        Double longitud
) {
}
