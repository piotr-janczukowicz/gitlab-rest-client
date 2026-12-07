package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusSnippet(
        @Nullable Integer snippetRepositoriesCount,
        @Nullable Integer snippetRepositoriesChecksumTotalCount,
        @Nullable Integer snippetRepositoriesChecksummedCount,
        @Nullable Integer snippetRepositoriesChecksumFailedCount,
        @Nullable Integer snippetRepositoriesSyncedCount,
        @Nullable Integer snippetRepositoriesFailedCount,
        @Nullable Integer snippetRepositoriesRegistryCount,
        @Nullable Integer snippetRepositoriesVerificationTotalCount,
        @Nullable Integer snippetRepositoriesVerifiedCount,
        @Nullable Integer snippetRepositoriesVerificationFailedCount,
        @Nullable Integer snippetRepositoriesOldestUnsyncedTime,
        @Nullable String snippetRepositoriesSyncedInPercentage,
        @Nullable String snippetRepositoriesVerifiedInPercentage) {}
