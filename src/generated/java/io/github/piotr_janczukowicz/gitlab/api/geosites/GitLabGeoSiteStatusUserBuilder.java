package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusUserBuilder {

    private String userPermissionExportUploadUploadsCount;
    private String userPermissionExportUploadUploadsChecksumTotalCount;
    private String userPermissionExportUploadUploadsChecksummedCount;
    private String userPermissionExportUploadUploadsChecksumFailedCount;
    private String userPermissionExportUploadUploadsSyncedCount;
    private String userPermissionExportUploadUploadsFailedCount;
    private String userPermissionExportUploadUploadsRegistryCount;
    private String userPermissionExportUploadUploadsVerificationTotalCount;
    private String userPermissionExportUploadUploadsVerifiedCount;
    private String userPermissionExportUploadUploadsVerificationFailedCount;
    private String userPermissionExportUploadUploadsOldestUnsyncedTime;
    private String userUploadsCount;
    private String userUploadsChecksumTotalCount;
    private String userUploadsChecksummedCount;
    private String userUploadsChecksumFailedCount;
    private String userUploadsSyncedCount;
    private String userUploadsFailedCount;
    private String userUploadsRegistryCount;
    private String userUploadsVerificationTotalCount;
    private String userUploadsVerifiedCount;
    private String userUploadsVerificationFailedCount;
    private String userUploadsOldestUnsyncedTime;
    private String userPermissionExportUploadUploadsSyncedInPercentage;
    private String userPermissionExportUploadUploadsVerifiedInPercentage;
    private String userUploadsSyncedInPercentage;
    private String userUploadsVerifiedInPercentage;

    private GitLabGeoSiteStatusUserBuilder() {}

    public static GitLabGeoSiteStatusUserBuilder builder() {
        return new GitLabGeoSiteStatusUserBuilder();
    }

    public static GitLabGeoSiteStatusUserBuilder builder(final GitLabGeoSiteStatusUser from) {
        return new GitLabGeoSiteStatusUserBuilder()
                .userPermissionExportUploadUploadsCount(from.userPermissionExportUploadUploadsCount())
                .userPermissionExportUploadUploadsChecksumTotalCount(from.userPermissionExportUploadUploadsChecksumTotalCount())
                .userPermissionExportUploadUploadsChecksummedCount(from.userPermissionExportUploadUploadsChecksummedCount())
                .userPermissionExportUploadUploadsChecksumFailedCount(from.userPermissionExportUploadUploadsChecksumFailedCount())
                .userPermissionExportUploadUploadsSyncedCount(from.userPermissionExportUploadUploadsSyncedCount())
                .userPermissionExportUploadUploadsFailedCount(from.userPermissionExportUploadUploadsFailedCount())
                .userPermissionExportUploadUploadsRegistryCount(from.userPermissionExportUploadUploadsRegistryCount())
                .userPermissionExportUploadUploadsVerificationTotalCount(from.userPermissionExportUploadUploadsVerificationTotalCount())
                .userPermissionExportUploadUploadsVerifiedCount(from.userPermissionExportUploadUploadsVerifiedCount())
                .userPermissionExportUploadUploadsVerificationFailedCount(from.userPermissionExportUploadUploadsVerificationFailedCount())
                .userPermissionExportUploadUploadsOldestUnsyncedTime(from.userPermissionExportUploadUploadsOldestUnsyncedTime())
                .userUploadsCount(from.userUploadsCount())
                .userUploadsChecksumTotalCount(from.userUploadsChecksumTotalCount())
                .userUploadsChecksummedCount(from.userUploadsChecksummedCount())
                .userUploadsChecksumFailedCount(from.userUploadsChecksumFailedCount())
                .userUploadsSyncedCount(from.userUploadsSyncedCount())
                .userUploadsFailedCount(from.userUploadsFailedCount())
                .userUploadsRegistryCount(from.userUploadsRegistryCount())
                .userUploadsVerificationTotalCount(from.userUploadsVerificationTotalCount())
                .userUploadsVerifiedCount(from.userUploadsVerifiedCount())
                .userUploadsVerificationFailedCount(from.userUploadsVerificationFailedCount())
                .userUploadsOldestUnsyncedTime(from.userUploadsOldestUnsyncedTime())
                .userPermissionExportUploadUploadsSyncedInPercentage(from.userPermissionExportUploadUploadsSyncedInPercentage())
                .userPermissionExportUploadUploadsVerifiedInPercentage(from.userPermissionExportUploadUploadsVerifiedInPercentage())
                .userUploadsSyncedInPercentage(from.userUploadsSyncedInPercentage())
                .userUploadsVerifiedInPercentage(from.userUploadsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsCount(final String userPermissionExportUploadUploadsCount) {
        this.userPermissionExportUploadUploadsCount = userPermissionExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsChecksumTotalCount(final String userPermissionExportUploadUploadsChecksumTotalCount) {
        this.userPermissionExportUploadUploadsChecksumTotalCount = userPermissionExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsChecksummedCount(final String userPermissionExportUploadUploadsChecksummedCount) {
        this.userPermissionExportUploadUploadsChecksummedCount = userPermissionExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsChecksumFailedCount(final String userPermissionExportUploadUploadsChecksumFailedCount) {
        this.userPermissionExportUploadUploadsChecksumFailedCount = userPermissionExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsSyncedCount(final String userPermissionExportUploadUploadsSyncedCount) {
        this.userPermissionExportUploadUploadsSyncedCount = userPermissionExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsFailedCount(final String userPermissionExportUploadUploadsFailedCount) {
        this.userPermissionExportUploadUploadsFailedCount = userPermissionExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsRegistryCount(final String userPermissionExportUploadUploadsRegistryCount) {
        this.userPermissionExportUploadUploadsRegistryCount = userPermissionExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsVerificationTotalCount(final String userPermissionExportUploadUploadsVerificationTotalCount) {
        this.userPermissionExportUploadUploadsVerificationTotalCount = userPermissionExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsVerifiedCount(final String userPermissionExportUploadUploadsVerifiedCount) {
        this.userPermissionExportUploadUploadsVerifiedCount = userPermissionExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsVerificationFailedCount(final String userPermissionExportUploadUploadsVerificationFailedCount) {
        this.userPermissionExportUploadUploadsVerificationFailedCount = userPermissionExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsOldestUnsyncedTime(final String userPermissionExportUploadUploadsOldestUnsyncedTime) {
        this.userPermissionExportUploadUploadsOldestUnsyncedTime = userPermissionExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsCount(final String userUploadsCount) {
        this.userUploadsCount = userUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsChecksumTotalCount(final String userUploadsChecksumTotalCount) {
        this.userUploadsChecksumTotalCount = userUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsChecksummedCount(final String userUploadsChecksummedCount) {
        this.userUploadsChecksummedCount = userUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsChecksumFailedCount(final String userUploadsChecksumFailedCount) {
        this.userUploadsChecksumFailedCount = userUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsSyncedCount(final String userUploadsSyncedCount) {
        this.userUploadsSyncedCount = userUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsFailedCount(final String userUploadsFailedCount) {
        this.userUploadsFailedCount = userUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsRegistryCount(final String userUploadsRegistryCount) {
        this.userUploadsRegistryCount = userUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsVerificationTotalCount(final String userUploadsVerificationTotalCount) {
        this.userUploadsVerificationTotalCount = userUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsVerifiedCount(final String userUploadsVerifiedCount) {
        this.userUploadsVerifiedCount = userUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsVerificationFailedCount(final String userUploadsVerificationFailedCount) {
        this.userUploadsVerificationFailedCount = userUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsOldestUnsyncedTime(final String userUploadsOldestUnsyncedTime) {
        this.userUploadsOldestUnsyncedTime = userUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsSyncedInPercentage(final String userPermissionExportUploadUploadsSyncedInPercentage) {
        this.userPermissionExportUploadUploadsSyncedInPercentage = userPermissionExportUploadUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsVerifiedInPercentage(final String userPermissionExportUploadUploadsVerifiedInPercentage) {
        this.userPermissionExportUploadUploadsVerifiedInPercentage = userPermissionExportUploadUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsSyncedInPercentage(final String userUploadsSyncedInPercentage) {
        this.userUploadsSyncedInPercentage = userUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsVerifiedInPercentage(final String userUploadsVerifiedInPercentage) {
        this.userUploadsVerifiedInPercentage = userUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusUser build() {
        return new GitLabGeoSiteStatusUser(userPermissionExportUploadUploadsCount, userPermissionExportUploadUploadsChecksumTotalCount, userPermissionExportUploadUploadsChecksummedCount, userPermissionExportUploadUploadsChecksumFailedCount, userPermissionExportUploadUploadsSyncedCount, userPermissionExportUploadUploadsFailedCount, userPermissionExportUploadUploadsRegistryCount, userPermissionExportUploadUploadsVerificationTotalCount, userPermissionExportUploadUploadsVerifiedCount, userPermissionExportUploadUploadsVerificationFailedCount, userPermissionExportUploadUploadsOldestUnsyncedTime, userUploadsCount, userUploadsChecksumTotalCount, userUploadsChecksummedCount, userUploadsChecksumFailedCount, userUploadsSyncedCount, userUploadsFailedCount, userUploadsRegistryCount, userUploadsVerificationTotalCount, userUploadsVerifiedCount, userUploadsVerificationFailedCount, userUploadsOldestUnsyncedTime, userPermissionExportUploadUploadsSyncedInPercentage, userPermissionExportUploadUploadsVerifiedInPercentage, userUploadsSyncedInPercentage, userUploadsVerifiedInPercentage);
    }
}
