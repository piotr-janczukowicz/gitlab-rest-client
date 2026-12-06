package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusLfs(
        @Nullable String lfsObjectsCount,
        @Nullable String lfsObjectsChecksumTotalCount,
        @Nullable String lfsObjectsChecksummedCount,
        @Nullable String lfsObjectsChecksumFailedCount,
        @Nullable String lfsObjectsSyncedCount,
        @Nullable String lfsObjectsFailedCount,
        @Nullable String lfsObjectsRegistryCount,
        @Nullable String lfsObjectsVerificationTotalCount,
        @Nullable String lfsObjectsVerifiedCount,
        @Nullable String lfsObjectsVerificationFailedCount,
        @Nullable String lfsObjectsOldestUnsyncedTime,
        @Nullable String lfsObjectsSyncedInPercentage,
        @Nullable String lfsObjectsVerifiedInPercentage) {}
