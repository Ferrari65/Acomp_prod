package canaPrev.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "medicao")
@Getter
@Setter
@NoArgsConstructor
public class Medicao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dataMedicao;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updateDataMedicao;

    @Column(nullable = false)
    private Integer porteCm;

    @ManyToOne
    @JoinColumn(name = "talhao_id")
    private Talhao talhao;
}
