package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PostMapping
    public VehiculeResponseDTO addVehicule(@Valid @RequestBody VehiculeRequestDTO dto) {
        return vehiculeService.addVehicule(dto);
    }

    @GetMapping
    public List<VehiculeResponseDTO> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO getVehiculeById(@PathVariable("id") Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @PutMapping("/{id}")
    public VehiculeResponseDTO updateVehicule(@PathVariable("id") Long id,
                                              @Valid @RequestBody VehiculeRequestDTO dto) {
        return vehiculeService.updateVehicule(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteVehicule(@PathVariable("id") Long id) {
        vehiculeService.deleteVehicule(id);
    }

    // Affectation / Désaffectation ManyToMany : Vehicule <-> Equipement
    @PutMapping("/affecterEquipementAVehicule/{idVehicule}/{idEquipement}")
    public VehiculeResponseDTO affecterEquipementAVehicule(@PathVariable("idVehicule") Long idVehicule,
                                                           @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.affecterEquipementAVehicule(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public void desaffecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                      @PathVariable("idEquipement") Long idEquipement) {
        vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
}
