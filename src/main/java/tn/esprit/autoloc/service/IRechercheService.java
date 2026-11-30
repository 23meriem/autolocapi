package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IRechercheService {


    List<Vehicule> vehiculesParMarque(String marque);                          // 1
    List<Vehicule> vehiculesParCategorie(CategorieVehicule categorie);         // 2
    List<Vehicule> vehiculesDisponibles();                                     // 3
    List<Agence> agencesParVille(String ville);                                // 4


    List<Vehicule> vehiculesMarqueContient(String chaine);                     // 5
    List<Vehicule> vehiculesModeleCommencePar(String prefixe);                 // 6
    List<Agence> agencesNomSeTerminePar(String suffixe);                       // 7


    List<Vehicule> vehiculesTarifSuperieurA(BigDecimal tarif);                 // 8
    List<Vehicule> vehiculesTarifInferieurA(BigDecimal tarif);                 // 9
    List<Vehicule> vehiculesTarifSuperieurOuEgalA(BigDecimal tarif);           // 10


    List<Vehicule> vehiculesDisponiblesParMarque(String marque);               // 11
    List<Vehicule> vehiculesSuvOuBerline();                                    // 12
    List<Vehicule> vehiculesParMarqueEtTarifInferieurA(String marque, BigDecimal tarif); // 13


    List<Reservation> reservationsDebutApres(LocalDate date);                  // 14
    List<Reservation> reservationsFinAvant(LocalDate date);                    // 15
    List<Maintenance> maintenancesFinEntre(LocalDate debut, LocalDate fin);    // 16


    List<Vehicule> vehiculesDisponiblesTriesTarifCroissant();                  // 17
    List<Vehicule> vehiculesTriesTarifDecroissant();                           // 18
}
