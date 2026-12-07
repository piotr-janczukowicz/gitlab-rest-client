package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusIssuable(
        @Nullable Integer issuableMetricImageUploadsCount,
        @Nullable Integer issuableMetricImageUploadsChecksumTotalCount,
        @Nullable Integer issuableMetricImageUploadsChecksummedCount,
        @Nullable Integer issuableMetricImageUploadsChecksumFailedCount,
        @Nullable Integer issuableMetricImageUploadsSyncedCount,
        @Nullable Integer issuableMetricImageUploadsFailedCount,
        @Nullable Integer issuableMetricImageUploadsRegistryCount,
        @Nullable Integer issuableMetricImageUploadsVerificationTotalCount,
        @Nullable Integer issuableMetricImageUploadsVerifiedCount,
        @Nullable Integer issuableMetricImageUploadsVerificationFailedCount,
        @Nullable Integer issuableMetricImageUploadsOldestUnsyncedTime,
        @Nullable String issuableMetricImageUploadsSyncedInPercentage,
        @Nullable String issuableMetricImageUploadsVerifiedInPercentage) {}
