package utn.backend.solicitudes.entity;

import jakarta.persistence.*;
import lombok.*;
import utn.backend.solicitudes.entity.enums.EstadoSolicitud;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "solicitud")
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Double costoEstimado;

    private Integer tiempoEstimadoDias;

    private Double costoFinal;

    private Integer tiempoFinalDias;

    @Enumerated(EnumType.STRING)
    private EstadoSolicitud estado;

    @OneToOne
    @JoinColumn(name = "id_contenedor", referencedColumnName = "id")
    private Contenedor contenedor;

    @ManyToOne
    @JoinColumn(name = "id_cliente", referencedColumnName = "id")
    private Cliente cliente;

    private String ubicacionOrigen;

    private String ubicacionDestino;

    private Integer idRuta;

    private Integer idTarifa;
}
