package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusUploadsBuilder {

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

    private GitLabGeoSiteStatusUploadsBuilder() {}

    public static GitLabGeoSiteStatusUploadsBuilder builder() {
        return new GitLabGeoSiteStatusUploadsBuilder();
    }

    public static GitLabGeoSiteStatusUploadsBuilder builder(final GitLabGeoSiteStatusUploads from) {
        return new GitLabGeoSiteStatusUploadsBuilder()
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

    public GitLabGeoSiteStatusUploadsBuilder uploadsCount(final String uploadsCount) {
        this.uploadsCount = uploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsChecksumTotalCount(final String uploadsChecksumTotalCount) {
        this.uploadsChecksumTotalCount = uploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsChecksummedCount(final String uploadsChecksummedCount) {
        this.uploadsChecksummedCount = uploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsChecksumFailedCount(final String uploadsChecksumFailedCount) {
        this.uploadsChecksumFailedCount = uploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsSyncedCount(final String uploadsSyncedCount) {
        this.uploadsSyncedCount = uploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsFailedCount(final String uploadsFailedCount) {
        this.uploadsFailedCount = uploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsRegistryCount(final String uploadsRegistryCount) {
        this.uploadsRegistryCount = uploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsVerificationTotalCount(final String uploadsVerificationTotalCount) {
        this.uploadsVerificationTotalCount = uploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsVerifiedCount(final String uploadsVerifiedCount) {
        this.uploadsVerifiedCount = uploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsVerificationFailedCount(final String uploadsVerificationFailedCount) {
        this.uploadsVerificationFailedCount = uploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsOldestUnsyncedTime(final String uploadsOldestUnsyncedTime) {
        this.uploadsOldestUnsyncedTime = uploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsSyncedInPercentage(final String uploadsSyncedInPercentage) {
        this.uploadsSyncedInPercentage = uploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusUploadsBuilder uploadsVerifiedInPercentage(final String uploadsVerifiedInPercentage) {
        this.uploadsVerifiedInPercentage = uploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusUploads build() {
        return new GitLabGeoSiteStatusUploads(uploadsCount, uploadsChecksumTotalCount, uploadsChecksummedCount, uploadsChecksumFailedCount, uploadsSyncedCount, uploadsFailedCount, uploadsRegistryCount, uploadsVerificationTotalCount, uploadsVerifiedCount, uploadsVerificationFailedCount, uploadsOldestUnsyncedTime, uploadsSyncedInPercentage, uploadsVerifiedInPercentage);
    }
}
