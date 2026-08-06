package canaPrev.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
public class MedicaoResponse {

    private Long id;
    private Integer porteCm;
    private LocalDate dataMedicao;
    private Double crescimentoDiario;

}