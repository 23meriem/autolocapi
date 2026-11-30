package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.EquipementRequestDTO;
import tn.esprit.autoloc.dto.EquipementResponseDTO;

import java.util.List;

public interface IEquipementService {
    EquipementResponseDTO addEquipement(EquipementRequestDTO dto);
    List<EquipementResponseDTO> getAllEquipements();
    EquipementResponseDTO getEquipementById(Long id);
    EquipementResponseDTO updateEquipement(Long id, EquipementRequestDTO dto);
    void deleteEquipement(Long id);
}
