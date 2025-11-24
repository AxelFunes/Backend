package utn.backend.flota.service.transportista;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utn.backend.flota.entity.Transportista;
import utn.backend.flota.repository.TransportistaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransportistaServiceImpl implements TransportistaService {

    private final TransportistaRepository transportistaRepository;

    @Override
    public List<Transportista> findAll() {
        return transportistaRepository.findAll();
    }

    @Override
    public Transportista findById(Integer id) {
        return transportistaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transportista no encontrado con id: " + id));
    }

    @Override
    @Transactional
    public Transportista save(Transportista transportista) {
        return transportistaRepository.save(transportista);
    }

    @Override
    @Transactional
    public Transportista update(Integer id, Transportista transportista) {
        Transportista existente = findById(id);
        existente.setNombre(transportista.getNombre());
        existente.setApellido(transportista.getApellido());
        existente.setTelefono(transportista.getTelefono());
        return transportistaRepository.save(existente);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        transportistaRepository.deleteById(id);
    }
}
