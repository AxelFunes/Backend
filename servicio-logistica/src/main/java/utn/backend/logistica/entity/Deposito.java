package utn.backend.logistica.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "deposito")
public class Deposito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    private String direccion;

    private Double latitud;

    private Double longitud;

    private Double costoDiario;

    @OneToOne
    @JoinColumn(name = "id_ubicacion", referencedColumnName = "id", nullable = false)
    private Ubicacion ubicacion;
}
