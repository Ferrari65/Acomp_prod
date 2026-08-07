package canaPrev.repository;

import canaPrev.entity.Medicao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MedicaoRepository extends JpaRepository<Medicao, Long> {

    List<Medicao> findByTalhaoIdOrderByDataMedicaoDesc(Long talhaoId);
    Optional<Medicao> findTopByTalhaoIdOrderByDataMedicaoDesc(Long talhaoId);
    Optional<Medicao> findTopByTalhaoIdAndDataMedicaoLessThanOrderByDataMedicaoDesc(
            Long talhaoId,
            LocalDate dataMedicao
    );
}