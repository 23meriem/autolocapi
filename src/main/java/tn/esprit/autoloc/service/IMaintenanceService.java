package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;

import java.util.List;

public interface IMaintenanceService {
    MaintenanceResponseDTO addMaintenance(MaintenanceRequestDTO dto);
    List<MaintenanceResponseDTO> getAllMaintenances();
    MaintenanceResponseDTO getMaintenanceById(Long id);
    MaintenanceResponseDTO updateMaintenance(Long id, MaintenanceRequestDTO dto);
    void deleteMaintenance(Long id);
}
