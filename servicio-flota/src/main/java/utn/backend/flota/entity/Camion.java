package utn.backend.flota.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "camion")
public class Camion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String patente;

    private Double capacidadPeso;

    private Double capacidadVolumen;

    private Boolean disponible;

    private Double costoBaseKm;

    private Double consumoCombustiblePromedio;

    @OneToOne
    @JoinColumn(name = "id_transportista", referencedColumnName = "id")
    private Transportista transportista;
}
