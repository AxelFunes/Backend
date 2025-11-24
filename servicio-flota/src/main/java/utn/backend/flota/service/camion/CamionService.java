package utn.backend.flota.service.camion;

import utn.backend.flota.dto.response.CamionResponseDTO;
import utn.backend.flota.dto.response.CamionesAptosDTO;

public interface CamionService {

    CamionesAptosDTO getCamionesAptos(Double peso, Double volumen);

    CamionResponseDTO getCamionById(Integer id);
}
