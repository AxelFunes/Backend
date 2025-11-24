package utn.backend.solicitudes.repository.cliente;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.backend.solicitudes.entity.Cliente;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    public Optional<Cliente> findByEmail(String email);
}
