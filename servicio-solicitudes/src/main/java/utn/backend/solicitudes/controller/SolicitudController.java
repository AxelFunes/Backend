package utn.backend.solicitudes.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import utn.backend.solicitudes.dto.request.AsignarRutaDTO;
import utn.backend.solicitudes.dto.request.SolicitudDTO;
import utn.backend.solicitudes.dto.request.finRutaDTO;
import utn.backend.solicitudes.dto.response.SolicitudResponseDTO;
import utn.backend.solicitudes.service.solicitud.SolicitudService;


@RestController
@RequestMapping("/solicitudes")
@RequiredArgsConstructor
public class SolicitudController {

    private final SolicitudService solicitudService;

    @PostMapping
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<SolicitudResponseDTO> crearSolicitud(@RequestBody SolicitudDTO solicitudDTO) {
        SolicitudResponseDTO dto = solicitudService.crearSolicitud(solicitudDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<SolicitudResponseDTO> getSolicitudPorId(@PathVariable("id") Integer id) {
        SolicitudResponseDTO dto = solicitudService.getSolicitudPorId(id);
        return ResponseEntity.ok(dto);
    }

    @PatchMapping("/ruta/{id}/finalizar")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<SolicitudResponseDTO> procesarFinRuta(
            @PathVariable("id") Integer idRuta,
            @RequestBody finRutaDTO finRutaDTO) {
        SolicitudResponseDTO dto = solicitudService.procesarFinRuta(idRuta, finRutaDTO);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/ruta/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<SolicitudResponseDTO> getSolicitudByRutaId(@PathVariable("id") Integer idRuta) {
        SolicitudResponseDTO dto = solicitudService.getSolicitudByRutaId(idRuta);
        return ResponseEntity.ok(dto);
    }

    @PatchMapping("/{solicitudId}/ruta")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<SolicitudResponseDTO> asignarRutaASolicitud(
            @PathVariable("solicitudId") Integer solicitudId,
            @RequestBody AsignarRutaDTO asignarRutaDTO) {
        SolicitudResponseDTO dto = solicitudService.asignarRutaASolicitud(solicitudId, asignarRutaDTO);
        return ResponseEntity.ok(dto);
    }
}
