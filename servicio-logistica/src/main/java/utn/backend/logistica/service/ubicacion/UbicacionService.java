package utn.backend.logistica.service.ubicacion;

import utn.backend.logistica.dto.response.UbicacionDTO;
import utn.backend.logistica.entity.Ubicacion;

public interface UbicacionService {

    Ubicacion save(UbicacionDTO ubicacionDTO);

    Ubicacion obtenerUbicacionPorDireccion(String direccion);

    Ubicacion obtenerUbicacionPorId(Integer id);
}
