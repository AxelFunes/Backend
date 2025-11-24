package utn.backend.logistica.mapper;

import utn.backend.logistica.dto.response.UbicacionDTO;
import utn.backend.logistica.entity.Ubicacion;

public final class UbicacionMapper {

    public static Ubicacion toEntity(UbicacionDTO dto) {
        if (dto == null) {
            return null;
        }
        return Ubicacion.builder()
                .direccion(dto.direccion())
                .latitud(dto.latitud())
                .longitud(dto.longitud())
                .build();
    }

    public static UbicacionDTO toDTO(Ubicacion entity) {
        if (entity == null) {
            return null;
        }
        return UbicacionDTO.builder()
                .direccion(entity.getDireccion())
                .latitud(entity.getLatitud())
                .longitud(entity.getLongitud())
                .build();
    }
}
