package utn.backend.logistica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.backend.logistica.entity.Estadia;

import java.util.List;

public interface EstadiaRepository extends JpaRepository<Estadia, Integer> {

    Estadia findByDepositoIdAndIdContenedor(Integer idDeposito, Integer idCamion);

    List<Estadia> findAllByIdContenedor(Integer idContenedor);
}
