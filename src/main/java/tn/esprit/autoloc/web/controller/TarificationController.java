package tn.esprit.autoloc.web.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.service.TarificationService;

@RestController
@RequestMapping("/api/tarification")
public class TarificationController {

    private final TarificationService tarificationService;
    private final IVehiculeService vehiculeService;

    public TarificationController(TarificationService tarificationService,
                                  IVehiculeService vehiculeService) {
        this.tarificationService = tarificationService;
        this.vehiculeService = vehiculeService;
    }

    @GetMapping("/vehicule/{id}")
    public double calculer(@PathVariable("id") Long id,
                           @RequestParam("jours") int jours,
                           @RequestParam(value = "type", defaultValue = "standard") String type) {
        VehiculeResponseDTO vehicule = vehiculeService.getVehiculeById(id);
        return tarificationService.calculerPrix(type, vehicule.tarifJournalier().doubleValue(), jours);
    }
}