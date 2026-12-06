package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusMerge(
        @Nullable String mergeRequestDiffsCount,
        @Nullable String mergeRequestDiffsChecksumTotalCount,
        @Nullable String mergeRequestDiffsChecksummedCount,
        @Nullable String mergeRequestDiffsChecksumFailedCount,
        @Nullable String mergeRequestDiffsSyncedCount,
        @Nullable String mergeRequestDiffsFailedCount,
        @Nullable String mergeRequestDiffsRegistryCount,
        @Nullable String mergeRequestDiffsVerificationTotalCount,
        @Nullable String mergeRequestDiffsVerifiedCount,
        @Nullable String mergeRequestDiffsVerificationFailedCount,
        @Nullable String mergeRequestDiffsOldestUnsyncedTime,
        @Nullable String mergeRequestDiffsSyncedInPercentage,
        @Nullable String mergeRequestDiffsVerifiedInPercentage) {}
