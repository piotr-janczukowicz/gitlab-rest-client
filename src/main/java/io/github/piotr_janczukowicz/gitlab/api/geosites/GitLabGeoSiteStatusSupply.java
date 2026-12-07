package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusSupply(
        @Nullable Integer supplyChainAttestationsCount,
        @Nullable Integer supplyChainAttestationsChecksumTotalCount,
        @Nullable Integer supplyChainAttestationsChecksummedCount,
        @Nullable Integer supplyChainAttestationsChecksumFailedCount,
        @Nullable Integer supplyChainAttestationsSyncedCount,
        @Nullable Integer supplyChainAttestationsFailedCount,
        @Nullable Integer supplyChainAttestationsRegistryCount,
        @Nullable Integer supplyChainAttestationsVerificationTotalCount,
        @Nullable Integer supplyChainAttestationsVerifiedCount,
        @Nullable Integer supplyChainAttestationsVerificationFailedCount,
        @Nullable Integer supplyChainAttestationsOldestUnsyncedTime,
        @Nullable String supplyChainAttestationsSyncedInPercentage,
        @Nullable String supplyChainAttestationsVerifiedInPercentage) {}
