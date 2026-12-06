package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusAppearance(
        @Nullable String appearanceUploadsCount,
        @Nullable String appearanceUploadsChecksumTotalCount,
        @Nullable String appearanceUploadsChecksummedCount,
        @Nullable String appearanceUploadsChecksumFailedCount,
        @Nullable String appearanceUploadsSyncedCount,
        @Nullable String appearanceUploadsFailedCount,
        @Nullable String appearanceUploadsRegistryCount,
        @Nullable String appearanceUploadsVerificationTotalCount,
        @Nullable String appearanceUploadsVerifiedCount,
        @Nullable String appearanceUploadsVerificationFailedCount,
        @Nullable String appearanceUploadsOldestUnsyncedTime,
        @Nullable String appearanceUploadsSyncedInPercentage,
        @Nullable String appearanceUploadsVerifiedInPercentage) {}
