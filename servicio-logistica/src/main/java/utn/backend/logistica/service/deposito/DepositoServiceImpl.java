package utn.backend.logistica.service.deposito;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.web.embedded.EmbeddedWebServerFactoryCustomizerAutoConfiguration;
import org.springframework.stereotype.Service;
import utn.backend.logistica.entity.Deposito;
import utn.backend.logistica.repository.DepositoRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepositoServiceImpl implements DepositoService {

    private final DepositoRepository depositoRepository;
    private final EmbeddedWebServerFactoryCustomizerAutoConfiguration embeddedWebServerFactoryCustomizerAutoConfiguration;

    @Override
    public List<Deposito> obtenerDepositos() {
        return depositoRepository.findAll();
    }

    @Override
    @Transactional
    public Deposito obtenerDepositoPorIdUbicacion(Integer idUbicacion) {
        return Optional.ofNullable(depositoRepository.findByIdUbicacion(idUbicacion))
                .orElseThrow(() -> new EntityNotFoundException("No se encontró depósito para la ubicación con ID: " + idUbicacion));
    }


}
