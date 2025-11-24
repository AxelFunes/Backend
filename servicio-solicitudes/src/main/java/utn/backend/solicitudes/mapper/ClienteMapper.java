package utn.backend.solicitudes.mapper;

import utn.backend.solicitudes.dto.request.ClienteDTO;
import utn.backend.solicitudes.entity.Cliente;

public final class ClienteMapper {

    public static ClienteDTO toDto(Cliente cliente) {
        return ClienteDTO.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .email(cliente.getEmail())
                .build();
    }
}
