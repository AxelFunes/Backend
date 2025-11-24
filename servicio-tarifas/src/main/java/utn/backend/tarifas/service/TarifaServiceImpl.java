package utn.backend.tarifas.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import utn.backend.tarifas.dto.response.TarifaDTO;
import utn.backend.tarifas.entity.Tarifa;
import utn.backend.tarifas.repository.TarifaRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class TarifaServiceImpl implements TarifaService {

    private final TarifaRepository tarifaRepository;

    @Override
    public TarifaDTO getTarifaById(Integer idTarifa) {
        log.info("Obteniendo tarifa con ID: {}", idTarifa);
        Tarifa tarifa = tarifaRepository.findById(idTarifa).orElseThrow(() ->
                new EntityNotFoundException("Tarifa no encontrada con ID: " + idTarifa)
        );

        return TarifaDTO.builder()
                .cargoGestionPorTramo(tarifa.getCargoGestionPorTramo())
                .precioLitroCombustible(tarifa.getValorLitroCombustible())
                .build();
    }

    @Override
    @Transactional
    public Tarifa crearTarifa(Tarifa tarifa) {
        Tarifa creada = tarifaRepository.save(tarifa);
        log.info("Tarifa creada con ID: {}", creada.getId());
        return creada;
    }

    @Override
    @Transactional
    public Tarifa actualizarTarifa(Integer id, Tarifa tarifa) {
        Tarifa existente = tarifaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarifa no encontrada con ID: " + id));

        existente.setNombre(tarifa.getNombre());
        existente.setValorLitroCombustible(tarifa.getValorLitroCombustible());
        existente.setCargoGestionPorTramo(tarifa.getCargoGestionPorTramo());

        Tarifa actualizado = tarifaRepository.save(existente);
        log.info("Tarifa actualizada con ID: {}", actualizado.getId());
        return actualizado;
    }

    @Override
    @Transactional
    public void eliminarTarifa(Integer id) {
        Tarifa existente = tarifaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarifa no encontrada con ID: " + id));
        tarifaRepository.delete(existente);
        log.info("Tarifa eliminada con ID: {}", id);
    }

}
