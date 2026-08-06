package canaPrev.repository;

import canaPrev.entity.Talhao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TalhaoRepository extends JpaRepository<Talhao, Long> {

    boolean existsByCodigoAndSetorId(Integer codigo, Long setorId);

    List<Talhao> findBySetorId(Long setorId);

}