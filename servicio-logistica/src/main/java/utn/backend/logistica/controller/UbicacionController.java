package utn.backend.logistica.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import utn.backend.logistica.dto.response.UbicacionDTO;
import utn.backend.logistica.entity.Ubicacion;
import utn.backend.logistica.mapper.UbicacionMapper;
import utn.backend.logistica.service.ubicacion.UbicacionService;

@RestController
@RequestMapping("/ubicaciones")
@RequiredArgsConstructor
public class UbicacionController {

    private final UbicacionService ubicacionService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    public ResponseEntity<UbicacionDTO> crearUbicacion(@RequestBody UbicacionDTO ubicacionDTO) {
        var ubicacion = ubicacionService.save(ubicacionDTO);
        return ResponseEntity.ok(UbicacionMapper.toDTO(ubicacion));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    public ResponseEntity<UbicacionDTO> obtenerUbicacion(@PathVariable Integer id) {
        Ubicacion ubicacion = ubicacionService.obtenerUbicacionPorId(id);
        return ResponseEntity.ok(UbicacionMapper.toDTO(ubicacion));
    }
}
