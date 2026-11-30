package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;

import java.util.List;

public interface IAgenceService {
    AgenceResponseDTO addAgence(AgenceRequestDTO dto);
    List<AgenceResponseDTO> getAllAgences();
    AgenceResponseDTO getAgenceById(Long id);
    AgenceResponseDTO updateAgence(Long id, AgenceRequestDTO dto);
    void deleteAgence(Long id);
    AgenceResponseDTO affecterVehiculeAAgence(Long idAgence, Long idVehicule);
}