package utn.backend.logistica.service.estadia;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utn.backend.logistica.entity.Deposito;
import utn.backend.logistica.entity.Estadia;
import utn.backend.logistica.repository.EstadiaRepository;
import utn.backend.logistica.service.deposito.DepositoService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EstadiaServiceImpl implements EstadiaService {

    private final DepositoService depositoService;
    private final EstadiaRepository estadiaRepository;

    @Override
    public Estadia findByDepositoYContenedor(Integer idDeposito, Integer idContenedor) {
        return estadiaRepository.findByDepositoIdAndIdContenedor(idDeposito, idContenedor);
    }

    @Override
    @Transactional
    public Estadia crearEstadia(Integer idUbicacion, Integer idCamion) {
        Deposito deposito = depositoService.obtenerDepositoPorIdUbicacion(idUbicacion);

        Estadia estadia = Estadia.builder()
                .deposito(deposito)
                .idContenedor(idCamion)
                .fechaIngreso(LocalDate.now())
                .costoDiarioDeposito(deposito.getCostoDiario())
                .build();

        estadia = estadiaRepository.save(estadia);
        log.info("Estadía creada con ID: {}", estadia.getId());
        return estadia;
    }

    @Override
    @Transactional
    public Estadia finalizarEstadia(Integer idEstadia) {
        Estadia estadia = estadiaRepository.findById(idEstadia)
                .orElseThrow(() -> new EntityNotFoundException("Estadía no encontrada con ID: " + idEstadia));

        estadia.setFechaSalida(LocalDate.now());
        estadia.calcularCostoTotalyDias();

        estadia = estadiaRepository.save(estadia);
        log.info("Estadía con ID: {} finalizada", idEstadia);
        return estadia;
    }

    @Override
    public List<Estadia> findAllByIdContenedor(Integer idContenedor) {
        return estadiaRepository.findAllByIdContenedor(idContenedor);
    }

    @Override
    public Estadia findById(Integer idEstadia) {
        return estadiaRepository.findById(idEstadia)
                .orElseThrow(() -> new EntityNotFoundException("Estadía no encontrada con ID: " + idEstadia));
    }
}
