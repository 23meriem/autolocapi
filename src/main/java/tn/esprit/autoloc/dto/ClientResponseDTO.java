package tn.esprit.autoloc.dto;

import java.time.LocalDate;
import java.util.List;

public record ClientResponseDTO(
        Long idClient,
        String nom,
        String prenom,
        String email,
        String telephone,
        String numPermis,
        LocalDate dateInscription,
        List<Long> reservationIds
) {}
