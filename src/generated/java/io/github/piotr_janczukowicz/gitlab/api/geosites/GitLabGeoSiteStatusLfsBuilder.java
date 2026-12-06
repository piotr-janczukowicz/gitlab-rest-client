package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusLfsBuilder {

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

    private GitLabGeoSiteStatusLfsBuilder() {}

    public static GitLabGeoSiteStatusLfsBuilder builder() {
        return new GitLabGeoSiteStatusLfsBuilder();
    }

    public static GitLabGeoSiteStatusLfsBuilder builder(final GitLabGeoSiteStatusLfs from) {
        return new GitLabGeoSiteStatusLfsBuilder()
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

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsCount(final String lfsObjectsCount) {
        this.lfsObjectsCount = lfsObjectsCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsChecksumTotalCount(final String lfsObjectsChecksumTotalCount) {
        this.lfsObjectsChecksumTotalCount = lfsObjectsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsChecksummedCount(final String lfsObjectsChecksummedCount) {
        this.lfsObjectsChecksummedCount = lfsObjectsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsChecksumFailedCount(final String lfsObjectsChecksumFailedCount) {
        this.lfsObjectsChecksumFailedCount = lfsObjectsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsSyncedCount(final String lfsObjectsSyncedCount) {
        this.lfsObjectsSyncedCount = lfsObjectsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsFailedCount(final String lfsObjectsFailedCount) {
        this.lfsObjectsFailedCount = lfsObjectsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsRegistryCount(final String lfsObjectsRegistryCount) {
        this.lfsObjectsRegistryCount = lfsObjectsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsVerificationTotalCount(final String lfsObjectsVerificationTotalCount) {
        this.lfsObjectsVerificationTotalCount = lfsObjectsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsVerifiedCount(final String lfsObjectsVerifiedCount) {
        this.lfsObjectsVerifiedCount = lfsObjectsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsVerificationFailedCount(final String lfsObjectsVerificationFailedCount) {
        this.lfsObjectsVerificationFailedCount = lfsObjectsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsOldestUnsyncedTime(final String lfsObjectsOldestUnsyncedTime) {
        this.lfsObjectsOldestUnsyncedTime = lfsObjectsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsSyncedInPercentage(final String lfsObjectsSyncedInPercentage) {
        this.lfsObjectsSyncedInPercentage = lfsObjectsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsVerifiedInPercentage(final String lfsObjectsVerifiedInPercentage) {
        this.lfsObjectsVerifiedInPercentage = lfsObjectsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusLfs build() {
        return new GitLabGeoSiteStatusLfs(lfsObjectsCount, lfsObjectsChecksumTotalCount, lfsObjectsChecksummedCount, lfsObjectsChecksumFailedCount, lfsObjectsSyncedCount, lfsObjectsFailedCount, lfsObjectsRegistryCount, lfsObjectsVerificationTotalCount, lfsObjectsVerifiedCount, lfsObjectsVerificationFailedCount, lfsObjectsOldestUnsyncedTime, lfsObjectsSyncedInPercentage, lfsObjectsVerifiedInPercentage);
    }
}
