package io.github.gcaixeta;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * OpenClaimRequest
 */
public record OpenClaimRequest(
    @NotBlank String reporterName,
    @NotBlank String reporterEmail,
    @NotNull RelationToInsured relationToInsured,
    @NotNull PolicySearchType policySearchType,
    @NotNull String policySearchValue,
    @NotNull LocalDate lossDate,
    @NotNull LocalTime lossTime,
    @NotBlank String lossLocation,
    @NotBlank @Size(max = 4000) String description,
    String insuredPlate,
    String otherPlate,
    String insuredCarDriver,
    String otherCarDriver,
    String witness) {
}
