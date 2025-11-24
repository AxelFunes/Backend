package utn.backend.tarifas.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import utn.backend.tarifas.dto.response.TarifaDTO;
import utn.backend.tarifas.entity.Tarifa;
import utn.backend.tarifas.service.TarifaService;

@RestController
@RequestMapping("/tarifas")
@RequiredArgsConstructor
public class TarifasController {

    private final TarifaService tarifaService;

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CLIENTE')")
    public ResponseEntity<TarifaDTO> getTarifaById(@PathVariable Integer id) {
        return ResponseEntity.ok(tarifaService.getTarifaById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Tarifa> crearTarifa(@RequestBody Tarifa tarifa) {
        Tarifa creada = tarifaService.crearTarifa(tarifa);
        return ResponseEntity.status(201).body(creada);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Tarifa> actualizarTarifa(@PathVariable Integer id, @RequestBody Tarifa tarifa) {
        Tarifa actualizada = tarifaService.actualizarTarifa(id, tarifa);
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Void> eliminarTarifa(@PathVariable Integer id) {
        tarifaService.eliminarTarifa(id);
        return ResponseEntity.noContent().build();
    }

}
