package canaPrev.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "cultura")
@Getter
@Setter
@NoArgsConstructor
public class Cultura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(name = "med_cresc_dia_cm", nullable = false, precision = 5, scale = 2)
    private BigDecimal mediaCrescimentoDiaCm;

    @Column(name = "altura_maxima_cm", nullable = false)
    private Integer alturaMaximaCm;

    @Column(name = "dias_ciclo", nullable = false)
    private Integer diasCiclo;

    @Column(nullable = false)
    private Boolean ativo = true;
}