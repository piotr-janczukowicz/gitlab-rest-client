package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusUploadsBuilder {

    private String uploadsCount;
    private String uploadsChecksumTotalCount;
    private String uploadsChecksummedCount;
    private String uploadsChecksumFailedCount;
    private String uploadsSyncedCount;
    private String uploadsFailedCount;
    private String uploadsRegistryCount;
    private String uploadsVerificationTotalCount;
    private String uploadsVerifiedCount;
    private String uploadsVerificationFailedCount;
    private String uploadsOldestUnsyncedTime;
    private String uploadsSyncedInPercentage;
    private String uploadsVerifiedInPercentage;

    private GitLabGeoNodeStatusUploadsBuilder() {}

    public static GitLabGeoNodeStatusUploadsBuilder builder() {
        return new GitLabGeoNodeStatusUploadsBuilder();
    }

    public static GitLabGeoNodeStatusUploadsBuilder builder(final GitLabGeoNodeStatusUploads from) {
        return new GitLabGeoNodeStatusUploadsBuilder()
                .uploadsCount(from.uploadsCount())
                .uploadsChecksumTotalCount(from.uploadsChecksumTotalCount())
                .uploadsChecksummedCount(from.uploadsChecksummedCount())
                .uploadsChecksumFailedCount(from.uploadsChecksumFailedCount())
                .uploadsSyncedCount(from.uploadsSyncedCount())
                .uploadsFailedCount(from.uploadsFailedCount())
                .uploadsRegistryCount(from.uploadsRegistryCount())
                .uploadsVerificationTotalCount(from.uploadsVerificationTotalCount())
                .uploadsVerifiedCount(from.uploadsVerifiedCount())
                .uploadsVerificationFailedCount(from.uploadsVerificationFailedCount())
                .uploadsOldestUnsyncedTime(from.uploadsOldestUnsyncedTime())
                .uploadsSyncedInPercentage(from.uploadsSyncedInPercentage())
                .uploadsVerifiedInPercentage(from.uploadsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsCount(final String uploadsCount) {
        this.uploadsCount = uploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsChecksumTotalCount(final String uploadsChecksumTotalCount) {
        this.uploadsChecksumTotalCount = uploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsChecksummedCount(final String uploadsChecksummedCount) {
        this.uploadsChecksummedCount = uploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsChecksumFailedCount(final String uploadsChecksumFailedCount) {
        this.uploadsChecksumFailedCount = uploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsSyncedCount(final String uploadsSyncedCount) {
        this.uploadsSyncedCount = uploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsFailedCount(final String uploadsFailedCount) {
        this.uploadsFailedCount = uploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsRegistryCount(final String uploadsRegistryCount) {
        this.uploadsRegistryCount = uploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsVerificationTotalCount(final String uploadsVerificationTotalCount) {
        this.uploadsVerificationTotalCount = uploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsVerifiedCount(final String uploadsVerifiedCount) {
        this.uploadsVerifiedCount = uploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsVerificationFailedCount(final String uploadsVerificationFailedCount) {
        this.uploadsVerificationFailedCount = uploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsOldestUnsyncedTime(final String uploadsOldestUnsyncedTime) {
        this.uploadsOldestUnsyncedTime = uploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsSyncedInPercentage(final String uploadsSyncedInPercentage) {
        this.uploadsSyncedInPercentage = uploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusUploadsBuilder uploadsVerifiedInPercentage(final String uploadsVerifiedInPercentage) {
        this.uploadsVerifiedInPercentage = uploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusUploads build() {
        return new GitLabGeoNodeStatusUploads(uploadsCount, uploadsChecksumTotalCount, uploadsChecksummedCount, uploadsChecksumFailedCount, uploadsSyncedCount, uploadsFailedCount, uploadsRegistryCount, uploadsVerificationTotalCount, uploadsVerifiedCount, uploadsVerificationFailedCount, uploadsOldestUnsyncedTime, uploadsSyncedInPercentage, uploadsVerifiedInPercentage);
    }
}
