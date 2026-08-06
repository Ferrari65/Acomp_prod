package canaPrev.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class MedicaoRequest {

    private Long talhaoId;
    private Integer porteCm;
    private LocalDate dataMedicao;

}