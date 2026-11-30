package tn.esprit.autoloc.dto;

import java.util.List;

public record AgenceResponseDTO(
        Long idAgence,
        String nom,
        String ville,
        String adresse,
        String telephone,
        List<Long> vehiculeIds,
        List<Long> employeIds
) {}