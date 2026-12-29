package io.github.gcaixeta;

/**
 * OpenClaimRequest
 */
public record OpenClaimRequest(
    String reporterName,
    String reporterEmail,
    RelationToInsured relationToInsured,
    PolicySearchType policySearchType,
    String policySearchValue,
    String lossDate,
    String lossTime,
    String lossLocation,
    String description,
    String insuredPlate,
    String otherPlate,
    String insuredCarDriver,
    String otherCarDriver,
    String witness) {
}
