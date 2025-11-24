package utn.backend.logistica.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import utn.backend.logistica.entity.Deposito;
import utn.backend.logistica.service.deposito.DepositoService;

import java.util.List;

@RestController
@RequestMapping("/depositos")
@RequiredArgsConstructor
public class DepositoController {

    private final DepositoService depositoService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    public ResponseEntity<List<Deposito>> getAllDepositos() {
        List<Deposito> depositos = depositoService.obtenerDepositos();
        return ResponseEntity.ok(depositos);
    }

    @GetMapping("/ubicacion/{idUbicacion}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    public ResponseEntity<Deposito> getDepositoByUbicacion(@PathVariable("idUbicacion") Integer idUbicacion) {
        Deposito deposito = depositoService.obtenerDepositoPorIdUbicacion(idUbicacion);
        return ResponseEntity.ok(deposito);
    }
}

