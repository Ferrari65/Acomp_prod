package canaPrev.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class TalhaoRequest {

    private Integer codigo;
    private Long setorId;
    private Long culturaId;
    private LocalDate dataPlantio;
}