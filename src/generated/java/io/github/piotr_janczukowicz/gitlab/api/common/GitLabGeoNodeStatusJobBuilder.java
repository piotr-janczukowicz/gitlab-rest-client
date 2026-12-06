package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusJobBuilder {

    private String jobArtifactsCount;
    private String jobArtifactsChecksumTotalCount;
    private String jobArtifactsChecksummedCount;
    private String jobArtifactsChecksumFailedCount;
    private String jobArtifactsSyncedCount;
    private String jobArtifactsFailedCount;
    private String jobArtifactsRegistryCount;
    private String jobArtifactsVerificationTotalCount;
    private String jobArtifactsVerifiedCount;
    private String jobArtifactsVerificationFailedCount;
    private String jobArtifactsOldestUnsyncedTime;
    private String jobArtifactsSyncedInPercentage;
    private String jobArtifactsVerifiedInPercentage;

    private GitLabGeoNodeStatusJobBuilder() {}

    public static GitLabGeoNodeStatusJobBuilder builder() {
        return new GitLabGeoNodeStatusJobBuilder();
    }

    public static GitLabGeoNodeStatusJobBuilder builder(final GitLabGeoNodeStatusJob from) {
        return new GitLabGeoNodeStatusJobBuilder()
                .jobArtifactsCount(from.jobArtifactsCount())
                .jobArtifactsChecksumTotalCount(from.jobArtifactsChecksumTotalCount())
                .jobArtifactsChecksummedCount(from.jobArtifactsChecksummedCount())
                .jobArtifactsChecksumFailedCount(from.jobArtifactsChecksumFailedCount())
                .jobArtifactsSyncedCount(from.jobArtifactsSyncedCount())
                .jobArtifactsFailedCount(from.jobArtifactsFailedCount())
                .jobArtifactsRegistryCount(from.jobArtifactsRegistryCount())
                .jobArtifactsVerificationTotalCount(from.jobArtifactsVerificationTotalCount())
                .jobArtifactsVerifiedCount(from.jobArtifactsVerifiedCount())
                .jobArtifactsVerificationFailedCount(from.jobArtifactsVerificationFailedCount())
                .jobArtifactsOldestUnsyncedTime(from.jobArtifactsOldestUnsyncedTime())
                .jobArtifactsSyncedInPercentage(from.jobArtifactsSyncedInPercentage())
                .jobArtifactsVerifiedInPercentage(from.jobArtifactsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsCount(final String jobArtifactsCount) {
        this.jobArtifactsCount = jobArtifactsCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsChecksumTotalCount(final String jobArtifactsChecksumTotalCount) {
        this.jobArtifactsChecksumTotalCount = jobArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsChecksummedCount(final String jobArtifactsChecksummedCount) {
        this.jobArtifactsChecksummedCount = jobArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsChecksumFailedCount(final String jobArtifactsChecksumFailedCount) {
        this.jobArtifactsChecksumFailedCount = jobArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsSyncedCount(final String jobArtifactsSyncedCount) {
        this.jobArtifactsSyncedCount = jobArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsFailedCount(final String jobArtifactsFailedCount) {
        this.jobArtifactsFailedCount = jobArtifactsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsRegistryCount(final String jobArtifactsRegistryCount) {
        this.jobArtifactsRegistryCount = jobArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsVerificationTotalCount(final String jobArtifactsVerificationTotalCount) {
        this.jobArtifactsVerificationTotalCount = jobArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsVerifiedCount(final String jobArtifactsVerifiedCount) {
        this.jobArtifactsVerifiedCount = jobArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsVerificationFailedCount(final String jobArtifactsVerificationFailedCount) {
        this.jobArtifactsVerificationFailedCount = jobArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsOldestUnsyncedTime(final String jobArtifactsOldestUnsyncedTime) {
        this.jobArtifactsOldestUnsyncedTime = jobArtifactsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsSyncedInPercentage(final String jobArtifactsSyncedInPercentage) {
        this.jobArtifactsSyncedInPercentage = jobArtifactsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusJobBuilder jobArtifactsVerifiedInPercentage(final String jobArtifactsVerifiedInPercentage) {
        this.jobArtifactsVerifiedInPercentage = jobArtifactsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusJob build() {
        return new GitLabGeoNodeStatusJob(jobArtifactsCount, jobArtifactsChecksumTotalCount, jobArtifactsChecksummedCount, jobArtifactsChecksumFailedCount, jobArtifactsSyncedCount, jobArtifactsFailedCount, jobArtifactsRegistryCount, jobArtifactsVerificationTotalCount, jobArtifactsVerifiedCount, jobArtifactsVerificationFailedCount, jobArtifactsOldestUnsyncedTime, jobArtifactsSyncedInPercentage, jobArtifactsVerifiedInPercentage);
    }
}
