package utn.backend.solicitudes.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import utn.backend.solicitudes.dto.request.ContenedorDTO;
import utn.backend.solicitudes.dto.response.ContenedoresResponseDTO;
import utn.backend.solicitudes.dto.response.EstadoContenedorDTO;
import utn.backend.solicitudes.entity.Contenedor;
import utn.backend.solicitudes.entity.enums.EstadoContenedor;
import utn.backend.solicitudes.service.contenedor.ContenedorService;


@RestController
@RequestMapping("/contenedores")
@RequiredArgsConstructor
public class ContenedorController {

    private final ContenedorService contenedorService;

    @GetMapping("/{identificador}/estado")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','CLIENTE')")
    public ResponseEntity<EstadoContenedorDTO> getEstadoContenedorPorIdentificador(@PathVariable("identificador") String identificador) {
        return ResponseEntity.ok(
                contenedorService.getEstadoContenedorPorIdentificador(identificador)
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','CLIENTE')")
    public ResponseEntity<ContenedoresResponseDTO> getContenedores(@RequestParam(name = "page", defaultValue = "1") int page,
                                                                   @RequestParam(name = "size", defaultValue = "10") int size,
                                                                   @RequestParam(name = "estado", required = false) EstadoContenedor estado,
                                                                   @RequestParam(name = "pesoMinimo", defaultValue = "0") double pesoMinimo,
                                                                   @RequestParam(name = "pesoMaximo", defaultValue = "1000000") double pesoMaximo,
                                                                   @RequestParam(name = "volumenMinimo", defaultValue = "0") double volumenMinimo,
                                                                   @RequestParam(name = "volumenMaximo", defaultValue = "1000000") double volumenMaximo) {
        var l = contenedorService.getAll(page, size, estado, pesoMinimo, pesoMaximo, volumenMinimo, volumenMaximo);
        return ResponseEntity.ok().body(l);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','CLIENTE')")
    public ResponseEntity<Contenedor> crearContenedor(@RequestBody ContenedorDTO dto) {
        Contenedor creado = contenedorService.crearContenedor(dto);
        return ResponseEntity.status(201).body(creado);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    public ResponseEntity<Contenedor> actualizarContenedor(@PathVariable Integer id, @RequestBody ContenedorDTO dto) {
        Contenedor actualizado = contenedorService.actualizarContenedor(id, dto);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    public ResponseEntity<Void> eliminarContenedor(@PathVariable Integer id) {
        contenedorService.eliminarContenedor(id);
        return ResponseEntity.noContent().build();
    }

}
