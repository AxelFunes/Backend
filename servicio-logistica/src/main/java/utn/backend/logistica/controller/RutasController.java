package utn.backend.logistica.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import utn.backend.logistica.dto.request.RutaDTO;
import utn.backend.logistica.dto.response.RutaResponseDTO;
import utn.backend.logistica.dto.response.RutasTentativasDTO;
import utn.backend.logistica.service.ruta.RutasService;

@RestController
@RequestMapping("/rutas")
@RequiredArgsConstructor
@Validated
public class RutasController {

    private final RutasService rutasService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CLIENTE')")
    public ResponseEntity<RutasTentativasDTO> consultarRutasTentativas(@PathParam("solicitudId") @NotNull Integer solicitudId) {
        RutasTentativasDTO response = rutasService.consultarRutasTentativas(solicitudId);
        return ResponseEntity.ok().body(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CLIENTE')")
    public ResponseEntity<RutaResponseDTO> crearRuta(@RequestBody @Valid RutaDTO rutaDTO) {
        RutaResponseDTO response = rutasService.crearRuta(rutaDTO);
        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{rutaTentativaId}/asignar/{solicitudId}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','CLIENTE')")
    public ResponseEntity<RutaResponseDTO> asignarRutaTentativa(
            @PathVariable Integer solicitudId,
            @PathVariable Integer rutaTentativaId) {
        RutaResponseDTO response = rutasService.asignarRutaTentativa(solicitudId, rutaTentativaId);
        return ResponseEntity.ok().body(response);
    }

}
