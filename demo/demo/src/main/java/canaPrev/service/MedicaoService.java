package canaPrev.service;

import canaPrev.dto.MedicaoRequest;
import canaPrev.dto.MedicaoResponse;
import canaPrev.entity.Medicao;
import canaPrev.entity.Talhao;
import canaPrev.repository.MedicaoRepository;
import canaPrev.repository.TalhaoRepository;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class MedicaoService {

    private final MedicaoRepository medicaoRepository;
    private final TalhaoRepository talhaoRepository;

    public MedicaoService(MedicaoRepository medicaoRepository,
                          TalhaoRepository talhaoRepository) {
        this.medicaoRepository = medicaoRepository;
        this.talhaoRepository = talhaoRepository;
    }

    public MedicaoResponse salvar(MedicaoRequest request) {

        Talhao talhao = talhaoRepository.findById(request.getTalhaoId())
                .orElseThrow(() -> new RuntimeException("Talhão não encontrado."));

        Double crescimentoDiario = 0.0;

        Optional<Medicao> ultimaMedicao =
                medicaoRepository.findTopByTalhaoIdOrderByDataMedicaoDesc(
                        request.getTalhaoId()
                );

        if (ultimaMedicao.isPresent()) {

            Medicao anterior = ultimaMedicao.get();

            long dias = ChronoUnit.DAYS.between(
                    anterior.getDataMedicao(),
                    request.getDataMedicao()
            );

            if (dias > 0) {

                int diferenca =
                        request.getPorteCm() - anterior.getPorteCm();

                crescimentoDiario = (double) diferenca / dias;
            }
        }

        Medicao medicao = new Medicao();

        medicao.setTalhao(talhao);
        medicao.setPorteCm(request.getPorteCm());
        medicao.setDataMedicao(request.getDataMedicao());

        medicao = medicaoRepository.save(medicao);

        return MedicaoResponse.builder()
                .id(medicao.getId())
                .porteCm(medicao.getPorteCm())
                .dataMedicao(medicao.getDataMedicao())
                .crescimentoDiario(crescimentoDiario)
                .build();
    }

    // ==========================
    // ATUALIZAR MEDIÇÃO
    // ==========================

    public MedicaoResponse atualizar(Long id, MedicaoRequest request) {

        Medicao medicao = medicaoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Medição não encontrada."));

        Talhao talhao = talhaoRepository.findById(request.getTalhaoId())
                .orElseThrow(() ->
                        new RuntimeException("Talhão não encontrado."));

        medicao.setTalhao(talhao);
        medicao.setPorteCm(request.getPorteCm());
        medicao.setDataMedicao(request.getDataMedicao());

        medicao = medicaoRepository.save(medicao);

        return calcularResponse(medicao);
    }

    // ==========================
    // LISTAR TODAS
    // ==========================

    public List<MedicaoResponse> listar() {

        return medicaoRepository.findAll()
                .stream()
                .map(this::converterResponse)
                .toList();
    }

    // ==========================
    // LISTAR POR TALHÃO
    // ==========================

    public List<MedicaoResponse> listarPorTalhao(Long talhaoId) {

        return medicaoRepository
                .findByTalhaoIdOrderByDataMedicaoDesc(talhaoId)
                .stream()
                .map(this::converterResponse)
                .toList();
    }

    // ==========================
    // CONVERTER RESPONSE
    // ==========================

    private MedicaoResponse converterResponse(Medicao medicao) {

        return MedicaoResponse.builder()
                .id(medicao.getId())
                .porteCm(medicao.getPorteCm())
                .dataMedicao(medicao.getDataMedicao())
                .crescimentoDiario(0.0)
                .build();
    }

    // ==========================
    // CALCULAR CRESCIMENTO
    // ==========================

    private MedicaoResponse calcularResponse(Medicao medicao) {

        Double crescimentoDiario = 0.0;

        Optional<Medicao> anterior =
                medicaoRepository
                        .findTopByTalhaoIdAndDataMedicaoLessThanOrderByDataMedicaoDesc(
                                medicao.getTalhao().getId(),
                                medicao.getDataMedicao()
                        );

        if (anterior.isPresent()) {

            long dias = ChronoUnit.DAYS.between(
                    anterior.get().getDataMedicao(),
                    medicao.getDataMedicao()
            );

            if (dias > 0) {

                int diferenca =
                        medicao.getPorteCm() - anterior.get().getPorteCm();

                crescimentoDiario = (double) diferenca / dias;
            }
        }

        return MedicaoResponse.builder()
                .id(medicao.getId())
                .porteCm(medicao.getPorteCm())
                .dataMedicao(medicao.getDataMedicao())
                .crescimentoDiario(crescimentoDiario)
                .build();
    }
}