package utn.backend.logistica.service.ruta;

import utn.backend.logistica.dto.request.RutaDTO;
import utn.backend.logistica.dto.response.RutaResponseDTO;
import utn.backend.logistica.dto.response.RutasTentativasDTO;
import utn.backend.logistica.entity.Ruta;

public interface RutasService {

    RutasTentativasDTO consultarRutasTentativas(Integer solicitudId);

    RutaResponseDTO crearRuta(RutaDTO rutaDTO);

    RutaResponseDTO asignarRutaTentativa(Integer solicitudId, Integer rutaTentativaId);

    void procesarFinViaje(Ruta ruta);
}
