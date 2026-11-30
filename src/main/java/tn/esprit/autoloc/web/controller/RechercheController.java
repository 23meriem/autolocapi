package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.dto.AgenceResponseDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.service.IRechercheService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/api/recherche")
@RequiredArgsConstructor
public class RechercheController {
    private final IRechercheService rechercheService;
    private final VehiculeMapper vehiculeMapper;
    private final AgenceMapper agenceMapper;
    private final ReservationMapper reservationMapper;
    private final MaintenanceMapper maintenanceMapper;
    // ===== Partie I – Recherches simples =====

    @GetMapping("/vehicules/marque/{marque}")                         // 1
    public List<VehiculeResponseDTO> parMarque(@PathVariable String marque) {
        return rechercheService.vehiculesParMarque(marque).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/categorie/{categorie}")                   // 2
    public List<VehiculeResponseDTO> parCategorie(@PathVariable CategorieVehicule categorie) {
        return rechercheService.vehiculesParCategorie(categorie).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/disponibles")                             // 3
    public List<VehiculeResponseDTO> disponibles() {
        return rechercheService.vehiculesDisponibles().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/agences/ville/{ville}")                             // 4
    public List<AgenceResponseDTO> agencesParVille(@PathVariable String ville) {
        return rechercheService.agencesParVille(ville).stream().map(agenceMapper::toDto).toList();
    }

    // ===== Partie II – Recherches partielles =====
    @GetMapping("/vehicules/marque-contient")                         // 5
    public List<VehiculeResponseDTO> marqueContient(@RequestParam String chaine) {
        return rechercheService.vehiculesMarqueContient(chaine).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/modele-commence")                         // 6
    public List<VehiculeResponseDTO> modeleCommence(@RequestParam String prefixe) {
        return rechercheService.vehiculesModeleCommencePar(prefixe).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/agences/nom-termine")                               // 7
    public List<AgenceResponseDTO> nomTermine(@RequestParam String suffixe) {
        return rechercheService.agencesNomSeTerminePar(suffixe).stream().map(agenceMapper::toDto).toList();
    }

    // ===== Partie III – Comparaisons numériques =====
    @GetMapping("/vehicules/tarif-sup")                               // 8
    public List<VehiculeResponseDTO> tarifSup(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return rechercheService.vehiculesTarifSuperieurA(tarif).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/tarif-inf")                               // 9
    public List<VehiculeResponseDTO> tarifInf(@RequestParam(defaultValue = "50") BigDecimal tarif) {
        return rechercheService.vehiculesTarifInferieurA(tarif).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/tarif-sup-egal")                          // 10
    public List<VehiculeResponseDTO> tarifSupEgal(@RequestParam(defaultValue = "80") BigDecimal tarif) {
        return rechercheService.vehiculesTarifSuperieurOuEgalA(tarif).stream().map(vehiculeMapper::toDto).toList();
    }

    // ===== Partie IV – Combinaison de critères =====
    @GetMapping("/vehicules/disponibles/marque/{marque}")             // 11
    public List<VehiculeResponseDTO> disponiblesParMarque(@PathVariable String marque) {
        return rechercheService.vehiculesDisponiblesParMarque(marque).stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/suv-ou-berline")                          // 12
    public List<VehiculeResponseDTO> suvOuBerline() {
        return rechercheService.vehiculesSuvOuBerline().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/marque/{marque}/tarif-inf")               // 13
    public List<VehiculeResponseDTO> marqueEtTarifInf(@PathVariable String marque,
                                                      @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return rechercheService.vehiculesParMarqueEtTarifInferieurA(marque, tarif)
                .stream().map(vehiculeMapper::toDto).toList();
    }

    // ===== Partie V – Dates (format yyyy-MM-dd) =====
    @GetMapping("/reservations/debut-apres")                          // 14
    public List<ReservationResponseDTO> debutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return rechercheService.reservationsDebutApres(date).stream().map(reservationMapper::toDto).toList();
    }

    @GetMapping("/reservations/fin-avant")                            // 15
    public List<ReservationResponseDTO> finAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return rechercheService.reservationsFinAvant(date).stream().map(reservationMapper::toDto).toList();
    }

    @GetMapping("/maintenances/fin-entre")                            // 16
    public List<MaintenanceResponseDTO> finEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return rechercheService.maintenancesFinEntre(debut, fin).stream().map(maintenanceMapper::toDto).toList();
    }

    // ===== Partie VI – Tri =====
    @GetMapping("/vehicules/disponibles/tri-tarif-asc")               // 17
    public List<VehiculeResponseDTO> disponiblesTriAsc() {
        return rechercheService.vehiculesDisponiblesTriesTarifCroissant()
                .stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/vehicules/tri-tarif-desc")                          // 18
    public List<VehiculeResponseDTO> triDesc() {
        return rechercheService.vehiculesTriesTarifDecroissant().stream().map(vehiculeMapper::toDto).toList();
    }
}
