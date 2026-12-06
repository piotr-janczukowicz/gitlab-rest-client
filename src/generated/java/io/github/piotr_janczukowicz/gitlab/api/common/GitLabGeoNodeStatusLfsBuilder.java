package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusLfsBuilder {

    private String lfsObjectsCount;
    private String lfsObjectsChecksumTotalCount;
    private String lfsObjectsChecksummedCount;
    private String lfsObjectsChecksumFailedCount;
    private String lfsObjectsSyncedCount;
    private String lfsObjectsFailedCount;
    private String lfsObjectsRegistryCount;
    private String lfsObjectsVerificationTotalCount;
    private String lfsObjectsVerifiedCount;
    private String lfsObjectsVerificationFailedCount;
    private String lfsObjectsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsCount(final String lfsObjectsCount) {
        this.lfsObjectsCount = lfsObjectsCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsChecksumTotalCount(final String lfsObjectsChecksumTotalCount) {
        this.lfsObjectsChecksumTotalCount = lfsObjectsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsChecksummedCount(final String lfsObjectsChecksummedCount) {
        this.lfsObjectsChecksummedCount = lfsObjectsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsChecksumFailedCount(final String lfsObjectsChecksumFailedCount) {
        this.lfsObjectsChecksumFailedCount = lfsObjectsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsSyncedCount(final String lfsObjectsSyncedCount) {
        this.lfsObjectsSyncedCount = lfsObjectsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsFailedCount(final String lfsObjectsFailedCount) {
        this.lfsObjectsFailedCount = lfsObjectsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsRegistryCount(final String lfsObjectsRegistryCount) {
        this.lfsObjectsRegistryCount = lfsObjectsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsVerificationTotalCount(final String lfsObjectsVerificationTotalCount) {
        this.lfsObjectsVerificationTotalCount = lfsObjectsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsVerifiedCount(final String lfsObjectsVerifiedCount) {
        this.lfsObjectsVerifiedCount = lfsObjectsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsVerificationFailedCount(final String lfsObjectsVerificationFailedCount) {
        this.lfsObjectsVerificationFailedCount = lfsObjectsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusLfsBuilder lfsObjectsOldestUnsyncedTime(final String lfsObjectsOldestUnsyncedTime) {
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
