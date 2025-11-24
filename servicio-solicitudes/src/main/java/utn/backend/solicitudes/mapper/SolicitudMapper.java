package utn.backend.solicitudes.mapper;

import utn.backend.solicitudes.dto.response.SolicitudResponseDTO;
import utn.backend.solicitudes.dto.response.external.TarifaDTO;
import utn.backend.solicitudes.entity.Solicitud;

public final class SolicitudMapper {

    public static SolicitudResponseDTO toDto(Solicitud solicitud, TarifaDTO tarifaDTO) {
        return SolicitudResponseDTO.builder()
                .id(solicitud.getId())
                .costoEstimado(solicitud.getCostoEstimado())
                .tiempoEstimadoDias(solicitud.getTiempoEstimadoDias())
                .ubicacionOrigen(solicitud.getUbicacionOrigen())
                .ubicacionDestino(solicitud.getUbicacionDestino())
                .contenedor(ContenedorMapper.toDto(solicitud.getContenedor()))
                .cliente(ClienteMapper.toDto(solicitud.getCliente()))
                .tarifa(tarifaDTO)
                .build();
    }
}
