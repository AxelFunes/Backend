package utn.backend.flota.service.transportista;

import utn.backend.flota.entity.Transportista;

import java.util.List;

public interface TransportistaService {
    List<Transportista> findAll();

    Transportista findById(Integer id);

    Transportista save(Transportista transportista);

    Transportista update(Integer id, Transportista transportista);

    void delete(Integer id);
}