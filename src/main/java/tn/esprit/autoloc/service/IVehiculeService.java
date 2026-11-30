package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;

import java.util.List;

public interface IVehiculeService {
    VehiculeResponseDTO addVehicule(VehiculeRequestDTO dto);
    List<VehiculeResponseDTO> getAllVehicules();
    VehiculeResponseDTO getVehiculeById(Long id);
    VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO dto);
    void deleteVehicule(Long id);

    VehiculeResponseDTO affecterEquipementAVehicule(Long idVehicule, Long idEquipement);
    void desaffecterEquipement(Long idVehicule, Long idEquipement);
}
