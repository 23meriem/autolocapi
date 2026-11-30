package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.EquipementRequestDTO;
import tn.esprit.autoloc.dto.EquipementResponseDTO;

import java.util.Collections;
import java.util.List;

@Component
public class EquipementMapper {

    public Equipement toEntity(EquipementRequestDTO dto) {
        Equipement entity = new Equipement();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Equipement entity, EquipementRequestDTO dto) {
        entity.setLibelle(dto.libelle());
    }

    public EquipementResponseDTO toDto(Equipement entity) {
        List<Long> vehiculeIds = entity.getVehicules() == null
                ? Collections.emptyList()
                : entity.getVehicules().stream().map(Vehicule::getIdVehicule).toList();

        return new EquipementResponseDTO(
                entity.getIdEquipement(),
                entity.getLibelle(),
                vehiculeIds
        );
    }
}
