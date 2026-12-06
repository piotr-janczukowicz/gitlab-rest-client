package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPipelineBuilder {

    private String pipelineArtifactsCount;
    private String pipelineArtifactsChecksumTotalCount;
    private String pipelineArtifactsChecksummedCount;
    private String pipelineArtifactsChecksumFailedCount;
    private String pipelineArtifactsSyncedCount;
    private String pipelineArtifactsFailedCount;
    private String pipelineArtifactsRegistryCount;
    private String pipelineArtifactsVerificationTotalCount;
    private String pipelineArtifactsVerifiedCount;
    private String pipelineArtifactsVerificationFailedCount;
    private String pipelineArtifactsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsCount(final String pipelineArtifactsCount) {
        this.pipelineArtifactsCount = pipelineArtifactsCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsChecksumTotalCount(final String pipelineArtifactsChecksumTotalCount) {
        this.pipelineArtifactsChecksumTotalCount = pipelineArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsChecksummedCount(final String pipelineArtifactsChecksummedCount) {
        this.pipelineArtifactsChecksummedCount = pipelineArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsChecksumFailedCount(final String pipelineArtifactsChecksumFailedCount) {
        this.pipelineArtifactsChecksumFailedCount = pipelineArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsSyncedCount(final String pipelineArtifactsSyncedCount) {
        this.pipelineArtifactsSyncedCount = pipelineArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsFailedCount(final String pipelineArtifactsFailedCount) {
        this.pipelineArtifactsFailedCount = pipelineArtifactsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsRegistryCount(final String pipelineArtifactsRegistryCount) {
        this.pipelineArtifactsRegistryCount = pipelineArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsVerificationTotalCount(final String pipelineArtifactsVerificationTotalCount) {
        this.pipelineArtifactsVerificationTotalCount = pipelineArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsVerifiedCount(final String pipelineArtifactsVerifiedCount) {
        this.pipelineArtifactsVerifiedCount = pipelineArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsVerificationFailedCount(final String pipelineArtifactsVerificationFailedCount) {
        this.pipelineArtifactsVerificationFailedCount = pipelineArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPipelineBuilder pipelineArtifactsOldestUnsyncedTime(final String pipelineArtifactsOldestUnsyncedTime) {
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
