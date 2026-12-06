package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusUploads(
        @Nullable String uploadsCount,
        @Nullable String uploadsChecksumTotalCount,
        @Nullable String uploadsChecksummedCount,
        @Nullable String uploadsChecksumFailedCount,
        @Nullable String uploadsSyncedCount,
        @Nullable String uploadsFailedCount,
        @Nullable String uploadsRegistryCount,
        @Nullable String uploadsVerificationTotalCount,
        @Nullable String uploadsVerifiedCount,
        @Nullable String uploadsVerificationFailedCount,
        @Nullable String uploadsOldestUnsyncedTime,
        @Nullable String uploadsSyncedInPercentage,
        @Nullable String uploadsVerifiedInPercentage) {}
