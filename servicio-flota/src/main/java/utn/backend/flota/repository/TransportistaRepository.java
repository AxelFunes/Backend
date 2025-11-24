package utn.backend.flota.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import utn.backend.flota.entity.Transportista;

@Repository
public interface TransportistaRepository extends JpaRepository<Transportista, Integer> {

}