package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;

@Component
public class ReservationMapper {

    public Reservation toEntity(ReservationRequestDTO dto) {
        Reservation entity = new Reservation();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Reservation entity, ReservationRequestDTO dto) {
        entity.setDateDebut(dto.dateDebut());
        entity.setDateFin(dto.dateFin());
        entity.setStatut(dto.statut());
    }

    public ReservationResponseDTO toDto(Reservation entity) {
        return new ReservationResponseDTO(
                entity.getIdReservation(),
                entity.getDateDebut(),
                entity.getDateFin(),
                entity.getStatut(),
                entity.getVehicule() != null ? entity.getVehicule().getIdVehicule() : null,
                entity.getClient() != null ? entity.getClient().getIdClient() : null,
                entity.getContrat() != null ? entity.getContrat().getIdContrat() : null
        );
    }
}
