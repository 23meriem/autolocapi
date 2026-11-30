package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.ContratRequestDTO;
import tn.esprit.autoloc.dto.ContratResponseDTO;

import java.util.List;

public interface IContratService {
    ContratResponseDTO addContrat(ContratRequestDTO dto);
    List<ContratResponseDTO> getAllContrats();
    ContratResponseDTO getContratById(Long id);
    ContratResponseDTO updateContrat(Long id, ContratRequestDTO dto);
    void deleteContrat(Long id);

    ContratResponseDTO affecterContratAReservation(Long idContrat, Long idReservation);
    void desaffecterContratDeReservation(Long idContrat);
}
