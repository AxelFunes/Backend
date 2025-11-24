package utn.backend.logistica.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import utn.backend.logistica.entity.enums.EstadoTramo;
import utn.backend.logistica.entity.enums.TipoTramo;

import java.time.LocalDateTime;

@Slf4j
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "tramo")
public class Tramo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_ruta", referencedColumnName = "id")
    private Ruta ruta;

    @Enumerated(EnumType.STRING)
    private TipoTramo tipo;

    @Enumerated(EnumType.STRING)
    private EstadoTramo estado;

    private Double distanciaKm;

    private Double costoAproximado;

    private Double costoReal;

    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime fechaHoraInicio;

    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime fechaHoraFin;

    private Integer idCamion;

    @OneToOne
    @JoinColumn(name = "id_ubicacion_origen", referencedColumnName = "id")
    private Ubicacion ubicacionOrigen;

    @OneToOne
    @JoinColumn(name = "id_ubicacion_destino", referencedColumnName = "id")
    private Ubicacion ubicacionDestino;


    public Integer getDuracionDias() {
        if (fechaHoraInicio != null && fechaHoraFin != null) {
            return (int) java.time.Duration.between(fechaHoraInicio, fechaHoraFin).toDays();
        }
        return null;
    }
}
