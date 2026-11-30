package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    public MaintenanceController(IMaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping
    public MaintenanceResponseDTO addMaintenance(@Valid @RequestBody MaintenanceRequestDTO dto) {
        return maintenanceService.addMaintenance(dto);
    }

    @GetMapping
    public List<MaintenanceResponseDTO> getAllMaintenances() {
        return maintenanceService.getAllMaintenances();
    }

    @GetMapping("/{id}")
    public MaintenanceResponseDTO getMaintenanceById(@PathVariable("id") Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    @PutMapping("/{id}")
    public MaintenanceResponseDTO updateMaintenance(@PathVariable("id") Long id,
                                                    @Valid @RequestBody MaintenanceRequestDTO dto) {
        return maintenanceService.updateMaintenance(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteMaintenance(@PathVariable("id") Long id) {
        maintenanceService.deleteMaintenance(id);
    }
}
