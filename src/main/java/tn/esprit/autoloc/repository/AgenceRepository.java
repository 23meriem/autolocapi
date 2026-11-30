package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // 4. ville = ?
    List<Agence> findByVille(String ville);

    // 7. nom LIKE %x
    List<Agence> findByNomEndingWithIgnoreCase(String suffixe);
}
