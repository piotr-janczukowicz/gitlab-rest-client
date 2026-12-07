package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusLfs(
        @Nullable Integer lfsObjectsCount,
        @Nullable Integer lfsObjectsChecksumTotalCount,
        @Nullable Integer lfsObjectsChecksummedCount,
        @Nullable Integer lfsObjectsChecksumFailedCount,
        @Nullable Integer lfsObjectsSyncedCount,
        @Nullable Integer lfsObjectsFailedCount,
        @Nullable Integer lfsObjectsRegistryCount,
        @Nullable Integer lfsObjectsVerificationTotalCount,
        @Nullable Integer lfsObjectsVerifiedCount,
        @Nullable Integer lfsObjectsVerificationFailedCount,
        @Nullable Integer lfsObjectsOldestUnsyncedTime,
        @Nullable String lfsObjectsSyncedInPercentage,
        @Nullable String lfsObjectsVerifiedInPercentage) {}
