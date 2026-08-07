package canaPrev.repository;

import canaPrev.entity.Cultura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CulturaRepository extends JpaRepository<Cultura, Long> {

    Optional<Cultura> findByNome(String nome);
    boolean existsByNome(String nome);
    List<Cultura> findByAtivoTrue();
}