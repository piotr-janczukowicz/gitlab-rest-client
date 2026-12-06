package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoNodeStatusImport(
        @Nullable String importExportUploadUploadsCount,
        @Nullable String importExportUploadUploadsChecksumTotalCount,
        @Nullable String importExportUploadUploadsChecksummedCount,
        @Nullable String importExportUploadUploadsChecksumFailedCount,
        @Nullable String importExportUploadUploadsSyncedCount,
        @Nullable String importExportUploadUploadsFailedCount,
        @Nullable String importExportUploadUploadsRegistryCount,
        @Nullable String importExportUploadUploadsVerificationTotalCount,
        @Nullable String importExportUploadUploadsVerifiedCount,
        @Nullable String importExportUploadUploadsVerificationFailedCount,
        @Nullable String importExportUploadUploadsOldestUnsyncedTime,
        @Nullable String importExportUploadUploadsSyncedInPercentage,
        @Nullable String importExportUploadUploadsVerifiedInPercentage) {}
