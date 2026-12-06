package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAlert(
        @Nullable String alertManagementMetricImageUploadsCount,
        @Nullable String alertManagementMetricImageUploadsChecksumTotalCount,
        @Nullable String alertManagementMetricImageUploadsChecksummedCount,
        @Nullable String alertManagementMetricImageUploadsChecksumFailedCount,
        @Nullable String alertManagementMetricImageUploadsSyncedCount,
        @Nullable String alertManagementMetricImageUploadsFailedCount,
        @Nullable String alertManagementMetricImageUploadsRegistryCount,
        @Nullable String alertManagementMetricImageUploadsVerificationTotalCount,
        @Nullable String alertManagementMetricImageUploadsVerifiedCount,
        @Nullable String alertManagementMetricImageUploadsVerificationFailedCount,
        @Nullable String alertManagementMetricImageUploadsOldestUnsyncedTime,
        @Nullable String alertManagementMetricImageUploadsSyncedInPercentage,
        @Nullable String alertManagementMetricImageUploadsVerifiedInPercentage) {}
