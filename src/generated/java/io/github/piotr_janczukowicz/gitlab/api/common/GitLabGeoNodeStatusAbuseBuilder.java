package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAbuseBuilder {

    private String abuseReportUploadsCount;
    private String abuseReportUploadsChecksumTotalCount;
    private String abuseReportUploadsChecksummedCount;
    private String abuseReportUploadsChecksumFailedCount;
    private String abuseReportUploadsSyncedCount;
    private String abuseReportUploadsFailedCount;
    private String abuseReportUploadsRegistryCount;
    private String abuseReportUploadsVerificationTotalCount;
    private String abuseReportUploadsVerifiedCount;
    private String abuseReportUploadsVerificationFailedCount;
    private String abuseReportUploadsOldestUnsyncedTime;
    private String abuseReportUploadsSyncedInPercentage;
    private String abuseReportUploadsVerifiedInPercentage;

    private GitLabGeoNodeStatusAbuseBuilder() {}

    public static GitLabGeoNodeStatusAbuseBuilder builder() {
        return new GitLabGeoNodeStatusAbuseBuilder();
    }

    public static GitLabGeoNodeStatusAbuseBuilder builder(final GitLabGeoNodeStatusAbuse from) {
        return new GitLabGeoNodeStatusAbuseBuilder()
                .abuseReportUploadsCount(from.abuseReportUploadsCount())
                .abuseReportUploadsChecksumTotalCount(from.abuseReportUploadsChecksumTotalCount())
                .abuseReportUploadsChecksummedCount(from.abuseReportUploadsChecksummedCount())
                .abuseReportUploadsChecksumFailedCount(from.abuseReportUploadsChecksumFailedCount())
                .abuseReportUploadsSyncedCount(from.abuseReportUploadsSyncedCount())
                .abuseReportUploadsFailedCount(from.abuseReportUploadsFailedCount())
                .abuseReportUploadsRegistryCount(from.abuseReportUploadsRegistryCount())
                .abuseReportUploadsVerificationTotalCount(from.abuseReportUploadsVerificationTotalCount())
                .abuseReportUploadsVerifiedCount(from.abuseReportUploadsVerifiedCount())
                .abuseReportUploadsVerificationFailedCount(from.abuseReportUploadsVerificationFailedCount())
                .abuseReportUploadsOldestUnsyncedTime(from.abuseReportUploadsOldestUnsyncedTime())
                .abuseReportUploadsSyncedInPercentage(from.abuseReportUploadsSyncedInPercentage())
                .abuseReportUploadsVerifiedInPercentage(from.abuseReportUploadsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsCount(final String abuseReportUploadsCount) {
        this.abuseReportUploadsCount = abuseReportUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsChecksumTotalCount(final String abuseReportUploadsChecksumTotalCount) {
        this.abuseReportUploadsChecksumTotalCount = abuseReportUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsChecksummedCount(final String abuseReportUploadsChecksummedCount) {
        this.abuseReportUploadsChecksummedCount = abuseReportUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsChecksumFailedCount(final String abuseReportUploadsChecksumFailedCount) {
        this.abuseReportUploadsChecksumFailedCount = abuseReportUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsSyncedCount(final String abuseReportUploadsSyncedCount) {
        this.abuseReportUploadsSyncedCount = abuseReportUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsFailedCount(final String abuseReportUploadsFailedCount) {
        this.abuseReportUploadsFailedCount = abuseReportUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsRegistryCount(final String abuseReportUploadsRegistryCount) {
        this.abuseReportUploadsRegistryCount = abuseReportUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsVerificationTotalCount(final String abuseReportUploadsVerificationTotalCount) {
        this.abuseReportUploadsVerificationTotalCount = abuseReportUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsVerifiedCount(final String abuseReportUploadsVerifiedCount) {
        this.abuseReportUploadsVerifiedCount = abuseReportUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsVerificationFailedCount(final String abuseReportUploadsVerificationFailedCount) {
        this.abuseReportUploadsVerificationFailedCount = abuseReportUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsOldestUnsyncedTime(final String abuseReportUploadsOldestUnsyncedTime) {
        this.abuseReportUploadsOldestUnsyncedTime = abuseReportUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsSyncedInPercentage(final String abuseReportUploadsSyncedInPercentage) {
        this.abuseReportUploadsSyncedInPercentage = abuseReportUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsVerifiedInPercentage(final String abuseReportUploadsVerifiedInPercentage) {
        this.abuseReportUploadsVerifiedInPercentage = abuseReportUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAbuse build() {
        return new GitLabGeoNodeStatusAbuse(abuseReportUploadsCount, abuseReportUploadsChecksumTotalCount, abuseReportUploadsChecksummedCount, abuseReportUploadsChecksumFailedCount, abuseReportUploadsSyncedCount, abuseReportUploadsFailedCount, abuseReportUploadsRegistryCount, abuseReportUploadsVerificationTotalCount, abuseReportUploadsVerifiedCount, abuseReportUploadsVerificationFailedCount, abuseReportUploadsOldestUnsyncedTime, abuseReportUploadsSyncedInPercentage, abuseReportUploadsVerifiedInPercentage);
    }
}
