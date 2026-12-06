package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusUserBuilder {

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

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsCount(final String userPermissionExportUploadUploadsCount) {
        this.userPermissionExportUploadUploadsCount = userPermissionExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsChecksumTotalCount(final String userPermissionExportUploadUploadsChecksumTotalCount) {
        this.userPermissionExportUploadUploadsChecksumTotalCount = userPermissionExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsChecksummedCount(final String userPermissionExportUploadUploadsChecksummedCount) {
        this.userPermissionExportUploadUploadsChecksummedCount = userPermissionExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsChecksumFailedCount(final String userPermissionExportUploadUploadsChecksumFailedCount) {
        this.userPermissionExportUploadUploadsChecksumFailedCount = userPermissionExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsSyncedCount(final String userPermissionExportUploadUploadsSyncedCount) {
        this.userPermissionExportUploadUploadsSyncedCount = userPermissionExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsFailedCount(final String userPermissionExportUploadUploadsFailedCount) {
        this.userPermissionExportUploadUploadsFailedCount = userPermissionExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsRegistryCount(final String userPermissionExportUploadUploadsRegistryCount) {
        this.userPermissionExportUploadUploadsRegistryCount = userPermissionExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsVerificationTotalCount(final String userPermissionExportUploadUploadsVerificationTotalCount) {
        this.userPermissionExportUploadUploadsVerificationTotalCount = userPermissionExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsVerifiedCount(final String userPermissionExportUploadUploadsVerifiedCount) {
        this.userPermissionExportUploadUploadsVerifiedCount = userPermissionExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsVerificationFailedCount(final String userPermissionExportUploadUploadsVerificationFailedCount) {
        this.userPermissionExportUploadUploadsVerificationFailedCount = userPermissionExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userPermissionExportUploadUploadsOldestUnsyncedTime(final String userPermissionExportUploadUploadsOldestUnsyncedTime) {
        this.userPermissionExportUploadUploadsOldestUnsyncedTime = userPermissionExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsCount(final String userUploadsCount) {
        this.userUploadsCount = userUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsChecksumTotalCount(final String userUploadsChecksumTotalCount) {
        this.userUploadsChecksumTotalCount = userUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsChecksummedCount(final String userUploadsChecksummedCount) {
        this.userUploadsChecksummedCount = userUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsChecksumFailedCount(final String userUploadsChecksumFailedCount) {
        this.userUploadsChecksumFailedCount = userUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsSyncedCount(final String userUploadsSyncedCount) {
        this.userUploadsSyncedCount = userUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsFailedCount(final String userUploadsFailedCount) {
        this.userUploadsFailedCount = userUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsRegistryCount(final String userUploadsRegistryCount) {
        this.userUploadsRegistryCount = userUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsVerificationTotalCount(final String userUploadsVerificationTotalCount) {
        this.userUploadsVerificationTotalCount = userUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsVerifiedCount(final String userUploadsVerifiedCount) {
        this.userUploadsVerifiedCount = userUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsVerificationFailedCount(final String userUploadsVerificationFailedCount) {
        this.userUploadsVerificationFailedCount = userUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUserBuilder userUploadsOldestUnsyncedTime(final String userUploadsOldestUnsyncedTime) {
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
