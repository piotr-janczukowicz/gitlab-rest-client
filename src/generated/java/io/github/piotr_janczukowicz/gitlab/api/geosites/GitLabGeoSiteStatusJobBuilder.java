package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusJobBuilder {

    private Integer jobArtifactsCount;
    private Integer jobArtifactsChecksumTotalCount;
    private Integer jobArtifactsChecksummedCount;
    private Integer jobArtifactsChecksumFailedCount;
    private Integer jobArtifactsSyncedCount;
    private Integer jobArtifactsFailedCount;
    private Integer jobArtifactsRegistryCount;
    private Integer jobArtifactsVerificationTotalCount;
    private Integer jobArtifactsVerifiedCount;
    private Integer jobArtifactsVerificationFailedCount;
    private Integer jobArtifactsOldestUnsyncedTime;
    private String jobArtifactsSyncedInPercentage;
    private String jobArtifactsVerifiedInPercentage;

    private GitLabGeoSiteStatusJobBuilder() {}

    public static GitLabGeoSiteStatusJobBuilder builder() {
        return new GitLabGeoSiteStatusJobBuilder();
    }

    public static GitLabGeoSiteStatusJobBuilder builder(final GitLabGeoSiteStatusJob from) {
        return new GitLabGeoSiteStatusJobBuilder()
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

    public GitLabGeoSiteStatusJobBuilder jobArtifactsCount(final Integer jobArtifactsCount) {
        this.jobArtifactsCount = jobArtifactsCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsChecksumTotalCount(final Integer jobArtifactsChecksumTotalCount) {
        this.jobArtifactsChecksumTotalCount = jobArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsChecksummedCount(final Integer jobArtifactsChecksummedCount) {
        this.jobArtifactsChecksummedCount = jobArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsChecksumFailedCount(final Integer jobArtifactsChecksumFailedCount) {
        this.jobArtifactsChecksumFailedCount = jobArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsSyncedCount(final Integer jobArtifactsSyncedCount) {
        this.jobArtifactsSyncedCount = jobArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsFailedCount(final Integer jobArtifactsFailedCount) {
        this.jobArtifactsFailedCount = jobArtifactsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsRegistryCount(final Integer jobArtifactsRegistryCount) {
        this.jobArtifactsRegistryCount = jobArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsVerificationTotalCount(final Integer jobArtifactsVerificationTotalCount) {
        this.jobArtifactsVerificationTotalCount = jobArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsVerifiedCount(final Integer jobArtifactsVerifiedCount) {
        this.jobArtifactsVerifiedCount = jobArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsVerificationFailedCount(final Integer jobArtifactsVerificationFailedCount) {
        this.jobArtifactsVerificationFailedCount = jobArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsOldestUnsyncedTime(final Integer jobArtifactsOldestUnsyncedTime) {
        this.jobArtifactsOldestUnsyncedTime = jobArtifactsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsSyncedInPercentage(final String jobArtifactsSyncedInPercentage) {
        this.jobArtifactsSyncedInPercentage = jobArtifactsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusJobBuilder jobArtifactsVerifiedInPercentage(final String jobArtifactsVerifiedInPercentage) {
        this.jobArtifactsVerifiedInPercentage = jobArtifactsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusJob build() {
        return new GitLabGeoSiteStatusJob(jobArtifactsCount, jobArtifactsChecksumTotalCount, jobArtifactsChecksummedCount, jobArtifactsChecksumFailedCount, jobArtifactsSyncedCount, jobArtifactsFailedCount, jobArtifactsRegistryCount, jobArtifactsVerificationTotalCount, jobArtifactsVerifiedCount, jobArtifactsVerificationFailedCount, jobArtifactsOldestUnsyncedTime, jobArtifactsSyncedInPercentage, jobArtifactsVerifiedInPercentage);
    }
}
