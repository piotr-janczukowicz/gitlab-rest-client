package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAbuseBuilder {

    private Integer abuseReportUploadsCount;
    private Integer abuseReportUploadsChecksumTotalCount;
    private Integer abuseReportUploadsChecksummedCount;
    private Integer abuseReportUploadsChecksumFailedCount;
    private Integer abuseReportUploadsSyncedCount;
    private Integer abuseReportUploadsFailedCount;
    private Integer abuseReportUploadsRegistryCount;
    private Integer abuseReportUploadsVerificationTotalCount;
    private Integer abuseReportUploadsVerifiedCount;
    private Integer abuseReportUploadsVerificationFailedCount;
    private Integer abuseReportUploadsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsCount(final Integer abuseReportUploadsCount) {
        this.abuseReportUploadsCount = abuseReportUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsChecksumTotalCount(final Integer abuseReportUploadsChecksumTotalCount) {
        this.abuseReportUploadsChecksumTotalCount = abuseReportUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsChecksummedCount(final Integer abuseReportUploadsChecksummedCount) {
        this.abuseReportUploadsChecksummedCount = abuseReportUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsChecksumFailedCount(final Integer abuseReportUploadsChecksumFailedCount) {
        this.abuseReportUploadsChecksumFailedCount = abuseReportUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsSyncedCount(final Integer abuseReportUploadsSyncedCount) {
        this.abuseReportUploadsSyncedCount = abuseReportUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsFailedCount(final Integer abuseReportUploadsFailedCount) {
        this.abuseReportUploadsFailedCount = abuseReportUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsRegistryCount(final Integer abuseReportUploadsRegistryCount) {
        this.abuseReportUploadsRegistryCount = abuseReportUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsVerificationTotalCount(final Integer abuseReportUploadsVerificationTotalCount) {
        this.abuseReportUploadsVerificationTotalCount = abuseReportUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsVerifiedCount(final Integer abuseReportUploadsVerifiedCount) {
        this.abuseReportUploadsVerifiedCount = abuseReportUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsVerificationFailedCount(final Integer abuseReportUploadsVerificationFailedCount) {
        this.abuseReportUploadsVerificationFailedCount = abuseReportUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAbuseBuilder abuseReportUploadsOldestUnsyncedTime(final Integer abuseReportUploadsOldestUnsyncedTime) {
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
