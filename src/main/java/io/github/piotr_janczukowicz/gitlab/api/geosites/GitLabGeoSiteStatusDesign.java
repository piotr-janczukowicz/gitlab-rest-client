package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusDesign(
        @Nullable String designManagementActionUploadsCount,
        @Nullable String designManagementActionUploadsChecksumTotalCount,
        @Nullable String designManagementActionUploadsChecksummedCount,
        @Nullable String designManagementActionUploadsChecksumFailedCount,
        @Nullable String designManagementActionUploadsSyncedCount,
        @Nullable String designManagementActionUploadsFailedCount,
        @Nullable String designManagementActionUploadsRegistryCount,
        @Nullable String designManagementActionUploadsVerificationTotalCount,
        @Nullable String designManagementActionUploadsVerifiedCount,
        @Nullable String designManagementActionUploadsVerificationFailedCount,
        @Nullable String designManagementActionUploadsOldestUnsyncedTime,
        @Nullable String designManagementRepositoriesCount,
        @Nullable String designManagementRepositoriesChecksumTotalCount,
        @Nullable String designManagementRepositoriesChecksummedCount,
        @Nullable String designManagementRepositoriesChecksumFailedCount,
        @Nullable String designManagementRepositoriesSyncedCount,
        @Nullable String designManagementRepositoriesFailedCount,
        @Nullable String designManagementRepositoriesRegistryCount,
        @Nullable String designManagementRepositoriesVerificationTotalCount,
        @Nullable String designManagementRepositoriesVerifiedCount,
        @Nullable String designManagementRepositoriesVerificationFailedCount,
        @Nullable String designManagementRepositoriesOldestUnsyncedTime,
        @Nullable String designManagementActionUploadsSyncedInPercentage,
        @Nullable String designManagementActionUploadsVerifiedInPercentage,
        @Nullable String designManagementRepositoriesSyncedInPercentage,
        @Nullable String designManagementRepositoriesVerifiedInPercentage) {}
