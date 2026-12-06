package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusIssuableBuilder {

    private String issuableMetricImageUploadsCount;
    private String issuableMetricImageUploadsChecksumTotalCount;
    private String issuableMetricImageUploadsChecksummedCount;
    private String issuableMetricImageUploadsChecksumFailedCount;
    private String issuableMetricImageUploadsSyncedCount;
    private String issuableMetricImageUploadsFailedCount;
    private String issuableMetricImageUploadsRegistryCount;
    private String issuableMetricImageUploadsVerificationTotalCount;
    private String issuableMetricImageUploadsVerifiedCount;
    private String issuableMetricImageUploadsVerificationFailedCount;
    private String issuableMetricImageUploadsOldestUnsyncedTime;
    private String issuableMetricImageUploadsSyncedInPercentage;
    private String issuableMetricImageUploadsVerifiedInPercentage;

    private GitLabGeoSiteStatusIssuableBuilder() {}

    public static GitLabGeoSiteStatusIssuableBuilder builder() {
        return new GitLabGeoSiteStatusIssuableBuilder();
    }

    public static GitLabGeoSiteStatusIssuableBuilder builder(final GitLabGeoSiteStatusIssuable from) {
        return new GitLabGeoSiteStatusIssuableBuilder()
                .issuableMetricImageUploadsCount(from.issuableMetricImageUploadsCount())
                .issuableMetricImageUploadsChecksumTotalCount(from.issuableMetricImageUploadsChecksumTotalCount())
                .issuableMetricImageUploadsChecksummedCount(from.issuableMetricImageUploadsChecksummedCount())
                .issuableMetricImageUploadsChecksumFailedCount(from.issuableMetricImageUploadsChecksumFailedCount())
                .issuableMetricImageUploadsSyncedCount(from.issuableMetricImageUploadsSyncedCount())
                .issuableMetricImageUploadsFailedCount(from.issuableMetricImageUploadsFailedCount())
                .issuableMetricImageUploadsRegistryCount(from.issuableMetricImageUploadsRegistryCount())
                .issuableMetricImageUploadsVerificationTotalCount(from.issuableMetricImageUploadsVerificationTotalCount())
                .issuableMetricImageUploadsVerifiedCount(from.issuableMetricImageUploadsVerifiedCount())
                .issuableMetricImageUploadsVerificationFailedCount(from.issuableMetricImageUploadsVerificationFailedCount())
                .issuableMetricImageUploadsOldestUnsyncedTime(from.issuableMetricImageUploadsOldestUnsyncedTime())
                .issuableMetricImageUploadsSyncedInPercentage(from.issuableMetricImageUploadsSyncedInPercentage())
                .issuableMetricImageUploadsVerifiedInPercentage(from.issuableMetricImageUploadsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsCount(final String issuableMetricImageUploadsCount) {
        this.issuableMetricImageUploadsCount = issuableMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsChecksumTotalCount(final String issuableMetricImageUploadsChecksumTotalCount) {
        this.issuableMetricImageUploadsChecksumTotalCount = issuableMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsChecksummedCount(final String issuableMetricImageUploadsChecksummedCount) {
        this.issuableMetricImageUploadsChecksummedCount = issuableMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsChecksumFailedCount(final String issuableMetricImageUploadsChecksumFailedCount) {
        this.issuableMetricImageUploadsChecksumFailedCount = issuableMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsSyncedCount(final String issuableMetricImageUploadsSyncedCount) {
        this.issuableMetricImageUploadsSyncedCount = issuableMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsFailedCount(final String issuableMetricImageUploadsFailedCount) {
        this.issuableMetricImageUploadsFailedCount = issuableMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsRegistryCount(final String issuableMetricImageUploadsRegistryCount) {
        this.issuableMetricImageUploadsRegistryCount = issuableMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsVerificationTotalCount(final String issuableMetricImageUploadsVerificationTotalCount) {
        this.issuableMetricImageUploadsVerificationTotalCount = issuableMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsVerifiedCount(final String issuableMetricImageUploadsVerifiedCount) {
        this.issuableMetricImageUploadsVerifiedCount = issuableMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsVerificationFailedCount(final String issuableMetricImageUploadsVerificationFailedCount) {
        this.issuableMetricImageUploadsVerificationFailedCount = issuableMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsOldestUnsyncedTime(final String issuableMetricImageUploadsOldestUnsyncedTime) {
        this.issuableMetricImageUploadsOldestUnsyncedTime = issuableMetricImageUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsSyncedInPercentage(final String issuableMetricImageUploadsSyncedInPercentage) {
        this.issuableMetricImageUploadsSyncedInPercentage = issuableMetricImageUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsVerifiedInPercentage(final String issuableMetricImageUploadsVerifiedInPercentage) {
        this.issuableMetricImageUploadsVerifiedInPercentage = issuableMetricImageUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusIssuable build() {
        return new GitLabGeoSiteStatusIssuable(issuableMetricImageUploadsCount, issuableMetricImageUploadsChecksumTotalCount, issuableMetricImageUploadsChecksummedCount, issuableMetricImageUploadsChecksumFailedCount, issuableMetricImageUploadsSyncedCount, issuableMetricImageUploadsFailedCount, issuableMetricImageUploadsRegistryCount, issuableMetricImageUploadsVerificationTotalCount, issuableMetricImageUploadsVerifiedCount, issuableMetricImageUploadsVerificationFailedCount, issuableMetricImageUploadsOldestUnsyncedTime, issuableMetricImageUploadsSyncedInPercentage, issuableMetricImageUploadsVerifiedInPercentage);
    }
}
