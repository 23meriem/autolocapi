package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;

import java.util.Collections;
import java.util.List;

@Component
public class VehiculeMapper {

    public Vehicule toEntity(VehiculeRequestDTO dto) {
        Vehicule entity = new Vehicule();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Vehicule entity, VehiculeRequestDTO dto) {
        entity.setImmatriculation(dto.immatriculation());
        entity.setMarque(dto.marque());
        entity.setModele(dto.modele());
        entity.setCategorie(dto.categorie());
        entity.setTarifJournalier(dto.tarifJournalier());
        entity.setStatut(dto.statut());
    }

    public VehiculeResponseDTO toDto(Vehicule entity) {
        List<Long> equipementIds = entity.getEquipements() == null
                ? Collections.emptyList()
                : entity.getEquipements().stream().map(Equipement::getIdEquipement).toList();

        return new VehiculeResponseDTO(
                entity.getIdVehicule(),
                entity.getImmatriculation(),
                entity.getMarque(),
                entity.getModele(),
                entity.getCategorie(),
                entity.getTarifJournalier(),
                entity.getStatut(),
                entity.getAgence() != null ? entity.getAgence().getIdAgence() : null,
                equipementIds
        );
    }
}
