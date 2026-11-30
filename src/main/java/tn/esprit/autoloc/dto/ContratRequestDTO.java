package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratRequestDTO(
        @NotNull LocalDate dateSignature,
        @NotNull @DecimalMin("0.0") BigDecimal montantTotal,
        @NotNull Boolean valide
) {}
