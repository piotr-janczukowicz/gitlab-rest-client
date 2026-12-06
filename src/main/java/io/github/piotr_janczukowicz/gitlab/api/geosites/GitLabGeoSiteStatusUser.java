package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusUser(
        @Nullable String userPermissionExportUploadUploadsCount,
        @Nullable String userPermissionExportUploadUploadsChecksumTotalCount,
        @Nullable String userPermissionExportUploadUploadsChecksummedCount,
        @Nullable String userPermissionExportUploadUploadsChecksumFailedCount,
        @Nullable String userPermissionExportUploadUploadsSyncedCount,
        @Nullable String userPermissionExportUploadUploadsFailedCount,
        @Nullable String userPermissionExportUploadUploadsRegistryCount,
        @Nullable String userPermissionExportUploadUploadsVerificationTotalCount,
        @Nullable String userPermissionExportUploadUploadsVerifiedCount,
        @Nullable String userPermissionExportUploadUploadsVerificationFailedCount,
        @Nullable String userPermissionExportUploadUploadsOldestUnsyncedTime,
        @Nullable String userUploadsCount,
        @Nullable String userUploadsChecksumTotalCount,
        @Nullable String userUploadsChecksummedCount,
        @Nullable String userUploadsChecksumFailedCount,
        @Nullable String userUploadsSyncedCount,
        @Nullable String userUploadsFailedCount,
        @Nullable String userUploadsRegistryCount,
        @Nullable String userUploadsVerificationTotalCount,
        @Nullable String userUploadsVerifiedCount,
        @Nullable String userUploadsVerificationFailedCount,
        @Nullable String userUploadsOldestUnsyncedTime,
        @Nullable String userPermissionExportUploadUploadsSyncedInPercentage,
        @Nullable String userPermissionExportUploadUploadsVerifiedInPercentage,
        @Nullable String userUploadsSyncedInPercentage,
        @Nullable String userUploadsVerifiedInPercentage) {}
