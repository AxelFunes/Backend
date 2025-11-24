package utn.backend.logistica.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import utn.backend.logistica.entity.enums.TipoTramo;

@Builder
public record TramoResponseDTO(
        Integer id,
        TipoTramo tipo,
        String ubicacionOrigen,
        String ubicacionDestino,
        Double distanciaKm,
        Double costoEstimado,
        @JsonInclude(JsonInclude.Include.NON_NULL)
        Integer idCamion
) {
}
