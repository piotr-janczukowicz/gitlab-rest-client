package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusUser(
        @Nullable Integer userPermissionExportUploadUploadsCount,
        @Nullable Integer userPermissionExportUploadUploadsChecksumTotalCount,
        @Nullable Integer userPermissionExportUploadUploadsChecksummedCount,
        @Nullable Integer userPermissionExportUploadUploadsChecksumFailedCount,
        @Nullable Integer userPermissionExportUploadUploadsSyncedCount,
        @Nullable Integer userPermissionExportUploadUploadsFailedCount,
        @Nullable Integer userPermissionExportUploadUploadsRegistryCount,
        @Nullable Integer userPermissionExportUploadUploadsVerificationTotalCount,
        @Nullable Integer userPermissionExportUploadUploadsVerifiedCount,
        @Nullable Integer userPermissionExportUploadUploadsVerificationFailedCount,
        @Nullable Integer userPermissionExportUploadUploadsOldestUnsyncedTime,
        @Nullable Integer userUploadsCount,
        @Nullable Integer userUploadsChecksumTotalCount,
        @Nullable Integer userUploadsChecksummedCount,
        @Nullable Integer userUploadsChecksumFailedCount,
        @Nullable Integer userUploadsSyncedCount,
        @Nullable Integer userUploadsFailedCount,
        @Nullable Integer userUploadsRegistryCount,
        @Nullable Integer userUploadsVerificationTotalCount,
        @Nullable Integer userUploadsVerifiedCount,
        @Nullable Integer userUploadsVerificationFailedCount,
        @Nullable Integer userUploadsOldestUnsyncedTime,
        @Nullable String userPermissionExportUploadUploadsSyncedInPercentage,
        @Nullable String userPermissionExportUploadUploadsVerifiedInPercentage,
        @Nullable String userUploadsSyncedInPercentage,
        @Nullable String userUploadsVerifiedInPercentage) {}
