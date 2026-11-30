package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.ContratRequestDTO;
import tn.esprit.autoloc.dto.ContratResponseDTO;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
public class ContratController {

    private final IContratService contratService;

    public ContratController(IContratService contratService) {
        this.contratService = contratService;
    }

    @PostMapping
    public ContratResponseDTO addContrat(@Valid @RequestBody ContratRequestDTO dto) {
        return contratService.addContrat(dto);
    }

    @GetMapping
    public List<ContratResponseDTO> getAllContrats() {
        return contratService.getAllContrats();
    }

    @GetMapping("/{id}")
    public ContratResponseDTO getContratById(@PathVariable("id") Long id) {
        return contratService.getContratById(id);
    }

    @PutMapping("/{id}")
    public ContratResponseDTO updateContrat(@PathVariable("id") Long id,
                                            @Valid @RequestBody ContratRequestDTO dto) {
        return contratService.updateContrat(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteContrat(@PathVariable("id") Long id) {
        contratService.deleteContrat(id);
    }

    // Affectation / Désaffectation OneToOne : Contrat <-> Reservation
    @PutMapping("/affecterContratAReservation/{idContrat}/{idReservation}")
    public ContratResponseDTO affecterContratAReservation(@PathVariable("idContrat") Long idContrat,
                                                          @PathVariable("idReservation") Long idReservation) {
        return contratService.affecterContratAReservation(idContrat, idReservation);
    }

    @PutMapping("/desaffecterContratDeReservation/{idContrat}")
    public void desaffecterContratDeReservation(@PathVariable("idContrat") Long idContrat) {
        contratService.desaffecterContratDeReservation(idContrat);
    }
}
