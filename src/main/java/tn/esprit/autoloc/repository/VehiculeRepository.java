package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    // 1.
    List<Vehicule> findByMarque(String marque);
    // 2.
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    // 3.
    List<Vehicule> findByStatut(StatutVehicule statut);
    // 5.
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);
    // 6.
    List<Vehicule> findByModeleStartingWithIgnoreCase(String prefixe);
    // 8.
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    // 9.
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    // 10.
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
    // 11.
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    // 12.
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);
    List<Vehicule> findByCategorieIn(Collection<CategorieVehicule> categories);
    // 13.
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);
    // 17.
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    // 18.
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
