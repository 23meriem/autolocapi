package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;

import java.util.Collections;
import java.util.List;

@Component
public class AgenceMapper {

    public Agence toEntity(AgenceRequestDTO dto) {
        Agence agence = new Agence();
        updateEntity(agence, dto);
        return agence;
    }

    public void updateEntity(Agence agence, AgenceRequestDTO dto) {
        agence.setNom(dto.nom());
        agence.setVille(dto.ville());
        agence.setAdresse(dto.adresse());
        agence.setTelephone(dto.telephone());
    }

    public AgenceResponseDTO toDto(Agence agence) {
        List<Long> vehiculeIds = agence.getVehicules() == null
                ? Collections.emptyList()
                : agence.getVehicules().stream().map(Vehicule::getIdVehicule).toList();

        List<Long> employeIds = agence.getEmployes() == null
                ? Collections.emptyList()
                : agence.getEmployes().stream().map(Employe::getIdEmploye).toList();

        return new AgenceResponseDTO(
                agence.getIdAgence(),
                agence.getNom(),
                agence.getVille(),
                agence.getAdresse(),
                agence.getTelephone(),
                vehiculeIds,
                employeIds
        );
    }
}