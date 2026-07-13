package mohamedjaouad.prog_u5_w2.repositories;

import mohamedjaouad.prog_u5_w2.entities.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DipendentiRepository extends JpaRepository<Dipendente, UUID> {
    boolean existsByEmail(String email);
    Optional<Dipendente> findByEmail(String email);
}
