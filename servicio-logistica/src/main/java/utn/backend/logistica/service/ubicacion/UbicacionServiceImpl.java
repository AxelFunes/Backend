package utn.backend.logistica.service.ubicacion;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import utn.backend.logistica.dto.response.UbicacionDTO;
import utn.backend.logistica.entity.Ubicacion;
import utn.backend.logistica.repository.UbicacioRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class UbicacionServiceImpl implements UbicacionService {

    private final UbicacioRepository ubicacionRepository;

    @Override
    @Transactional
    public Ubicacion save(UbicacionDTO ubicacionDTO) {
        Ubicacion ubicacion = Ubicacion.builder()
                .tipo(ubicacionDTO.tipo())
                .direccion(ubicacionDTO.direccion())
                .latitud(ubicacionDTO.latitud())
                .longitud(ubicacionDTO.longitud())
                .build();
        ubicacion = ubicacionRepository.save(ubicacion);
        log.info("Ubicacion creada: {}", ubicacion.getDireccion());
        return ubicacion;
    }

    @Override
    public Ubicacion obtenerUbicacionPorDireccion(String direccion) {
        return ubicacionRepository.findByDireccion(direccion);
    }

    @Override
    public Ubicacion obtenerUbicacionPorId(Integer id) {
        return ubicacionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ubicacion no encontrada con id: " + id));
    }


}
