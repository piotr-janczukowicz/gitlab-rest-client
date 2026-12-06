package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusIssuable(
        @Nullable String issuableMetricImageUploadsCount,
        @Nullable String issuableMetricImageUploadsChecksumTotalCount,
        @Nullable String issuableMetricImageUploadsChecksummedCount,
        @Nullable String issuableMetricImageUploadsChecksumFailedCount,
        @Nullable String issuableMetricImageUploadsSyncedCount,
        @Nullable String issuableMetricImageUploadsFailedCount,
        @Nullable String issuableMetricImageUploadsRegistryCount,
        @Nullable String issuableMetricImageUploadsVerificationTotalCount,
        @Nullable String issuableMetricImageUploadsVerifiedCount,
        @Nullable String issuableMetricImageUploadsVerificationFailedCount,
        @Nullable String issuableMetricImageUploadsOldestUnsyncedTime,
        @Nullable String issuableMetricImageUploadsSyncedInPercentage,
        @Nullable String issuableMetricImageUploadsVerifiedInPercentage) {}
