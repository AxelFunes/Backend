package utn.backend.solicitudes.service.cliente;

import utn.backend.solicitudes.dto.request.ClienteDTO;
import utn.backend.solicitudes.entity.Cliente;

public interface ClienteService {

    Cliente buscarOCrearCliente(ClienteDTO clienteDto);

    Cliente buscarPorId(Integer id);

    Cliente actualizarCliente(Integer id, ClienteDTO clienteDto);

    void eliminarCliente(Integer id);

}
