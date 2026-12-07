package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusBulk(
        @Nullable Integer bulkImportExportUploadUploadsCount,
        @Nullable Integer bulkImportExportUploadUploadsChecksumTotalCount,
        @Nullable Integer bulkImportExportUploadUploadsChecksummedCount,
        @Nullable Integer bulkImportExportUploadUploadsChecksumFailedCount,
        @Nullable Integer bulkImportExportUploadUploadsSyncedCount,
        @Nullable Integer bulkImportExportUploadUploadsFailedCount,
        @Nullable Integer bulkImportExportUploadUploadsRegistryCount,
        @Nullable Integer bulkImportExportUploadUploadsVerificationTotalCount,
        @Nullable Integer bulkImportExportUploadUploadsVerifiedCount,
        @Nullable Integer bulkImportExportUploadUploadsVerificationFailedCount,
        @Nullable Integer bulkImportExportUploadUploadsOldestUnsyncedTime,
        @Nullable String bulkImportExportUploadUploadsSyncedInPercentage,
        @Nullable String bulkImportExportUploadUploadsVerifiedInPercentage) {}
