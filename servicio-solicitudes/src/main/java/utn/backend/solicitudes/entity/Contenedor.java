package utn.backend.solicitudes.entity;

import jakarta.persistence.*;
import lombok.*;
import utn.backend.solicitudes.entity.enums.EstadoContenedor;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "contenedor")
public class Contenedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String identificador;

    private Double volumen;

    private Double peso;

    @Enumerated(EnumType.STRING)
    private EstadoContenedor estado;

    private Integer idUbicacion;
}
