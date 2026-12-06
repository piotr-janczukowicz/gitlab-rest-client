package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusBulk(
        @Nullable String bulkImportExportUploadUploadsCount,
        @Nullable String bulkImportExportUploadUploadsChecksumTotalCount,
        @Nullable String bulkImportExportUploadUploadsChecksummedCount,
        @Nullable String bulkImportExportUploadUploadsChecksumFailedCount,
        @Nullable String bulkImportExportUploadUploadsSyncedCount,
        @Nullable String bulkImportExportUploadUploadsFailedCount,
        @Nullable String bulkImportExportUploadUploadsRegistryCount,
        @Nullable String bulkImportExportUploadUploadsVerificationTotalCount,
        @Nullable String bulkImportExportUploadUploadsVerifiedCount,
        @Nullable String bulkImportExportUploadUploadsVerificationFailedCount,
        @Nullable String bulkImportExportUploadUploadsOldestUnsyncedTime,
        @Nullable String bulkImportExportUploadUploadsSyncedInPercentage,
        @Nullable String bulkImportExportUploadUploadsVerifiedInPercentage) {}
