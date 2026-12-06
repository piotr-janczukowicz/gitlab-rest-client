package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusContainer(
        @Nullable String containerRepositoriesReplicationEnabled,
        @Nullable String containerRepositoriesCount,
        @Nullable String containerRepositoriesChecksumTotalCount,
        @Nullable String containerRepositoriesChecksummedCount,
        @Nullable String containerRepositoriesChecksumFailedCount,
        @Nullable String containerRepositoriesSyncedCount,
        @Nullable String containerRepositoriesFailedCount,
        @Nullable String containerRepositoriesRegistryCount,
        @Nullable String containerRepositoriesVerificationTotalCount,
        @Nullable String containerRepositoriesVerifiedCount,
        @Nullable String containerRepositoriesVerificationFailedCount,
        @Nullable String containerRepositoriesOldestUnsyncedTime,
        @Nullable String containerRepositoriesSyncedInPercentage,
        @Nullable String containerRepositoriesVerifiedInPercentage) {}
