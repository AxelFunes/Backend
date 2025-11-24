package utn.backend.tarifas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.backend.tarifas.entity.Tarifa;

public interface TarifaRepository extends JpaRepository<Tarifa, Integer> {
}
