package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPipelineBuilder {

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

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsCount(final Integer pipelineArtifactsCount) {
        this.pipelineArtifactsCount = pipelineArtifactsCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsChecksumTotalCount(final Integer pipelineArtifactsChecksumTotalCount) {
        this.pipelineArtifactsChecksumTotalCount = pipelineArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsChecksummedCount(final Integer pipelineArtifactsChecksummedCount) {
        this.pipelineArtifactsChecksummedCount = pipelineArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsChecksumFailedCount(final Integer pipelineArtifactsChecksumFailedCount) {
        this.pipelineArtifactsChecksumFailedCount = pipelineArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsSyncedCount(final Integer pipelineArtifactsSyncedCount) {
        this.pipelineArtifactsSyncedCount = pipelineArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsFailedCount(final Integer pipelineArtifactsFailedCount) {
        this.pipelineArtifactsFailedCount = pipelineArtifactsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsRegistryCount(final Integer pipelineArtifactsRegistryCount) {
        this.pipelineArtifactsRegistryCount = pipelineArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsVerificationTotalCount(final Integer pipelineArtifactsVerificationTotalCount) {
        this.pipelineArtifactsVerificationTotalCount = pipelineArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsVerifiedCount(final Integer pipelineArtifactsVerifiedCount) {
        this.pipelineArtifactsVerifiedCount = pipelineArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsVerificationFailedCount(final Integer pipelineArtifactsVerificationFailedCount) {
        this.pipelineArtifactsVerificationFailedCount = pipelineArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPipelineBuilder pipelineArtifactsOldestUnsyncedTime(final Integer pipelineArtifactsOldestUnsyncedTime) {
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
