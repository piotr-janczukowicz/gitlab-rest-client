package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAlert(
        @Nullable Integer alertManagementMetricImageUploadsCount,
        @Nullable Integer alertManagementMetricImageUploadsChecksumTotalCount,
        @Nullable Integer alertManagementMetricImageUploadsChecksummedCount,
        @Nullable Integer alertManagementMetricImageUploadsChecksumFailedCount,
        @Nullable Integer alertManagementMetricImageUploadsSyncedCount,
        @Nullable Integer alertManagementMetricImageUploadsFailedCount,
        @Nullable Integer alertManagementMetricImageUploadsRegistryCount,
        @Nullable Integer alertManagementMetricImageUploadsVerificationTotalCount,
        @Nullable Integer alertManagementMetricImageUploadsVerifiedCount,
        @Nullable Integer alertManagementMetricImageUploadsVerificationFailedCount,
        @Nullable Integer alertManagementMetricImageUploadsOldestUnsyncedTime,
        @Nullable String alertManagementMetricImageUploadsSyncedInPercentage,
        @Nullable String alertManagementMetricImageUploadsVerifiedInPercentage) {}
