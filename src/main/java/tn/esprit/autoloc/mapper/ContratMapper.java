package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.ContratRequestDTO;
import tn.esprit.autoloc.dto.ContratResponseDTO;

import java.util.Collections;
import java.util.List;

@Component
public class ContratMapper {

    public Contrat toEntity(ContratRequestDTO dto) {
        Contrat entity = new Contrat();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Contrat entity, ContratRequestDTO dto) {
        entity.setDateSignature(dto.dateSignature());
        entity.setMontantTotal(dto.montantTotal());
        entity.setValide(dto.valide());
    }

    public ContratResponseDTO toDto(Contrat entity) {
        List<Long> paiementIds = entity.getPaiements() == null
                ? Collections.emptyList()
                : entity.getPaiements().stream().map(Paiement::getIdPaiement).toList();

        return new ContratResponseDTO(
                entity.getIdContrat(),
                entity.getDateSignature(),
                entity.getMontantTotal(),
                entity.getValide(),
                entity.getReservation() != null ? entity.getReservation().getIdReservation() : null,
                paiementIds
        );
    }
}
