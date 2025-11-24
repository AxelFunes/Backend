package utn.backend.solicitudes.service.contenedor;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import utn.backend.solicitudes.dto.request.ContenedorDTO;
import utn.backend.solicitudes.dto.response.ContenedorResponseDTO;
import utn.backend.solicitudes.dto.response.ContenedoresResponseDTO;
import utn.backend.solicitudes.dto.response.EstadoContenedorDTO;
import utn.backend.solicitudes.entity.Contenedor;
import utn.backend.solicitudes.entity.enums.EstadoContenedor;
import utn.backend.solicitudes.exception.EntityExistsException;
import utn.backend.solicitudes.repository.contenedor.ContenedorRepository;
import utn.backend.solicitudes.service.external.logistica.LogisticaService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContenedorServiceImpl implements ContenedorService {

    private final LogisticaService logisticaService;
    private final ContenedorRepository contenedorRepository;

    @Override
    @Transactional
    public Contenedor crearContenedor(ContenedorDTO contenedorDTO) {
        Contenedor contenedor = Contenedor.builder()
                .identificador(contenedorDTO.identificador())
                .peso(contenedorDTO.peso())
                .volumen(contenedorDTO.volumen())
                .estado(EstadoContenedor.PENDIENTE_TRANSPORTE)
                .build();
        try {
            return contenedorRepository.save(contenedor);
        } catch (DataIntegrityViolationException e) {
            throw new EntityExistsException("El contenedor ya existe", Contenedor.class);
        }
    }

    @Override
    public EstadoContenedorDTO getEstadoContenedorPorIdentificador(String identificador) {
        Contenedor contenedor = contenedorRepository.findByIdentificador(identificador);

        if (contenedor == null) {
            throw new EntityNotFoundException(String.format("El contenedor con identificador %s no existe", identificador));
        }

        return EstadoContenedorDTO.builder()
                .identificador(contenedor.getIdentificador())
                .estado(contenedor.getEstado().getDescripcion())
                .build();
    }

    @Override
    public ContenedoresResponseDTO getAll(int page, int size, EstadoContenedor estado, double pesoMinimo, double pesoMaximo, double volumenMinimo, double volumenMaximo) {
        Pageable pageable = Pageable.ofSize(size).withPage(page - 1);
        List<Contenedor> contenedores = contenedorRepository.findAll(pageable, estado, pesoMinimo, pesoMaximo, volumenMinimo, volumenMaximo);

        return ContenedoresResponseDTO.builder()
                .size(size)
                .page(page)
                .estado(estado != null ? estado.toString() : "todos")
                .pesoMinimo(pesoMinimo)
                .pesoMaximo(pesoMaximo)
                .volumenMinimo(volumenMinimo)
                .volumenMaximo(volumenMaximo)
                .contenedores(contenedores.stream()
                        .map(c -> ContenedorResponseDTO.builder()
                                .identificador(c.getIdentificador())
                                .peso(c.getPeso())
                                .volumen(c.getVolumen())
                                .estado(c.getEstado().name())
                                .ubicacion(logisticaService.obtenerUbicacion(c.getIdUbicacion()))
                                .build()).toList())
                .build();
    }

    @Override
    @Transactional
    public Contenedor actualizarContenedor(Integer id, ContenedorDTO contenedorDto) {
        Contenedor existente = contenedorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contenedor no encontrado con id: " + id));

        existente.setIdentificador(contenedorDto.identificador());
        existente.setPeso(contenedorDto.peso());
        existente.setVolumen(contenedorDto.volumen());
        // No cambiamos estado ni ubicacion aquí por simplicidad

        Contenedor actualizado = contenedorRepository.save(existente);
        log.info("Contenedor actualizado con id: {}", actualizado.getId());
        return actualizado;
    }


    @Transactional
    @Override
    public void eliminarContenedor(Integer id) {
        Contenedor existente = contenedorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contenedor no encontrado con id: " + id));
        contenedorRepository.delete(existente);
        log.info("Contenedor eliminado con id: {}", id);
    }

}
