package utn.backend.logistica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import utn.backend.logistica.entity.Deposito;

public interface DepositoRepository extends JpaRepository<Deposito, Integer> {

    @Query("SELECT d FROM Deposito d WHERE d.ubicacion.id = :idUbicacion")
    Deposito findByIdUbicacion(Integer idUbicacion);
}
