package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAbuseBuilder {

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

    private GitLabGeoSiteStatusAbuseBuilder() {}

    public static GitLabGeoSiteStatusAbuseBuilder builder() {
        return new GitLabGeoSiteStatusAbuseBuilder();
    }

    public static GitLabGeoSiteStatusAbuseBuilder builder(final GitLabGeoSiteStatusAbuse from) {
        return new GitLabGeoSiteStatusAbuseBuilder()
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

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsCount(final Integer abuseReportUploadsCount) {
        this.abuseReportUploadsCount = abuseReportUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsChecksumTotalCount(final Integer abuseReportUploadsChecksumTotalCount) {
        this.abuseReportUploadsChecksumTotalCount = abuseReportUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsChecksummedCount(final Integer abuseReportUploadsChecksummedCount) {
        this.abuseReportUploadsChecksummedCount = abuseReportUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsChecksumFailedCount(final Integer abuseReportUploadsChecksumFailedCount) {
        this.abuseReportUploadsChecksumFailedCount = abuseReportUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsSyncedCount(final Integer abuseReportUploadsSyncedCount) {
        this.abuseReportUploadsSyncedCount = abuseReportUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsFailedCount(final Integer abuseReportUploadsFailedCount) {
        this.abuseReportUploadsFailedCount = abuseReportUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsRegistryCount(final Integer abuseReportUploadsRegistryCount) {
        this.abuseReportUploadsRegistryCount = abuseReportUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsVerificationTotalCount(final Integer abuseReportUploadsVerificationTotalCount) {
        this.abuseReportUploadsVerificationTotalCount = abuseReportUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsVerifiedCount(final Integer abuseReportUploadsVerifiedCount) {
        this.abuseReportUploadsVerifiedCount = abuseReportUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsVerificationFailedCount(final Integer abuseReportUploadsVerificationFailedCount) {
        this.abuseReportUploadsVerificationFailedCount = abuseReportUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsOldestUnsyncedTime(final Integer abuseReportUploadsOldestUnsyncedTime) {
        this.abuseReportUploadsOldestUnsyncedTime = abuseReportUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsSyncedInPercentage(final String abuseReportUploadsSyncedInPercentage) {
        this.abuseReportUploadsSyncedInPercentage = abuseReportUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAbuseBuilder abuseReportUploadsVerifiedInPercentage(final String abuseReportUploadsVerifiedInPercentage) {
        this.abuseReportUploadsVerifiedInPercentage = abuseReportUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAbuse build() {
        return new GitLabGeoSiteStatusAbuse(abuseReportUploadsCount, abuseReportUploadsChecksumTotalCount, abuseReportUploadsChecksummedCount, abuseReportUploadsChecksumFailedCount, abuseReportUploadsSyncedCount, abuseReportUploadsFailedCount, abuseReportUploadsRegistryCount, abuseReportUploadsVerificationTotalCount, abuseReportUploadsVerifiedCount, abuseReportUploadsVerificationFailedCount, abuseReportUploadsOldestUnsyncedTime, abuseReportUploadsSyncedInPercentage, abuseReportUploadsVerifiedInPercentage);
    }
}
