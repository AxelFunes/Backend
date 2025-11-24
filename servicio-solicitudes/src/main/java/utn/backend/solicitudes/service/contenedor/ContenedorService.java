package utn.backend.solicitudes.service.contenedor;

import utn.backend.solicitudes.dto.request.ContenedorDTO;
import utn.backend.solicitudes.dto.response.ContenedoresResponseDTO;
import utn.backend.solicitudes.dto.response.EstadoContenedorDTO;
import utn.backend.solicitudes.entity.Contenedor;
import utn.backend.solicitudes.entity.enums.EstadoContenedor;

public interface ContenedorService {

    Contenedor crearContenedor(ContenedorDTO contenedorDto);

    EstadoContenedorDTO getEstadoContenedorPorIdentificador(String identificador);

    ContenedoresResponseDTO getAll(int page, int size,
                                   EstadoContenedor estado,
                                   double pesoMinimo,
                                   double pesoMaximo,
                                   double volumenMinimo,
                                   double volumenMaximo);

    Contenedor actualizarContenedor(Integer id, ContenedorDTO contenedorDto);

    void eliminarContenedor(Integer id);

}
