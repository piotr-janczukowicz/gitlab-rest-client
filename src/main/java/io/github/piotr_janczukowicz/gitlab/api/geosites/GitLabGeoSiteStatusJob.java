package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusJob(
        @Nullable String jobArtifactsCount,
        @Nullable String jobArtifactsChecksumTotalCount,
        @Nullable String jobArtifactsChecksummedCount,
        @Nullable String jobArtifactsChecksumFailedCount,
        @Nullable String jobArtifactsSyncedCount,
        @Nullable String jobArtifactsFailedCount,
        @Nullable String jobArtifactsRegistryCount,
        @Nullable String jobArtifactsVerificationTotalCount,
        @Nullable String jobArtifactsVerifiedCount,
        @Nullable String jobArtifactsVerificationFailedCount,
        @Nullable String jobArtifactsOldestUnsyncedTime,
        @Nullable String jobArtifactsSyncedInPercentage,
        @Nullable String jobArtifactsVerifiedInPercentage) {}
