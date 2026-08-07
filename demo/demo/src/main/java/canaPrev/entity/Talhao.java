package canaPrev.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(
        name = "talhao",
        uniqueConstraints = @UniqueConstraint(columnNames = {"codigo", "setor_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class Talhao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer codigo;

    @ManyToOne
    @JoinColumn(name = "setor_id", nullable = false)
    private Setor setor;

    @ManyToOne
    @JoinColumn(name = "cultura_id")
    private Cultura cultura;

    @Column(name = "data_plantio", nullable = false)
    private LocalDate dataPlantio;
}