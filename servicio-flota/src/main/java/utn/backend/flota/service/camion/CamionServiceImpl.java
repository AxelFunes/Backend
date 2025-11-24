package utn.backend.flota.service.camion;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import utn.backend.flota.dto.response.CamionResponseDTO;
import utn.backend.flota.dto.response.CamionesAptosDTO;
import utn.backend.flota.entity.Camion;
import utn.backend.flota.mapper.CamionMapper;
import utn.backend.flota.repository.CamionRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CamionServiceImpl implements CamionService {

    private final CamionRepository camionRepository;

    @Override
    public CamionesAptosDTO getCamionesAptos(Double peso, Double volumen) {
        log.info("Buscando camiones aptos para peso: {} y volumen: {}", peso, volumen);
        List<Camion> aptos = camionRepository.findByCapacidadPesoGreaterThanEqualAndCapacidadVolumenGreaterThanEqualAndAndDisponibleIsTrue(peso, volumen);
        log.info("Se encontraron {} camiones aptos", aptos.size());
        List<CamionResponseDTO> dtos = aptos.stream()
                .map(CamionMapper::toDto)
                .toList();
        return CamionesAptosDTO.builder()
                .peso(peso)
                .volumen(volumen)
                .camiones(dtos)
                .build();

    }

    @Override
    public CamionResponseDTO getCamionById(Integer id) {
        log.info("Buscando camión con id: {}", id);
        Camion camion = camionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Camión no encontrado con id: " + id));
        log.info("Camión encontrado: {}", camion);
        return CamionMapper.toDto(camion);
    }
}
