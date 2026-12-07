package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusContainerBuilder {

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

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesReplicationEnabled(final Boolean containerRepositoriesReplicationEnabled) {
        this.containerRepositoriesReplicationEnabled = containerRepositoriesReplicationEnabled;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesCount(final Integer containerRepositoriesCount) {
        this.containerRepositoriesCount = containerRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesChecksumTotalCount(final Integer containerRepositoriesChecksumTotalCount) {
        this.containerRepositoriesChecksumTotalCount = containerRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesChecksummedCount(final Integer containerRepositoriesChecksummedCount) {
        this.containerRepositoriesChecksummedCount = containerRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesChecksumFailedCount(final Integer containerRepositoriesChecksumFailedCount) {
        this.containerRepositoriesChecksumFailedCount = containerRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesSyncedCount(final Integer containerRepositoriesSyncedCount) {
        this.containerRepositoriesSyncedCount = containerRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesFailedCount(final Integer containerRepositoriesFailedCount) {
        this.containerRepositoriesFailedCount = containerRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesRegistryCount(final Integer containerRepositoriesRegistryCount) {
        this.containerRepositoriesRegistryCount = containerRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesVerificationTotalCount(final Integer containerRepositoriesVerificationTotalCount) {
        this.containerRepositoriesVerificationTotalCount = containerRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesVerifiedCount(final Integer containerRepositoriesVerifiedCount) {
        this.containerRepositoriesVerifiedCount = containerRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesVerificationFailedCount(final Integer containerRepositoriesVerificationFailedCount) {
        this.containerRepositoriesVerificationFailedCount = containerRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusContainerBuilder containerRepositoriesOldestUnsyncedTime(final Integer containerRepositoriesOldestUnsyncedTime) {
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
