package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusLfsBuilder {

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

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsCount(final Integer lfsObjectsCount) {
        this.lfsObjectsCount = lfsObjectsCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsChecksumTotalCount(final Integer lfsObjectsChecksumTotalCount) {
        this.lfsObjectsChecksumTotalCount = lfsObjectsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsChecksummedCount(final Integer lfsObjectsChecksummedCount) {
        this.lfsObjectsChecksummedCount = lfsObjectsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsChecksumFailedCount(final Integer lfsObjectsChecksumFailedCount) {
        this.lfsObjectsChecksumFailedCount = lfsObjectsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsSyncedCount(final Integer lfsObjectsSyncedCount) {
        this.lfsObjectsSyncedCount = lfsObjectsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsFailedCount(final Integer lfsObjectsFailedCount) {
        this.lfsObjectsFailedCount = lfsObjectsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsRegistryCount(final Integer lfsObjectsRegistryCount) {
        this.lfsObjectsRegistryCount = lfsObjectsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsVerificationTotalCount(final Integer lfsObjectsVerificationTotalCount) {
        this.lfsObjectsVerificationTotalCount = lfsObjectsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsVerifiedCount(final Integer lfsObjectsVerifiedCount) {
        this.lfsObjectsVerifiedCount = lfsObjectsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsVerificationFailedCount(final Integer lfsObjectsVerificationFailedCount) {
        this.lfsObjectsVerificationFailedCount = lfsObjectsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusLfsBuilder lfsObjectsOldestUnsyncedTime(final Integer lfsObjectsOldestUnsyncedTime) {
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
