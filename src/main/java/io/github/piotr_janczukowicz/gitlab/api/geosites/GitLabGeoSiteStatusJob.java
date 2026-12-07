package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusJob(
        @Nullable Integer jobArtifactsCount,
        @Nullable Integer jobArtifactsChecksumTotalCount,
        @Nullable Integer jobArtifactsChecksummedCount,
        @Nullable Integer jobArtifactsChecksumFailedCount,
        @Nullable Integer jobArtifactsSyncedCount,
        @Nullable Integer jobArtifactsFailedCount,
        @Nullable Integer jobArtifactsRegistryCount,
        @Nullable Integer jobArtifactsVerificationTotalCount,
        @Nullable Integer jobArtifactsVerifiedCount,
        @Nullable Integer jobArtifactsVerificationFailedCount,
        @Nullable Integer jobArtifactsOldestUnsyncedTime,
        @Nullable String jobArtifactsSyncedInPercentage,
        @Nullable String jobArtifactsVerifiedInPercentage) {}
