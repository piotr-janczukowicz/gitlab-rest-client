package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusDesign(
        @Nullable Integer designManagementActionUploadsCount,
        @Nullable Integer designManagementActionUploadsChecksumTotalCount,
        @Nullable Integer designManagementActionUploadsChecksummedCount,
        @Nullable Integer designManagementActionUploadsChecksumFailedCount,
        @Nullable Integer designManagementActionUploadsSyncedCount,
        @Nullable Integer designManagementActionUploadsFailedCount,
        @Nullable Integer designManagementActionUploadsRegistryCount,
        @Nullable Integer designManagementActionUploadsVerificationTotalCount,
        @Nullable Integer designManagementActionUploadsVerifiedCount,
        @Nullable Integer designManagementActionUploadsVerificationFailedCount,
        @Nullable Integer designManagementActionUploadsOldestUnsyncedTime,
        @Nullable Integer designManagementRepositoriesCount,
        @Nullable Integer designManagementRepositoriesChecksumTotalCount,
        @Nullable Integer designManagementRepositoriesChecksummedCount,
        @Nullable Integer designManagementRepositoriesChecksumFailedCount,
        @Nullable Integer designManagementRepositoriesSyncedCount,
        @Nullable Integer designManagementRepositoriesFailedCount,
        @Nullable Integer designManagementRepositoriesRegistryCount,
        @Nullable Integer designManagementRepositoriesVerificationTotalCount,
        @Nullable Integer designManagementRepositoriesVerifiedCount,
        @Nullable Integer designManagementRepositoriesVerificationFailedCount,
        @Nullable Integer designManagementRepositoriesOldestUnsyncedTime,
        @Nullable String designManagementActionUploadsSyncedInPercentage,
        @Nullable String designManagementActionUploadsVerifiedInPercentage,
        @Nullable String designManagementRepositoriesSyncedInPercentage,
        @Nullable String designManagementRepositoriesVerifiedInPercentage) {}
