package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusSnippet(
        @Nullable String snippetRepositoriesCount,
        @Nullable String snippetRepositoriesChecksumTotalCount,
        @Nullable String snippetRepositoriesChecksummedCount,
        @Nullable String snippetRepositoriesChecksumFailedCount,
        @Nullable String snippetRepositoriesSyncedCount,
        @Nullable String snippetRepositoriesFailedCount,
        @Nullable String snippetRepositoriesRegistryCount,
        @Nullable String snippetRepositoriesVerificationTotalCount,
        @Nullable String snippetRepositoriesVerifiedCount,
        @Nullable String snippetRepositoriesVerificationFailedCount,
        @Nullable String snippetRepositoriesOldestUnsyncedTime,
        @Nullable String snippetRepositoriesSyncedInPercentage,
        @Nullable String snippetRepositoriesVerifiedInPercentage) {}
