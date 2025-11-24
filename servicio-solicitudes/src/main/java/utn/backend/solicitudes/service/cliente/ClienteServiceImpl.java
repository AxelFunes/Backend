package utn.backend.solicitudes.service.cliente;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import utn.backend.solicitudes.dto.request.ClienteDTO;
import utn.backend.solicitudes.entity.Cliente;
import utn.backend.solicitudes.repository.cliente.ClienteRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    @Transactional
    public Cliente buscarOCrearCliente(ClienteDTO clienteDto) {
        return clienteRepository.findByEmail(clienteDto.email())
                .orElseGet(() -> {
                    log.info("Creando nuevo cliente con email: {}", clienteDto.email());
                    return clienteRepository.save(Cliente.builder()
                            .nombre(clienteDto.nombre())
                            .apellido(clienteDto.apellido())
                            .email(clienteDto.email())
                            .build());
                });
    }

    @Override
    public Cliente buscarPorId(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + id));
    }

    @Override
    @Transactional
    public Cliente actualizarCliente(Integer id, ClienteDTO clienteDto) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + id));

        existente.setNombre(clienteDto.nombre());
        existente.setApellido(clienteDto.apellido());
        existente.setEmail(clienteDto.email());

        Cliente actualizado = clienteRepository.save(existente);
        log.info("Cliente actualizado con id: {}", actualizado.getId());
        return actualizado;
    }

    @Override
    @Transactional
    public void eliminarCliente(Integer id) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + id));
        clienteRepository.delete(existente);
        log.info("Cliente eliminado con id: {}", id);
    }

}
