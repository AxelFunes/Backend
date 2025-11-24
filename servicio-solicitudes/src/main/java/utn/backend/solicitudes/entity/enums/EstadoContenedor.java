package utn.backend.solicitudes.entity.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EstadoContenedor {
    PENDIENTE_TRANSPORTE("Pendiente de transporte"),
    EN_TRANSITO("En tránsito"),
    EN_DEPOSITO("En depósito"),
    ENTREGADO("Entregado");

    private final String descripcion;
}
