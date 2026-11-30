package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ClientRequestDTO;
import tn.esprit.autoloc.dto.ClientResponseDTO;

import java.util.Collections;
import java.util.List;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequestDTO dto) {
        Client entity = new Client();
        updateEntity(entity, dto);
        return entity;
    }

    public void updateEntity(Client entity, ClientRequestDTO dto) {
        entity.setNom(dto.nom());
        entity.setPrenom(dto.prenom());
        entity.setEmail(dto.email());
        entity.setTelephone(dto.telephone());
        entity.setNumPermis(dto.numPermis());
        entity.setDateInscription(dto.dateInscription());
    }

    public ClientResponseDTO toDto(Client entity) {
        List<Long> reservationIds = entity.getReservations() == null
                ? Collections.emptyList()
                : entity.getReservations().stream().map(Reservation::getIdReservation).toList();

        return new ClientResponseDTO(
                entity.getIdClient(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getEmail(),
                entity.getTelephone(),
                entity.getNumPermis(),
                entity.getDateInscription(),
                reservationIds
        );
    }
}
