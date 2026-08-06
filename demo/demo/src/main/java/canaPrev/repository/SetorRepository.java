package canaPrev.repository;

import canaPrev.entity.Setor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SetorRepository extends JpaRepository<Setor, Long> {

    Optional<Setor> findByCodigo(Integer codigo);
    boolean existsByCodigo(Integer codigo);
}
