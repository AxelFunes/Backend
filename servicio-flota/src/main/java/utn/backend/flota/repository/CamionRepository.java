package utn.backend.flota.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.backend.flota.entity.Camion;

import java.util.List;

public interface CamionRepository extends JpaRepository<Camion, Integer> {

    List<Camion> findByCapacidadPesoGreaterThanEqualAndCapacidadVolumenGreaterThanEqualAndAndDisponibleIsTrue(Double peso, Double volumen);
}
