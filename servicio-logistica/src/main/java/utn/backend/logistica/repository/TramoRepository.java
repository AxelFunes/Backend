package utn.backend.logistica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import utn.backend.logistica.entity.Tramo;

@Repository
public interface TramoRepository extends JpaRepository<Tramo, Integer> {
}
