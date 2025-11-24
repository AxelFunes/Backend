package utn.backend.flota.controller;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import utn.backend.flota.dto.response.CamionResponseDTO;
import utn.backend.flota.dto.response.CamionesAptosDTO;
import utn.backend.flota.service.camion.CamionService;

@RestController
@RequestMapping("/camiones")
@RequiredArgsConstructor
@Validated
public class CamionController {

    private final CamionService camionService;

    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CLIENTE')")
    @GetMapping("/aptos")
    public ResponseEntity<CamionesAptosDTO> getCamionesAptos(@RequestParam @NotNull Double peso, @RequestParam @NotNull Double volumen) {
        CamionesAptosDTO response = camionService.getCamionesAptos(peso, volumen);
        return ResponseEntity.ok().body(response);

    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @GetMapping("/{id}")
    public ResponseEntity<CamionResponseDTO> getCamionById(@PathVariable Integer id) {
        CamionResponseDTO response = camionService.getCamionById(id);
        return ResponseEntity.ok().body(response);

    }

}
