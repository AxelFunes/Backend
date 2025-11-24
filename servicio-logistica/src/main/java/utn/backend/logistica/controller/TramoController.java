package utn.backend.logistica.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import utn.backend.logistica.dto.request.AsignarCamionDTO;
import utn.backend.logistica.dto.response.TramoResponseDTO;
import utn.backend.logistica.service.tramo.TramoService;

@RestController
@RequestMapping("/tramos")
@RequiredArgsConstructor
public class TramoController {

    private final TramoService tramoService;

    @PatchMapping("/{id}/camion")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    public ResponseEntity<TramoResponseDTO> asignarCamion(
            @PathVariable Integer id,
            @RequestBody AsignarCamionDTO asignarCamionDTO
    ) {
        TramoResponseDTO tramoResponseDTO = tramoService.asignarCamion(id, asignarCamionDTO.idCamion());
        return ResponseEntity.ok(tramoResponseDTO);
    }

    @PatchMapping("/{id}/finalizar")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','TRANSPORTISTA')")
    public ResponseEntity<TramoResponseDTO> finalizarTramo(@PathVariable Integer id) {
        TramoResponseDTO tramoResponseDTO = tramoService.finalizarTramo(id);
        return ResponseEntity.ok(tramoResponseDTO);
    }

    @PatchMapping("/{id}/iniciar")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','TRANSPORTISTA')")
    public ResponseEntity<TramoResponseDTO> iniciarTramo(@PathVariable Integer id) {
        TramoResponseDTO tramoResponseDTO = tramoService.iniciarTramo(id);
        return ResponseEntity.ok(tramoResponseDTO);
    }
}
