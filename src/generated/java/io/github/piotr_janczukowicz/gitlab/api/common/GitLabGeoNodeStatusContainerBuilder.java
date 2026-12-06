package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusContainerBuilder {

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

    private GitLabGeoNodeStatusContainerBuilder() {}

    public static GitLabGeoNodeStatusContainerBuilder builder() {
        return new GitLabGeoNodeStatusContainerBuilder();
    }

    public static GitLabGeoNodeStatusContainerBuilder builder(final GitLabGeoNodeStatusContainer from) {
        return new GitLabGeoNodeStatusContainerBuilder()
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

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesReplicationEnabled(final String containerRepositoriesReplicationEnabled) {
        this.containerRepositoriesReplicationEnabled = containerRepositoriesReplicationEnabled;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesCount(final String containerRepositoriesCount) {
        this.containerRepositoriesCount = containerRepositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesChecksumTotalCount(final String containerRepositoriesChecksumTotalCount) {
        this.containerRepositoriesChecksumTotalCount = containerRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesChecksummedCount(final String containerRepositoriesChecksummedCount) {
        this.containerRepositoriesChecksummedCount = containerRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesChecksumFailedCount(final String containerRepositoriesChecksumFailedCount) {
        this.containerRepositoriesChecksumFailedCount = containerRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesSyncedCount(final String containerRepositoriesSyncedCount) {
        this.containerRepositoriesSyncedCount = containerRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesFailedCount(final String containerRepositoriesFailedCount) {
        this.containerRepositoriesFailedCount = containerRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesRegistryCount(final String containerRepositoriesRegistryCount) {
        this.containerRepositoriesRegistryCount = containerRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesVerificationTotalCount(final String containerRepositoriesVerificationTotalCount) {
        this.containerRepositoriesVerificationTotalCount = containerRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesVerifiedCount(final String containerRepositoriesVerifiedCount) {
        this.containerRepositoriesVerifiedCount = containerRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesVerificationFailedCount(final String containerRepositoriesVerificationFailedCount) {
        this.containerRepositoriesVerificationFailedCount = containerRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesOldestUnsyncedTime(final String containerRepositoriesOldestUnsyncedTime) {
        this.containerRepositoriesOldestUnsyncedTime = containerRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesSyncedInPercentage(final String containerRepositoriesSyncedInPercentage) {
        this.containerRepositoriesSyncedInPercentage = containerRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesVerifiedInPercentage(final String containerRepositoriesVerifiedInPercentage) {
        this.containerRepositoriesVerifiedInPercentage = containerRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusContainer build() {
        return new GitLabGeoNodeStatusContainer(containerRepositoriesReplicationEnabled, containerRepositoriesCount, containerRepositoriesChecksumTotalCount, containerRepositoriesChecksummedCount, containerRepositoriesChecksumFailedCount, containerRepositoriesSyncedCount, containerRepositoriesFailedCount, containerRepositoriesRegistryCount, containerRepositoriesVerificationTotalCount, containerRepositoriesVerifiedCount, containerRepositoriesVerificationFailedCount, containerRepositoriesOldestUnsyncedTime, containerRepositoriesSyncedInPercentage, containerRepositoriesVerifiedInPercentage);
    }
}
