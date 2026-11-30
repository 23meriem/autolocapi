package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.PaiementRequestDTO;
import tn.esprit.autoloc.dto.PaiementResponseDTO;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    private final IPaiementService paiementService;

    public PaiementController(IPaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @PostMapping
    public PaiementResponseDTO addPaiement(@Valid @RequestBody PaiementRequestDTO dto) {
        return paiementService.addPaiement(dto);
    }

    @GetMapping
    public List<PaiementResponseDTO> getAllPaiements() {
        return paiementService.getAllPaiements();
    }

    @GetMapping("/{id}")
    public PaiementResponseDTO getPaiementById(@PathVariable("id") Long id) {
        return paiementService.getPaiementById(id);
    }

    @PutMapping("/{id}")
    public PaiementResponseDTO updatePaiement(@PathVariable("id") Long id,
                                              @Valid @RequestBody PaiementRequestDTO dto) {
        return paiementService.updatePaiement(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletePaiement(@PathVariable("id") Long id) {
        paiementService.deletePaiement(id);
    }
}
