package utn.backend.solicitudes.repository.solicitud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import utn.backend.solicitudes.entity.Solicitud;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Integer> {

    Solicitud findByIdRuta(Integer idRuta);
}
