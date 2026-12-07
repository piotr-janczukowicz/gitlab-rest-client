package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusUserBuilder {

    private Integer userPermissionExportUploadUploadsCount;
    private Integer userPermissionExportUploadUploadsChecksumTotalCount;
    private Integer userPermissionExportUploadUploadsChecksummedCount;
    private Integer userPermissionExportUploadUploadsChecksumFailedCount;
    private Integer userPermissionExportUploadUploadsSyncedCount;
    private Integer userPermissionExportUploadUploadsFailedCount;
    private Integer userPermissionExportUploadUploadsRegistryCount;
    private Integer userPermissionExportUploadUploadsVerificationTotalCount;
    private Integer userPermissionExportUploadUploadsVerifiedCount;
    private Integer userPermissionExportUploadUploadsVerificationFailedCount;
    private Integer userPermissionExportUploadUploadsOldestUnsyncedTime;
    private Integer userUploadsCount;
    private Integer userUploadsChecksumTotalCount;
    private Integer userUploadsChecksummedCount;
    private Integer userUploadsChecksumFailedCount;
    private Integer userUploadsSyncedCount;
    private Integer userUploadsFailedCount;
    private Integer userUploadsRegistryCount;
    private Integer userUploadsVerificationTotalCount;
    private Integer userUploadsVerifiedCount;
    private Integer userUploadsVerificationFailedCount;
    private Integer userUploadsOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsCount(final Integer userPermissionExportUploadUploadsCount) {
        this.userPermissionExportUploadUploadsCount = userPermissionExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsChecksumTotalCount(final Integer userPermissionExportUploadUploadsChecksumTotalCount) {
        this.userPermissionExportUploadUploadsChecksumTotalCount = userPermissionExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsChecksummedCount(final Integer userPermissionExportUploadUploadsChecksummedCount) {
        this.userPermissionExportUploadUploadsChecksummedCount = userPermissionExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsChecksumFailedCount(final Integer userPermissionExportUploadUploadsChecksumFailedCount) {
        this.userPermissionExportUploadUploadsChecksumFailedCount = userPermissionExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsSyncedCount(final Integer userPermissionExportUploadUploadsSyncedCount) {
        this.userPermissionExportUploadUploadsSyncedCount = userPermissionExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsFailedCount(final Integer userPermissionExportUploadUploadsFailedCount) {
        this.userPermissionExportUploadUploadsFailedCount = userPermissionExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsRegistryCount(final Integer userPermissionExportUploadUploadsRegistryCount) {
        this.userPermissionExportUploadUploadsRegistryCount = userPermissionExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsVerificationTotalCount(final Integer userPermissionExportUploadUploadsVerificationTotalCount) {
        this.userPermissionExportUploadUploadsVerificationTotalCount = userPermissionExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsVerifiedCount(final Integer userPermissionExportUploadUploadsVerifiedCount) {
        this.userPermissionExportUploadUploadsVerifiedCount = userPermissionExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsVerificationFailedCount(final Integer userPermissionExportUploadUploadsVerificationFailedCount) {
        this.userPermissionExportUploadUploadsVerificationFailedCount = userPermissionExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userPermissionExportUploadUploadsOldestUnsyncedTime(final Integer userPermissionExportUploadUploadsOldestUnsyncedTime) {
        this.userPermissionExportUploadUploadsOldestUnsyncedTime = userPermissionExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsCount(final Integer userUploadsCount) {
        this.userUploadsCount = userUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsChecksumTotalCount(final Integer userUploadsChecksumTotalCount) {
        this.userUploadsChecksumTotalCount = userUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsChecksummedCount(final Integer userUploadsChecksummedCount) {
        this.userUploadsChecksummedCount = userUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsChecksumFailedCount(final Integer userUploadsChecksumFailedCount) {
        this.userUploadsChecksumFailedCount = userUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsSyncedCount(final Integer userUploadsSyncedCount) {
        this.userUploadsSyncedCount = userUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsFailedCount(final Integer userUploadsFailedCount) {
        this.userUploadsFailedCount = userUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsRegistryCount(final Integer userUploadsRegistryCount) {
        this.userUploadsRegistryCount = userUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsVerificationTotalCount(final Integer userUploadsVerificationTotalCount) {
        this.userUploadsVerificationTotalCount = userUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsVerifiedCount(final Integer userUploadsVerifiedCount) {
        this.userUploadsVerifiedCount = userUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsVerificationFailedCount(final Integer userUploadsVerificationFailedCount) {
        this.userUploadsVerificationFailedCount = userUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUserBuilder userUploadsOldestUnsyncedTime(final Integer userUploadsOldestUnsyncedTime) {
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
