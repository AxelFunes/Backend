package utn.backend.logistica.dto.response;

import lombok.Builder;
import utn.backend.logistica.entity.enums.TipoTramo;

import java.util.List;

@Builder
public record RutasTentativasDTO(
        String ubicacionOrigen,
        String ubicacionDestino,
        List<RutaTentativaDTO> rutas
) {

    @Builder
    public record RutaTentativaDTO(
            Integer idRutaTentativa,
            List<TramoTentativoDTO> tramos,
            double costoTotal,
            long duracionTotalMin
    ) {
    }

    @Builder
    public record TramoTentativoDTO(
            UbicacionDTO origen,
            UbicacionDTO destino,
            TipoTramo tipo,
            String distanciaText,
            Double distanciaKm,
            String duracionText,
            long duracionMin,
            double costoEstimado
    ) {
    }
}
