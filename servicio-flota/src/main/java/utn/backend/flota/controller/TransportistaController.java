package utn.backend.flota.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import utn.backend.flota.entity.Transportista;
import utn.backend.flota.service.transportista.TransportistaService;

import java.util.List;

@RestController
@RequestMapping("/transportistas")
@RequiredArgsConstructor
public class TransportistaController {

    private final TransportistaService transportistaService;

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @GetMapping
    public ResponseEntity<List<Transportista>> getAll() {
        return ResponseEntity.ok(transportistaService.findAll());
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @GetMapping("/{id}")
    public ResponseEntity<Transportista> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(transportistaService.findById(id));
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @PostMapping
    public ResponseEntity<Transportista> create(@RequestBody Transportista transportista) {
        return ResponseEntity.ok(transportistaService.save(transportista));
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @PutMapping("/{id}")
    public ResponseEntity<Transportista> update(@PathVariable Integer id, @RequestBody Transportista transportista) {
        return ResponseEntity.ok(transportistaService.update(id, transportista));
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        transportistaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
