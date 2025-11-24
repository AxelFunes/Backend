package utn.backend.logistica.service.deposito;

import utn.backend.logistica.entity.Deposito;

import java.util.List;

public interface DepositoService {

    List<Deposito> obtenerDepositos();

    Deposito obtenerDepositoPorIdUbicacion(Integer idUbicacion);
}
