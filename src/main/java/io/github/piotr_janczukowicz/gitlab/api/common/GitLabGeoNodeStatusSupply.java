package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoNodeStatusSupply(
        @Nullable String supplyChainAttestationsCount,
        @Nullable String supplyChainAttestationsChecksumTotalCount,
        @Nullable String supplyChainAttestationsChecksummedCount,
        @Nullable String supplyChainAttestationsChecksumFailedCount,
        @Nullable String supplyChainAttestationsSyncedCount,
        @Nullable String supplyChainAttestationsFailedCount,
        @Nullable String supplyChainAttestationsRegistryCount,
        @Nullable String supplyChainAttestationsVerificationTotalCount,
        @Nullable String supplyChainAttestationsVerifiedCount,
        @Nullable String supplyChainAttestationsVerificationFailedCount,
        @Nullable String supplyChainAttestationsOldestUnsyncedTime,
        @Nullable String supplyChainAttestationsSyncedInPercentage,
        @Nullable String supplyChainAttestationsVerifiedInPercentage) {}
