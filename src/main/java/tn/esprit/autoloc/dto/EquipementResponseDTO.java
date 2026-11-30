package tn.esprit.autoloc.dto;

import java.util.List;

public record EquipementResponseDTO(
        Long idEquipement,
        String libelle,
        List<Long> vehiculeIds
) {}
