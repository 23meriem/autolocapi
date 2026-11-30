package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
public class AgenceController {

    private final IAgenceService agenceService;

    public AgenceController(IAgenceService agenceService) {
        this.agenceService = agenceService;
    }

    @PostMapping
    public AgenceResponseDTO addAgence(@Valid @RequestBody AgenceRequestDTO dto) {
        return agenceService.addAgence(dto);
    }

    @GetMapping
    public List<AgenceResponseDTO> getAllAgences() {
        return agenceService.getAllAgences();
    }

    @GetMapping("/{id}")
    public AgenceResponseDTO getAgenceById(@PathVariable("id") Long id) {
        return agenceService.getAgenceById(id);
    }

    @PutMapping("/{id}")
    public AgenceResponseDTO updateAgence(@PathVariable("id") Long id,
                                          @Valid @RequestBody AgenceRequestDTO dto) {
        return agenceService.updateAgence(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteAgence(@PathVariable("id") Long id) {
        agenceService.deleteAgence(id);
    }

    @PutMapping("/affecterVehiculeAAgence/{idAgence}/{idVehicule}")
    public AgenceResponseDTO affecterVehiculeAAgence(@PathVariable("idAgence") Long idAgence,
                                                     @PathVariable("idVehicule") Long idVehicule) {
        return agenceService.affecterVehiculeAAgence(idAgence, idVehicule);
    }
}