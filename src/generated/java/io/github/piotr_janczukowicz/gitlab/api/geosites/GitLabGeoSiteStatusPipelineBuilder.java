package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPipelineBuilder {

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

    private GitLabGeoSiteStatusPipelineBuilder() {}

    public static GitLabGeoSiteStatusPipelineBuilder builder() {
        return new GitLabGeoSiteStatusPipelineBuilder();
    }

    public static GitLabGeoSiteStatusPipelineBuilder builder(final GitLabGeoSiteStatusPipeline from) {
        return new GitLabGeoSiteStatusPipelineBuilder()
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

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsCount(final String pipelineArtifactsCount) {
        this.pipelineArtifactsCount = pipelineArtifactsCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsChecksumTotalCount(final String pipelineArtifactsChecksumTotalCount) {
        this.pipelineArtifactsChecksumTotalCount = pipelineArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsChecksummedCount(final String pipelineArtifactsChecksummedCount) {
        this.pipelineArtifactsChecksummedCount = pipelineArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsChecksumFailedCount(final String pipelineArtifactsChecksumFailedCount) {
        this.pipelineArtifactsChecksumFailedCount = pipelineArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsSyncedCount(final String pipelineArtifactsSyncedCount) {
        this.pipelineArtifactsSyncedCount = pipelineArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsFailedCount(final String pipelineArtifactsFailedCount) {
        this.pipelineArtifactsFailedCount = pipelineArtifactsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsRegistryCount(final String pipelineArtifactsRegistryCount) {
        this.pipelineArtifactsRegistryCount = pipelineArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsVerificationTotalCount(final String pipelineArtifactsVerificationTotalCount) {
        this.pipelineArtifactsVerificationTotalCount = pipelineArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsVerifiedCount(final String pipelineArtifactsVerifiedCount) {
        this.pipelineArtifactsVerifiedCount = pipelineArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsVerificationFailedCount(final String pipelineArtifactsVerificationFailedCount) {
        this.pipelineArtifactsVerificationFailedCount = pipelineArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsOldestUnsyncedTime(final String pipelineArtifactsOldestUnsyncedTime) {
        this.pipelineArtifactsOldestUnsyncedTime = pipelineArtifactsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsSyncedInPercentage(final String pipelineArtifactsSyncedInPercentage) {
        this.pipelineArtifactsSyncedInPercentage = pipelineArtifactsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsVerifiedInPercentage(final String pipelineArtifactsVerifiedInPercentage) {
        this.pipelineArtifactsVerifiedInPercentage = pipelineArtifactsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPipeline build() {
        return new GitLabGeoSiteStatusPipeline(pipelineArtifactsCount, pipelineArtifactsChecksumTotalCount, pipelineArtifactsChecksummedCount, pipelineArtifactsChecksumFailedCount, pipelineArtifactsSyncedCount, pipelineArtifactsFailedCount, pipelineArtifactsRegistryCount, pipelineArtifactsVerificationTotalCount, pipelineArtifactsVerifiedCount, pipelineArtifactsVerificationFailedCount, pipelineArtifactsOldestUnsyncedTime, pipelineArtifactsSyncedInPercentage, pipelineArtifactsVerifiedInPercentage);
    }
}
