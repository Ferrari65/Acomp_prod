package canaPrev.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
}