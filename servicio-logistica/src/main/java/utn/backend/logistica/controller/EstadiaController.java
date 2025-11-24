package utn.backend.logistica.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import utn.backend.logistica.dto.request.EstadiaCreateDTO;
import utn.backend.logistica.entity.Estadia;
import utn.backend.logistica.service.estadia.EstadiaService;

import java.util.List;

@RestController
@RequestMapping("/estadias")
@RequiredArgsConstructor
public class EstadiaController {

    private final EstadiaService estadiaService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','TRANSPORTISTA')")
    public ResponseEntity<Estadia> crearEstadia(@RequestBody EstadiaCreateDTO dto) {
        Estadia creada = estadiaService.crearEstadia(dto.idUbicacion(), dto.idContenedor());
        return ResponseEntity.status(201).body(creada);
    }

    @PatchMapping("/{id}/finalizar")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','TRANSPORTISTA')")
    public ResponseEntity<Estadia> finalizarEstadia(@PathVariable Integer id) {
        Estadia finalizada = estadiaService.finalizarEstadia(id);
        return ResponseEntity.ok(finalizada);
    }

    @GetMapping("/contenedor/{idContenedor}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','TRANSPORTISTA')")
    public ResponseEntity<List<Estadia>> getByContenedor(@PathVariable Integer idContenedor) {
        List<Estadia> lista = estadiaService.findAllByIdContenedor(idContenedor);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','TRANSPORTISTA')")
    public ResponseEntity<Estadia> getById(@PathVariable Integer id) {
        Estadia e = estadiaService.findById(id);
        return ResponseEntity.ok(e);
    }
}

