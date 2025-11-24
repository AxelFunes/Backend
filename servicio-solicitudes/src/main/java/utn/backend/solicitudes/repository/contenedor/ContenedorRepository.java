package utn.backend.solicitudes.repository.contenedor;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import utn.backend.solicitudes.entity.Contenedor;
import utn.backend.solicitudes.entity.enums.EstadoContenedor;

import java.util.List;

public interface ContenedorRepository extends JpaRepository<Contenedor, Integer> {

    Contenedor findByIdentificador(String identificador);

    @Query("""
            SELECT c FROM Contenedor c WHERE
                (:estado IS NULL OR c.estado = :estado) AND
                c.peso BETWEEN :pesoMinimo AND :pesoMaximo AND
                c.volumen BETWEEN :volumenMinimo AND :volumenMaximo""")
    List<Contenedor> findAll(Pageable pageable,
                             @Param("estado") EstadoContenedor estado,
                             @Param("pesoMinimo") double pesoMinimo,
                             @Param("pesoMaximo") double pesoMaximo,
                             @Param("volumenMinimo") double volumenMinimo,
                             @Param("volumenMaximo") double volumenMaximo);
}
