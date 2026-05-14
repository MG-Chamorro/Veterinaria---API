package ni.edu.uam.veterinaria_api.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "duenos")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Dueno {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dueno")
    private Long id;

    @Column(name = "nombre_dueno", nullable = false, length = 100)
    private String nombre;

    @Column(name = "cedula", nullable = false, unique = true, length = 16)
    private String cedula;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @OneToMany(mappedBy = "dueno", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @ToString.Exclude
    private List<Mascota> mascotas = new ArrayList<>();
}