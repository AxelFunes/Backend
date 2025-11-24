package utn.backend.logistica.mapper;

import utn.backend.logistica.dto.response.RutaResponseDTO;
import utn.backend.logistica.entity.Ruta;

public final class RutaMapper {

    public static RutaResponseDTO toRutaResponseDTO(Ruta ruta) {
        return RutaResponseDTO.builder()
                .id(ruta.getId())
                .ubicacionOrigen(ruta.getUbicacionOrigen().getDireccion())
                .ubicacionDestino(ruta.getUbicacionDestino().getDireccion())
                .tramos(ruta.getTramos() != null ? ruta.getTramos().stream()
                        .map(TramoMapper::toTramoDTO)
                        .toList() : null)
                .build();
    }
}
