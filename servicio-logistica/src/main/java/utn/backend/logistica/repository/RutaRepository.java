package utn.backend.logistica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.backend.logistica.entity.Ruta;

public interface RutaRepository extends JpaRepository<Ruta, Integer> {
}
