package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusPipeline(
        @Nullable Integer pipelineArtifactsCount,
        @Nullable Integer pipelineArtifactsChecksumTotalCount,
        @Nullable Integer pipelineArtifactsChecksummedCount,
        @Nullable Integer pipelineArtifactsChecksumFailedCount,
        @Nullable Integer pipelineArtifactsSyncedCount,
        @Nullable Integer pipelineArtifactsFailedCount,
        @Nullable Integer pipelineArtifactsRegistryCount,
        @Nullable Integer pipelineArtifactsVerificationTotalCount,
        @Nullable Integer pipelineArtifactsVerifiedCount,
        @Nullable Integer pipelineArtifactsVerificationFailedCount,
        @Nullable Integer pipelineArtifactsOldestUnsyncedTime,
        @Nullable String pipelineArtifactsSyncedInPercentage,
        @Nullable String pipelineArtifactsVerifiedInPercentage) {}
