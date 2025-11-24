package utn.backend.flota.mapper;

import utn.backend.flota.dto.response.CamionResponseDTO;
import utn.backend.flota.entity.Camion;

public final class CamionMapper {

    public static CamionResponseDTO toDto(Camion camion) {
        return CamionResponseDTO.builder()
                .id(camion.getId())
                .patente(camion.getPatente())
                .capacidadPeso(camion.getCapacidadPeso())
                .capacidadVolumen(camion.getCapacidadVolumen())
                .disponible(camion.getDisponible())
                .costoBaseKm(camion.getCostoBaseKm())
                .consumoCombustiblePromedio(camion.getConsumoCombustiblePromedio())
                .build();

    }
}
