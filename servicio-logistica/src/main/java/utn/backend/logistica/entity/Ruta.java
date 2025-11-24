package utn.backend.logistica.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ruta")
public class Ruta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_ubicacion_origen", referencedColumnName = "id")
    private Ubicacion ubicacionOrigen;

    @ManyToOne
    @JoinColumn(name = "id_ubicacion_destino", referencedColumnName = "id")
    private Ubicacion ubicacionDestino;


    @OneToMany(mappedBy = "ruta", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Tramo> tramos;
}
