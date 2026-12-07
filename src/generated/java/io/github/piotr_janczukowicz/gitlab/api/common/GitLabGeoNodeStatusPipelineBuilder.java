package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPipelineBuilder {

    private Integer pipelineArtifactsCount;
    private Integer pipelineArtifactsChecksumTotalCount;
    private Integer pipelineArtifactsChecksummedCount;
    private Integer pipelineArtifactsChecksumFailedCount;
    private Integer pipelineArtifactsSyncedCount;
    private Integer pipelineArtifactsFailedCount;
    private Integer pipelineArtifactsRegistryCount;
    private Integer pipelineArtifactsVerificationTotalCount;
    private Integer pipelineArtifactsVerifiedCount;
    private Integer pipelineArtifactsVerificationFailedCount;
    private Integer pipelineArtifactsOldestUnsyncedTime;
    private String pipelineArtifactsSyncedInPercentage;
    private String pipelineArtifactsVerifiedInPercentage;

    private GitLabGeoNodeStatusPipelineBuilder() {}

    public static GitLabGeoNodeStatusPipelineBuilder builder() {
        return new GitLabGeoNodeStatusPipelineBuilder();
    }

    public static GitLabGeoNodeStatusPipelineBuilder builder(final GitLabGeoNodeStatusPipeline from) {
        return new GitLabGeoNodeStatusPipelineBuilder()
                .pipelineArtifactsCount(from.pipelineArtifactsCount())
                .pipelineArtifactsChecksumTotalCount(from.pipelineArtifactsChecksumTotalCount())
                .pipelineArtifactsChecksummedCount(from.pipelineArtifactsChecksummedCount())
                .pipelineArtifactsChecksumFailedCount(from.pipelineArtifactsChecksumFailedCount())
                .pipelineArtifactsSyncedCount(from.pipelineArtifactsSyncedCount())
                .pipelineArtifactsFailedCount(from.pipelineArtifactsFailedCount())
                .pipelineArtifactsRegistryCount(from.pipelineArtifactsRegistryCount())
                .pipelineArtifactsVerificationTotalCount(from.pipelineArtifactsVerificationTotalCount())
                .pipelineArtifactsVerifiedCount(from.pipelineArtifactsVerifiedCount())
                .pipelineArtifactsVerificationFailedCount(from.pipelineArtifactsVerificationFailedCount())
                .pipelineArtifactsOldestUnsyncedTime(from.pipelineArtifactsOldestUnsyncedTime())
                .pipelineArtifactsSyncedInPercentage(from.pipelineArtifactsSyncedInPercentage())
                .pipelineArtifactsVerifiedInPercentage(from.pipelineArtifactsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsCount(final Integer pipelineArtifactsCount) {
        this.pipelineArtifactsCount = pipelineArtifactsCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsChecksumTotalCount(final Integer pipelineArtifactsChecksumTotalCount) {
        this.pipelineArtifactsChecksumTotalCount = pipelineArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsChecksummedCount(final Integer pipelineArtifactsChecksummedCount) {
        this.pipelineArtifactsChecksummedCount = pipelineArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsChecksumFailedCount(final Integer pipelineArtifactsChecksumFailedCount) {
        this.pipelineArtifactsChecksumFailedCount = pipelineArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsSyncedCount(final Integer pipelineArtifactsSyncedCount) {
        this.pipelineArtifactsSyncedCount = pipelineArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsFailedCount(final Integer pipelineArtifactsFailedCount) {
        this.pipelineArtifactsFailedCount = pipelineArtifactsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsRegistryCount(final Integer pipelineArtifactsRegistryCount) {
        this.pipelineArtifactsRegistryCount = pipelineArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsVerificationTotalCount(final Integer pipelineArtifactsVerificationTotalCount) {
        this.pipelineArtifactsVerificationTotalCount = pipelineArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsVerifiedCount(final Integer pipelineArtifactsVerifiedCount) {
        this.pipelineArtifactsVerifiedCount = pipelineArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsVerificationFailedCount(final Integer pipelineArtifactsVerificationFailedCount) {
        this.pipelineArtifactsVerificationFailedCount = pipelineArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsOldestUnsyncedTime(final Integer pipelineArtifactsOldestUnsyncedTime) {
        this.pipelineArtifactsOldestUnsyncedTime = pipelineArtifactsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsSyncedInPercentage(final String pipelineArtifactsSyncedInPercentage) {
        this.pipelineArtifactsSyncedInPercentage = pipelineArtifactsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsVerifiedInPercentage(final String pipelineArtifactsVerifiedInPercentage) {
        this.pipelineArtifactsVerifiedInPercentage = pipelineArtifactsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPipeline build() {
        return new GitLabGeoNodeStatusPipeline(pipelineArtifactsCount, pipelineArtifactsChecksumTotalCount, pipelineArtifactsChecksummedCount, pipelineArtifactsChecksumFailedCount, pipelineArtifactsSyncedCount, pipelineArtifactsFailedCount, pipelineArtifactsRegistryCount, pipelineArtifactsVerificationTotalCount, pipelineArtifactsVerifiedCount, pipelineArtifactsVerificationFailedCount, pipelineArtifactsOldestUnsyncedTime, pipelineArtifactsSyncedInPercentage, pipelineArtifactsVerifiedInPercentage);
    }
}
