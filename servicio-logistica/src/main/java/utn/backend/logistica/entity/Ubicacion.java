package utn.backend.logistica.entity;

import jakarta.persistence.*;
import lombok.*;
import utn.backend.logistica.entity.enums.TipoUbicacion;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ubicacion")
public class Ubicacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private TipoUbicacion tipo;

    @Column(nullable = false)
    private String direccion;

    @Column(nullable = false)
    private Double latitud;

    @Column(nullable = false)
    private Double longitud;

    //@OneToOne
    //@JoinColumn(name = "deposito_id", referencedColumnName = "id")
    //private Deposito deposito;
}
