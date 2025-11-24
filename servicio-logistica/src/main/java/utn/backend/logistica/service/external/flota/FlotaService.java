package utn.backend.logistica.service.external.flota;

import utn.backend.logistica.dto.response.external.CamionesAptosDTO;
import utn.backend.logistica.dto.response.external.CamionesAptosDTO.CamionResponseDTO;

public interface FlotaService {

    CamionesAptosDTO getCamionesAptos(Double peso, Double volumen);

    CamionResponseDTO getCamionPorId(Integer idCamion);
}
