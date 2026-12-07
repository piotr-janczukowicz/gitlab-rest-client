package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusIssuableBuilder {

    private Integer issuableMetricImageUploadsCount;
    private Integer issuableMetricImageUploadsChecksumTotalCount;
    private Integer issuableMetricImageUploadsChecksummedCount;
    private Integer issuableMetricImageUploadsChecksumFailedCount;
    private Integer issuableMetricImageUploadsSyncedCount;
    private Integer issuableMetricImageUploadsFailedCount;
    private Integer issuableMetricImageUploadsRegistryCount;
    private Integer issuableMetricImageUploadsVerificationTotalCount;
    private Integer issuableMetricImageUploadsVerifiedCount;
    private Integer issuableMetricImageUploadsVerificationFailedCount;
    private Integer issuableMetricImageUploadsOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsCount(final Integer issuableMetricImageUploadsCount) {
        this.issuableMetricImageUploadsCount = issuableMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsChecksumTotalCount(final Integer issuableMetricImageUploadsChecksumTotalCount) {
        this.issuableMetricImageUploadsChecksumTotalCount = issuableMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsChecksummedCount(final Integer issuableMetricImageUploadsChecksummedCount) {
        this.issuableMetricImageUploadsChecksummedCount = issuableMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsChecksumFailedCount(final Integer issuableMetricImageUploadsChecksumFailedCount) {
        this.issuableMetricImageUploadsChecksumFailedCount = issuableMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsSyncedCount(final Integer issuableMetricImageUploadsSyncedCount) {
        this.issuableMetricImageUploadsSyncedCount = issuableMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsFailedCount(final Integer issuableMetricImageUploadsFailedCount) {
        this.issuableMetricImageUploadsFailedCount = issuableMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsRegistryCount(final Integer issuableMetricImageUploadsRegistryCount) {
        this.issuableMetricImageUploadsRegistryCount = issuableMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsVerificationTotalCount(final Integer issuableMetricImageUploadsVerificationTotalCount) {
        this.issuableMetricImageUploadsVerificationTotalCount = issuableMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsVerifiedCount(final Integer issuableMetricImageUploadsVerifiedCount) {
        this.issuableMetricImageUploadsVerifiedCount = issuableMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsVerificationFailedCount(final Integer issuableMetricImageUploadsVerificationFailedCount) {
        this.issuableMetricImageUploadsVerificationFailedCount = issuableMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusIssuableBuilder issuableMetricImageUploadsOldestUnsyncedTime(final Integer issuableMetricImageUploadsOldestUnsyncedTime) {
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
