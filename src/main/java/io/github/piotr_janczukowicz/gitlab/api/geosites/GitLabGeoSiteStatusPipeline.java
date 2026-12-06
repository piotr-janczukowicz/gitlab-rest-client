package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusPipeline(
        @Nullable String pipelineArtifactsCount,
        @Nullable String pipelineArtifactsChecksumTotalCount,
        @Nullable String pipelineArtifactsChecksummedCount,
        @Nullable String pipelineArtifactsChecksumFailedCount,
        @Nullable String pipelineArtifactsSyncedCount,
        @Nullable String pipelineArtifactsFailedCount,
        @Nullable String pipelineArtifactsRegistryCount,
        @Nullable String pipelineArtifactsVerificationTotalCount,
        @Nullable String pipelineArtifactsVerifiedCount,
        @Nullable String pipelineArtifactsVerificationFailedCount,
        @Nullable String pipelineArtifactsOldestUnsyncedTime,
        @Nullable String pipelineArtifactsSyncedInPercentage,
        @Nullable String pipelineArtifactsVerifiedInPercentage) {}
