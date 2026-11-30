package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
public class MaintenanceService implements IMaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final MaintenanceMapper maintenanceMapper;

    public MaintenanceService(MaintenanceRepository maintenanceRepository,
                              VehiculeRepository vehiculeRepository,
                              MaintenanceMapper maintenanceMapper) {
        this.maintenanceRepository = maintenanceRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.maintenanceMapper = maintenanceMapper;
    }

    @Override
    @Transactional
    public MaintenanceResponseDTO addMaintenance(MaintenanceRequestDTO dto) {
        Maintenance maintenance = maintenanceMapper.toEntity(dto);
        applyRelations(maintenance, dto);
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceResponseDTO> getAllMaintenances() {
        return maintenanceRepository.findAll().stream()
                .map(maintenanceMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MaintenanceResponseDTO getMaintenanceById(Long id) {
        return maintenanceMapper.toDto(findMaintenanceOrThrow(id));
    }

    @Override
    @Transactional
    public MaintenanceResponseDTO updateMaintenance(Long id, MaintenanceRequestDTO dto) {
        Maintenance maintenance = findMaintenanceOrThrow(id);
        maintenanceMapper.updateEntity(maintenance, dto);
        applyRelations(maintenance, dto);
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    @Transactional
    public void deleteMaintenance(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new EntityNotFoundException("Maintenance introuvable : " + id);
        }
        maintenanceRepository.deleteById(id);
    }

    private void applyRelations(Maintenance maintenance, MaintenanceRequestDTO dto) {
        if (dto.idVehicule() != null) {
            maintenance.setVehicule(vehiculeRepository.findById(dto.idVehicule())
                    .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + dto.idVehicule())));
        }
    }

    private Maintenance findMaintenanceOrThrow(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Maintenance introuvable : " + id));
    }
}
