package utn.backend.logistica.mapper;

import utn.backend.logistica.dto.response.RutasTentativasDTO.RutaTentativaDTO;
import utn.backend.logistica.dto.response.RutasTentativasDTO.TramoTentativoDTO;
import utn.backend.logistica.dto.response.TramoResponseDTO;
import utn.backend.logistica.entity.Ruta;
import utn.backend.logistica.entity.Tramo;
import utn.backend.logistica.entity.Ubicacion;
import utn.backend.logistica.entity.enums.EstadoTramo;

public final class TramoMapper {

    public static Tramo toTramoEntity(TramoTentativoDTO tramoDTO, RutaTentativaDTO rutaTentativaDTO, Ruta ruta, Ubicacion ubicacionOrigen, Ubicacion ubicacionDestino) {
        return Tramo.builder()
                .tipo(tramoDTO.tipo())
                .distanciaKm(tramoDTO.distanciaKm())
                .estado(EstadoTramo.PENDIENTE)
                .costoAproximado(tramoDTO.costoEstimado())
                .ruta(ruta)
                .ubicacionOrigen(ubicacionOrigen)
                .ubicacionDestino(ubicacionDestino)
                .build();
    }

    public static TramoResponseDTO toTramoDTO(Tramo tramo) {
        return TramoResponseDTO.builder()
                .id(tramo.getId())
                .tipo(tramo.getTipo())
                .ubicacionOrigen(tramo.getUbicacionOrigen().getDireccion())
                .ubicacionDestino(tramo.getUbicacionDestino().getDireccion())
                .distanciaKm(tramo.getDistanciaKm())
                .costoEstimado(tramo.getCostoAproximado())
                .idCamion(tramo.getIdCamion())
                .build();
    }
}
