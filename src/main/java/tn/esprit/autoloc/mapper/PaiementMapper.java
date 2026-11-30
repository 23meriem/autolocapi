package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementRequestDTO;
import tn.esprit.autoloc.dto.PaiementResponseDTO;

@Component
public class PaiementMapper {

    public Paiement toEntity(PaiementRequestDTO dto) {
        Paiement entity = new Paiement();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Paiement entity, PaiementRequestDTO dto) {
        entity.setMontant(dto.montant());
        entity.setDatePaiement(dto.datePaiement());
        entity.setModePaiement(dto.modePaiement());
    }

    public PaiementResponseDTO toDto(Paiement entity) {
        return new PaiementResponseDTO(
                entity.getIdPaiement(),
                entity.getMontant(),
                entity.getDatePaiement(),
                entity.getModePaiement(),
                entity.getContrat() != null ? entity.getContrat().getIdContrat() : null
        );
    }
}
