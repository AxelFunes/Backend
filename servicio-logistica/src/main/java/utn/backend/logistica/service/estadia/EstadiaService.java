package utn.backend.logistica.service.estadia;

import utn.backend.logistica.entity.Estadia;

import java.util.List;

public interface EstadiaService {

    Estadia findByDepositoYContenedor(Integer idDeposito, Integer idContenedor);

    Estadia crearEstadia(Integer idUbicacion, Integer idCamion);

    Estadia finalizarEstadia(Integer idEstadia);

    List<Estadia> findAllByIdContenedor(Integer idContenedor);

    Estadia findById(Integer idEstadia);

}
