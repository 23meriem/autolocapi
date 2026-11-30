package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;

@Component
public class MaintenanceMapper {

    public Maintenance toEntity(MaintenanceRequestDTO dto) {
        Maintenance entity = new Maintenance();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Maintenance entity, MaintenanceRequestDTO dto) {
        entity.setDateDebut(dto.dateDebut());
        entity.setDateFin(dto.dateFin());
        entity.setDescription(dto.description());
    }

    public MaintenanceResponseDTO toDto(Maintenance entity) {
        return new MaintenanceResponseDTO(
                entity.getIdMaintenance(),
                entity.getDateDebut(),
                entity.getDateFin(),
                entity.getDescription(),
                entity.getVehicule() != null ? entity.getVehicule().getIdVehicule() : null
        );
    }
}
