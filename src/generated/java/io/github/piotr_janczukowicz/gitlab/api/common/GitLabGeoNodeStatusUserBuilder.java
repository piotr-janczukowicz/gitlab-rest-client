package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusUserBuilder {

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

    private GitLabGeoNodeStatusUserBuilder() {}

    public static GitLabGeoNodeStatusUserBuilder builder() {
        return new GitLabGeoNodeStatusUserBuilder();
    }

    public static GitLabGeoNodeStatusUserBuilder builder(final GitLabGeoNodeStatusUser from) {
        return new GitLabGeoNodeStatusUserBuilder()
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

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsCount(final Integer userPermissionExportUploadUploadsCount) {
        this.userPermissionExportUploadUploadsCount = userPermissionExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsChecksumTotalCount(final Integer userPermissionExportUploadUploadsChecksumTotalCount) {
        this.userPermissionExportUploadUploadsChecksumTotalCount = userPermissionExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsChecksummedCount(final Integer userPermissionExportUploadUploadsChecksummedCount) {
        this.userPermissionExportUploadUploadsChecksummedCount = userPermissionExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsChecksumFailedCount(final Integer userPermissionExportUploadUploadsChecksumFailedCount) {
        this.userPermissionExportUploadUploadsChecksumFailedCount = userPermissionExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsSyncedCount(final Integer userPermissionExportUploadUploadsSyncedCount) {
        this.userPermissionExportUploadUploadsSyncedCount = userPermissionExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsFailedCount(final Integer userPermissionExportUploadUploadsFailedCount) {
        this.userPermissionExportUploadUploadsFailedCount = userPermissionExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsRegistryCount(final Integer userPermissionExportUploadUploadsRegistryCount) {
        this.userPermissionExportUploadUploadsRegistryCount = userPermissionExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsVerificationTotalCount(final Integer userPermissionExportUploadUploadsVerificationTotalCount) {
        this.userPermissionExportUploadUploadsVerificationTotalCount = userPermissionExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsVerifiedCount(final Integer userPermissionExportUploadUploadsVerifiedCount) {
        this.userPermissionExportUploadUploadsVerifiedCount = userPermissionExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsVerificationFailedCount(final Integer userPermissionExportUploadUploadsVerificationFailedCount) {
        this.userPermissionExportUploadUploadsVerificationFailedCount = userPermissionExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsOldestUnsyncedTime(final Integer userPermissionExportUploadUploadsOldestUnsyncedTime) {
        this.userPermissionExportUploadUploadsOldestUnsyncedTime = userPermissionExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsCount(final Integer userUploadsCount) {
        this.userUploadsCount = userUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsChecksumTotalCount(final Integer userUploadsChecksumTotalCount) {
        this.userUploadsChecksumTotalCount = userUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsChecksummedCount(final Integer userUploadsChecksummedCount) {
        this.userUploadsChecksummedCount = userUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsChecksumFailedCount(final Integer userUploadsChecksumFailedCount) {
        this.userUploadsChecksumFailedCount = userUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsSyncedCount(final Integer userUploadsSyncedCount) {
        this.userUploadsSyncedCount = userUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsFailedCount(final Integer userUploadsFailedCount) {
        this.userUploadsFailedCount = userUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsRegistryCount(final Integer userUploadsRegistryCount) {
        this.userUploadsRegistryCount = userUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsVerificationTotalCount(final Integer userUploadsVerificationTotalCount) {
        this.userUploadsVerificationTotalCount = userUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsVerifiedCount(final Integer userUploadsVerifiedCount) {
        this.userUploadsVerifiedCount = userUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsVerificationFailedCount(final Integer userUploadsVerificationFailedCount) {
        this.userUploadsVerificationFailedCount = userUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsOldestUnsyncedTime(final Integer userUploadsOldestUnsyncedTime) {
        this.userUploadsOldestUnsyncedTime = userUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsSyncedInPercentage(final String userPermissionExportUploadUploadsSyncedInPercentage) {
        this.userPermissionExportUploadUploadsSyncedInPercentage = userPermissionExportUploadUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsVerifiedInPercentage(final String userPermissionExportUploadUploadsVerifiedInPercentage) {
        this.userPermissionExportUploadUploadsVerifiedInPercentage = userPermissionExportUploadUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsSyncedInPercentage(final String userUploadsSyncedInPercentage) {
        this.userUploadsSyncedInPercentage = userUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsVerifiedInPercentage(final String userUploadsVerifiedInPercentage) {
        this.userUploadsVerifiedInPercentage = userUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusUser build() {
        return new GitLabGeoNodeStatusUser(userPermissionExportUploadUploadsCount, userPermissionExportUploadUploadsChecksumTotalCount, userPermissionExportUploadUploadsChecksummedCount, userPermissionExportUploadUploadsChecksumFailedCount, userPermissionExportUploadUploadsSyncedCount, userPermissionExportUploadUploadsFailedCount, userPermissionExportUploadUploadsRegistryCount, userPermissionExportUploadUploadsVerificationTotalCount, userPermissionExportUploadUploadsVerifiedCount, userPermissionExportUploadUploadsVerificationFailedCount, userPermissionExportUploadUploadsOldestUnsyncedTime, userUploadsCount, userUploadsChecksumTotalCount, userUploadsChecksummedCount, userUploadsChecksumFailedCount, userUploadsSyncedCount, userUploadsFailedCount, userUploadsRegistryCount, userUploadsVerificationTotalCount, userUploadsVerifiedCount, userUploadsVerificationFailedCount, userUploadsOldestUnsyncedTime, userPermissionExportUploadUploadsSyncedInPercentage, userPermissionExportUploadUploadsVerifiedInPercentage, userUploadsSyncedInPercentage, userUploadsVerifiedInPercentage);
    }
}
