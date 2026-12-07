package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusUploads(
        @Nullable Integer uploadsCount,
        @Nullable Integer uploadsChecksumTotalCount,
        @Nullable Integer uploadsChecksummedCount,
        @Nullable Integer uploadsChecksumFailedCount,
        @Nullable Integer uploadsSyncedCount,
        @Nullable Integer uploadsFailedCount,
        @Nullable Integer uploadsRegistryCount,
        @Nullable Integer uploadsVerificationTotalCount,
        @Nullable Integer uploadsVerifiedCount,
        @Nullable Integer uploadsVerificationFailedCount,
        @Nullable Integer uploadsOldestUnsyncedTime,
        @Nullable String uploadsSyncedInPercentage,
        @Nullable String uploadsVerifiedInPercentage) {}
