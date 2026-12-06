package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAi(
        @Nullable Integer aiVectorizableFileUploadsCount,
        @Nullable Integer aiVectorizableFileUploadsChecksumTotalCount,
        @Nullable Integer aiVectorizableFileUploadsChecksummedCount,
        @Nullable Integer aiVectorizableFileUploadsChecksumFailedCount,
        @Nullable Integer aiVectorizableFileUploadsSyncedCount,
        @Nullable Integer aiVectorizableFileUploadsFailedCount,
        @Nullable Integer aiVectorizableFileUploadsRegistryCount,
        @Nullable Integer aiVectorizableFileUploadsVerificationTotalCount,
        @Nullable Integer aiVectorizableFileUploadsVerifiedCount,
        @Nullable Integer aiVectorizableFileUploadsVerificationFailedCount,
        @Nullable Integer aiVectorizableFileUploadsOldestUnsyncedTime,
        @Nullable String aiVectorizableFileUploadsSyncedInPercentage,
        @Nullable String aiVectorizableFileUploadsVerifiedInPercentage) {}
