package utn.backend.solicitudes.mapper;

import utn.backend.solicitudes.dto.request.ContenedorDTO;
import utn.backend.solicitudes.entity.Contenedor;

public final class ContenedorMapper {

    public static ContenedorDTO toDto(Contenedor contenedor) {
        return ContenedorDTO.builder()
                .idContenedor(contenedor.getId())
                .identificador(contenedor.getIdentificador())
                .volumen(contenedor.getVolumen())
                .peso(contenedor.getPeso())
                .build();
    }
}
