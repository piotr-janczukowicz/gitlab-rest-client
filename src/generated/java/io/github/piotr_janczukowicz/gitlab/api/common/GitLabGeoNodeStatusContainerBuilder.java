package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusContainerBuilder {

    private Boolean containerRepositoriesReplicationEnabled;
    private Integer containerRepositoriesCount;
    private Integer containerRepositoriesChecksumTotalCount;
    private Integer containerRepositoriesChecksummedCount;
    private Integer containerRepositoriesChecksumFailedCount;
    private Integer containerRepositoriesSyncedCount;
    private Integer containerRepositoriesFailedCount;
    private Integer containerRepositoriesRegistryCount;
    private Integer containerRepositoriesVerificationTotalCount;
    private Integer containerRepositoriesVerifiedCount;
    private Integer containerRepositoriesVerificationFailedCount;
    private Integer containerRepositoriesOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesReplicationEnabled(final Boolean containerRepositoriesReplicationEnabled) {
        this.containerRepositoriesReplicationEnabled = containerRepositoriesReplicationEnabled;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesCount(final Integer containerRepositoriesCount) {
        this.containerRepositoriesCount = containerRepositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesChecksumTotalCount(final Integer containerRepositoriesChecksumTotalCount) {
        this.containerRepositoriesChecksumTotalCount = containerRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesChecksummedCount(final Integer containerRepositoriesChecksummedCount) {
        this.containerRepositoriesChecksummedCount = containerRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesChecksumFailedCount(final Integer containerRepositoriesChecksumFailedCount) {
        this.containerRepositoriesChecksumFailedCount = containerRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesSyncedCount(final Integer containerRepositoriesSyncedCount) {
        this.containerRepositoriesSyncedCount = containerRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesFailedCount(final Integer containerRepositoriesFailedCount) {
        this.containerRepositoriesFailedCount = containerRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesRegistryCount(final Integer containerRepositoriesRegistryCount) {
        this.containerRepositoriesRegistryCount = containerRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesVerificationTotalCount(final Integer containerRepositoriesVerificationTotalCount) {
        this.containerRepositoriesVerificationTotalCount = containerRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesVerifiedCount(final Integer containerRepositoriesVerifiedCount) {
        this.containerRepositoriesVerifiedCount = containerRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesVerificationFailedCount(final Integer containerRepositoriesVerificationFailedCount) {
        this.containerRepositoriesVerificationFailedCount = containerRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusContainerBuilder containerRepositoriesOldestUnsyncedTime(final Integer containerRepositoriesOldestUnsyncedTime) {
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
