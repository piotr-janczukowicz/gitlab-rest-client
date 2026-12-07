package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusLfsBuilder {

    private Integer lfsObjectsCount;
    private Integer lfsObjectsChecksumTotalCount;
    private Integer lfsObjectsChecksummedCount;
    private Integer lfsObjectsChecksumFailedCount;
    private Integer lfsObjectsSyncedCount;
    private Integer lfsObjectsFailedCount;
    private Integer lfsObjectsRegistryCount;
    private Integer lfsObjectsVerificationTotalCount;
    private Integer lfsObjectsVerifiedCount;
    private Integer lfsObjectsVerificationFailedCount;
    private Integer lfsObjectsOldestUnsyncedTime;
    private String lfsObjectsSyncedInPercentage;
    private String lfsObjectsVerifiedInPercentage;

    private GitLabGeoNodeStatusLfsBuilder() {}

    public static GitLabGeoNodeStatusLfsBuilder builder() {
        return new GitLabGeoNodeStatusLfsBuilder();
    }

    public static GitLabGeoNodeStatusLfsBuilder builder(final GitLabGeoNodeStatusLfs from) {
        return new GitLabGeoNodeStatusLfsBuilder()
                .lfsObjectsCount(from.lfsObjectsCount())
                .lfsObjectsChecksumTotalCount(from.lfsObjectsChecksumTotalCount())
                .lfsObjectsChecksummedCount(from.lfsObjectsChecksummedCount())
                .lfsObjectsChecksumFailedCount(from.lfsObjectsChecksumFailedCount())
                .lfsObjectsSyncedCount(from.lfsObjectsSyncedCount())
                .lfsObjectsFailedCount(from.lfsObjectsFailedCount())
                .lfsObjectsRegistryCount(from.lfsObjectsRegistryCount())
                .lfsObjectsVerificationTotalCount(from.lfsObjectsVerificationTotalCount())
                .lfsObjectsVerifiedCount(from.lfsObjectsVerifiedCount())
                .lfsObjectsVerificationFailedCount(from.lfsObjectsVerificationFailedCount())
                .lfsObjectsOldestUnsyncedTime(from.lfsObjectsOldestUnsyncedTime())
                .lfsObjectsSyncedInPercentage(from.lfsObjectsSyncedInPercentage())
                .lfsObjectsVerifiedInPercentage(from.lfsObjectsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsCount(final Integer lfsObjectsCount) {
        this.lfsObjectsCount = lfsObjectsCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsChecksumTotalCount(final Integer lfsObjectsChecksumTotalCount) {
        this.lfsObjectsChecksumTotalCount = lfsObjectsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsChecksummedCount(final Integer lfsObjectsChecksummedCount) {
        this.lfsObjectsChecksummedCount = lfsObjectsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsChecksumFailedCount(final Integer lfsObjectsChecksumFailedCount) {
        this.lfsObjectsChecksumFailedCount = lfsObjectsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsSyncedCount(final Integer lfsObjectsSyncedCount) {
        this.lfsObjectsSyncedCount = lfsObjectsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsFailedCount(final Integer lfsObjectsFailedCount) {
        this.lfsObjectsFailedCount = lfsObjectsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsRegistryCount(final Integer lfsObjectsRegistryCount) {
        this.lfsObjectsRegistryCount = lfsObjectsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsVerificationTotalCount(final Integer lfsObjectsVerificationTotalCount) {
        this.lfsObjectsVerificationTotalCount = lfsObjectsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsVerifiedCount(final Integer lfsObjectsVerifiedCount) {
        this.lfsObjectsVerifiedCount = lfsObjectsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsVerificationFailedCount(final Integer lfsObjectsVerificationFailedCount) {
        this.lfsObjectsVerificationFailedCount = lfsObjectsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsOldestUnsyncedTime(final Integer lfsObjectsOldestUnsyncedTime) {
        this.lfsObjectsOldestUnsyncedTime = lfsObjectsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsSyncedInPercentage(final String lfsObjectsSyncedInPercentage) {
        this.lfsObjectsSyncedInPercentage = lfsObjectsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsVerifiedInPercentage(final String lfsObjectsVerifiedInPercentage) {
        this.lfsObjectsVerifiedInPercentage = lfsObjectsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusLfs build() {
        return new GitLabGeoNodeStatusLfs(lfsObjectsCount, lfsObjectsChecksumTotalCount, lfsObjectsChecksummedCount, lfsObjectsChecksumFailedCount, lfsObjectsSyncedCount, lfsObjectsFailedCount, lfsObjectsRegistryCount, lfsObjectsVerificationTotalCount, lfsObjectsVerifiedCount, lfsObjectsVerificationFailedCount, lfsObjectsOldestUnsyncedTime, lfsObjectsSyncedInPercentage, lfsObjectsVerifiedInPercentage);
    }
}
