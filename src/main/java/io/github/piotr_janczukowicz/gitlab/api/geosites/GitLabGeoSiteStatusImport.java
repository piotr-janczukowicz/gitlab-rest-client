package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusImport(
        @Nullable Integer importExportUploadUploadsCount,
        @Nullable Integer importExportUploadUploadsChecksumTotalCount,
        @Nullable Integer importExportUploadUploadsChecksummedCount,
        @Nullable Integer importExportUploadUploadsChecksumFailedCount,
        @Nullable Integer importExportUploadUploadsSyncedCount,
        @Nullable Integer importExportUploadUploadsFailedCount,
        @Nullable Integer importExportUploadUploadsRegistryCount,
        @Nullable Integer importExportUploadUploadsVerificationTotalCount,
        @Nullable Integer importExportUploadUploadsVerifiedCount,
        @Nullable Integer importExportUploadUploadsVerificationFailedCount,
        @Nullable Integer importExportUploadUploadsOldestUnsyncedTime,
        @Nullable String importExportUploadUploadsSyncedInPercentage,
        @Nullable String importExportUploadUploadsVerifiedInPercentage) {}
