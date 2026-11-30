package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeRequestDTO;
import tn.esprit.autoloc.dto.EmployeResponseDTO;

@Component
public class EmployeMapper {

    public Employe toEntity(EmployeRequestDTO dto) {
        Employe entity = new Employe();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Employe entity, EmployeRequestDTO dto) {
        entity.setNom(dto.nom());
        entity.setPrenom(dto.prenom());
        entity.setRole(dto.role());
    }

    public EmployeResponseDTO toDto(Employe entity) {
        return new EmployeResponseDTO(
                entity.getIdEmploye(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getRole(),
                entity.getAgence() != null ? entity.getAgence().getIdAgence() : null
        );
    }
}
