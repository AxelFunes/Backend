package utn.backend.tarifas.service;

import utn.backend.tarifas.dto.response.TarifaDTO;
import utn.backend.tarifas.entity.Tarifa;

public interface TarifaService {

    TarifaDTO getTarifaById(Integer idTarifa);

    Tarifa crearTarifa(Tarifa tarifa);

    Tarifa actualizarTarifa(Integer id, Tarifa tarifa);

    void eliminarTarifa(Integer id);
}
