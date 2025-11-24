package utn.backend.logistica.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "estadia")
public class Estadia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer idContenedor;

    private Integer cantidadDias;

    @Temporal(TemporalType.DATE)
    private LocalDate fechaIngreso;

    @Temporal(TemporalType.DATE)
    private LocalDate fechaSalida;

    private Integer diasCalculados;

    private Double costoTotal;

    private Double costoDiarioDeposito;

    @OneToOne
    @JoinColumn(name = "id_deposito", referencedColumnName = "id")
    private Deposito deposito;


    public void calcularCostoTotalyDias() {
        if (fechaSalida != null && fechaIngreso != null) {
            this.cantidadDias = (int) (fechaSalida.toEpochDay() - fechaIngreso.toEpochDay());
            this.diasCalculados = Math.max(cantidadDias, 1); // Al menos un día
            this.costoTotal = diasCalculados * costoDiarioDeposito;
        }
    }
}
