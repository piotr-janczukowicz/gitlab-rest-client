package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusContainerBuilder {

    private String containerRepositoriesReplicationEnabled;
    private String containerRepositoriesCount;
    private String containerRepositoriesChecksumTotalCount;
    private String containerRepositoriesChecksummedCount;
    private String containerRepositoriesChecksumFailedCount;
    private String containerRepositoriesSyncedCount;
    private String containerRepositoriesFailedCount;
    private String containerRepositoriesRegistryCount;
    private String containerRepositoriesVerificationTotalCount;
    private String containerRepositoriesVerifiedCount;
    private String containerRepositoriesVerificationFailedCount;
    private String containerRepositoriesOldestUnsyncedTime;
    private String containerRepositoriesSyncedInPercentage;
    private String containerRepositoriesVerifiedInPercentage;

    private GitLabGeoSiteStatusContainerBuilder() {}

    public static GitLabGeoSiteStatusContainerBuilder builder() {
        return new GitLabGeoSiteStatusContainerBuilder();
    }

    public static GitLabGeoSiteStatusContainerBuilder builder(final GitLabGeoSiteStatusContainer from) {
        return new GitLabGeoSiteStatusContainerBuilder()
                .containerRepositoriesReplicationEnabled(from.containerRepositoriesReplicationEnabled())
                .containerRepositoriesCount(from.containerRepositoriesCount())
                .containerRepositoriesChecksumTotalCount(from.containerRepositoriesChecksumTotalCount())
                .containerRepositoriesChecksummedCount(from.containerRepositoriesChecksummedCount())
                .containerRepositoriesChecksumFailedCount(from.containerRepositoriesChecksumFailedCount())
                .containerRepositoriesSyncedCount(from.containerRepositoriesSyncedCount())
                .containerRepositoriesFailedCount(from.containerRepositoriesFailedCount())
                .containerRepositoriesRegistryCount(from.containerRepositoriesRegistryCount())
                .containerRepositoriesVerificationTotalCount(from.containerRepositoriesVerificationTotalCount())
                .containerRepositoriesVerifiedCount(from.containerRepositoriesVerifiedCount())
                .containerRepositoriesVerificationFailedCount(from.containerRepositoriesVerificationFailedCount())
                .containerRepositoriesOldestUnsyncedTime(from.containerRepositoriesOldestUnsyncedTime())
                .containerRepositoriesSyncedInPercentage(from.containerRepositoriesSyncedInPercentage())
                .containerRepositoriesVerifiedInPercentage(from.containerRepositoriesVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesReplicationEnabled(final String containerRepositoriesReplicationEnabled) {
        this.containerRepositoriesReplicationEnabled = containerRepositoriesReplicationEnabled;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesCount(final String containerRepositoriesCount) {
        this.containerRepositoriesCount = containerRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesChecksumTotalCount(final String containerRepositoriesChecksumTotalCount) {
        this.containerRepositoriesChecksumTotalCount = containerRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesChecksummedCount(final String containerRepositoriesChecksummedCount) {
        this.containerRepositoriesChecksummedCount = containerRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesChecksumFailedCount(final String containerRepositoriesChecksumFailedCount) {
        this.containerRepositoriesChecksumFailedCount = containerRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesSyncedCount(final String containerRepositoriesSyncedCount) {
        this.containerRepositoriesSyncedCount = containerRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesFailedCount(final String containerRepositoriesFailedCount) {
        this.containerRepositoriesFailedCount = containerRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesRegistryCount(final String containerRepositoriesRegistryCount) {
        this.containerRepositoriesRegistryCount = containerRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesVerificationTotalCount(final String containerRepositoriesVerificationTotalCount) {
        this.containerRepositoriesVerificationTotalCount = containerRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesVerifiedCount(final String containerRepositoriesVerifiedCount) {
        this.containerRepositoriesVerifiedCount = containerRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesVerificationFailedCount(final String containerRepositoriesVerificationFailedCount) {
        this.containerRepositoriesVerificationFailedCount = containerRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesOldestUnsyncedTime(final String containerRepositoriesOldestUnsyncedTime) {
        this.containerRepositoriesOldestUnsyncedTime = containerRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesSyncedInPercentage(final String containerRepositoriesSyncedInPercentage) {
        this.containerRepositoriesSyncedInPercentage = containerRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesVerifiedInPercentage(final String containerRepositoriesVerifiedInPercentage) {
        this.containerRepositoriesVerifiedInPercentage = containerRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusContainer build() {
        return new GitLabGeoSiteStatusContainer(containerRepositoriesReplicationEnabled, containerRepositoriesCount, containerRepositoriesChecksumTotalCount, containerRepositoriesChecksummedCount, containerRepositoriesChecksumFailedCount, containerRepositoriesSyncedCount, containerRepositoriesFailedCount, containerRepositoriesRegistryCount, containerRepositoriesVerificationTotalCount, containerRepositoriesVerifiedCount, containerRepositoriesVerificationFailedCount, containerRepositoriesOldestUnsyncedTime, containerRepositoriesSyncedInPercentage, containerRepositoriesVerifiedInPercentage);
    }
}
