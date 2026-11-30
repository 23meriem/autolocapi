package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.PaiementRequestDTO;
import tn.esprit.autoloc.dto.PaiementResponseDTO;

import java.util.List;

public interface IPaiementService {
    PaiementResponseDTO addPaiement(PaiementRequestDTO dto);
    List<PaiementResponseDTO> getAllPaiements();
    PaiementResponseDTO getPaiementById(Long id);
    PaiementResponseDTO updatePaiement(Long id, PaiementRequestDTO dto);
    void deletePaiement(Long id);
}
