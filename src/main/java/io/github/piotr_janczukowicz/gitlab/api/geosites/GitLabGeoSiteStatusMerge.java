package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusMerge(
        @Nullable Integer mergeRequestDiffsCount,
        @Nullable Integer mergeRequestDiffsChecksumTotalCount,
        @Nullable Integer mergeRequestDiffsChecksummedCount,
        @Nullable Integer mergeRequestDiffsChecksumFailedCount,
        @Nullable Integer mergeRequestDiffsSyncedCount,
        @Nullable Integer mergeRequestDiffsFailedCount,
        @Nullable Integer mergeRequestDiffsRegistryCount,
        @Nullable Integer mergeRequestDiffsVerificationTotalCount,
        @Nullable Integer mergeRequestDiffsVerifiedCount,
        @Nullable Integer mergeRequestDiffsVerificationFailedCount,
        @Nullable Integer mergeRequestDiffsOldestUnsyncedTime,
        @Nullable String mergeRequestDiffsSyncedInPercentage,
        @Nullable String mergeRequestDiffsVerifiedInPercentage) {}
