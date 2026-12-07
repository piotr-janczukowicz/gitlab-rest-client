package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAppearance(
        @Nullable Integer appearanceUploadsCount,
        @Nullable Integer appearanceUploadsChecksumTotalCount,
        @Nullable Integer appearanceUploadsChecksummedCount,
        @Nullable Integer appearanceUploadsChecksumFailedCount,
        @Nullable Integer appearanceUploadsSyncedCount,
        @Nullable Integer appearanceUploadsFailedCount,
        @Nullable Integer appearanceUploadsRegistryCount,
        @Nullable Integer appearanceUploadsVerificationTotalCount,
        @Nullable Integer appearanceUploadsVerifiedCount,
        @Nullable Integer appearanceUploadsVerificationFailedCount,
        @Nullable Integer appearanceUploadsOldestUnsyncedTime,
        @Nullable String appearanceUploadsSyncedInPercentage,
        @Nullable String appearanceUploadsVerifiedInPercentage) {}
