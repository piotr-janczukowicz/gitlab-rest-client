package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusContainer(
        @Nullable Boolean containerRepositoriesReplicationEnabled,
        @Nullable Integer containerRepositoriesCount,
        @Nullable Integer containerRepositoriesChecksumTotalCount,
        @Nullable Integer containerRepositoriesChecksummedCount,
        @Nullable Integer containerRepositoriesChecksumFailedCount,
        @Nullable Integer containerRepositoriesSyncedCount,
        @Nullable Integer containerRepositoriesFailedCount,
        @Nullable Integer containerRepositoriesRegistryCount,
        @Nullable Integer containerRepositoriesVerificationTotalCount,
        @Nullable Integer containerRepositoriesVerifiedCount,
        @Nullable Integer containerRepositoriesVerificationFailedCount,
        @Nullable Integer containerRepositoriesOldestUnsyncedTime,
        @Nullable String containerRepositoriesSyncedInPercentage,
        @Nullable String containerRepositoriesVerifiedInPercentage) {}
