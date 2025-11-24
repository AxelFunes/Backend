package utn.backend.logistica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.backend.logistica.entity.Ubicacion;

public interface UbicacioRepository extends JpaRepository<Ubicacion, Integer> {

    Ubicacion findByDireccion(String direccion);
}
