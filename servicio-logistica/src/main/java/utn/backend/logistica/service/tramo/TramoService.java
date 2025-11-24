package utn.backend.logistica.service.tramo;

import utn.backend.logistica.dto.response.TramoResponseDTO;

public interface TramoService {

    TramoResponseDTO asignarCamion(Integer idTramo, Integer idCamion);

    TramoResponseDTO finalizarTramo(Integer idTramo);

    TramoResponseDTO iniciarTramo(Integer idTramo);
}
