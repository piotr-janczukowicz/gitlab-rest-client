package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusIssuableBuilder {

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

    private GitLabGeoNodeStatusIssuableBuilder() {}

    public static GitLabGeoNodeStatusIssuableBuilder builder() {
        return new GitLabGeoNodeStatusIssuableBuilder();
    }

    public static GitLabGeoNodeStatusIssuableBuilder builder(final GitLabGeoNodeStatusIssuable from) {
        return new GitLabGeoNodeStatusIssuableBuilder()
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

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsCount(final Integer issuableMetricImageUploadsCount) {
        this.issuableMetricImageUploadsCount = issuableMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsChecksumTotalCount(final Integer issuableMetricImageUploadsChecksumTotalCount) {
        this.issuableMetricImageUploadsChecksumTotalCount = issuableMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsChecksummedCount(final Integer issuableMetricImageUploadsChecksummedCount) {
        this.issuableMetricImageUploadsChecksummedCount = issuableMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsChecksumFailedCount(final Integer issuableMetricImageUploadsChecksumFailedCount) {
        this.issuableMetricImageUploadsChecksumFailedCount = issuableMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsSyncedCount(final Integer issuableMetricImageUploadsSyncedCount) {
        this.issuableMetricImageUploadsSyncedCount = issuableMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsFailedCount(final Integer issuableMetricImageUploadsFailedCount) {
        this.issuableMetricImageUploadsFailedCount = issuableMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsRegistryCount(final Integer issuableMetricImageUploadsRegistryCount) {
        this.issuableMetricImageUploadsRegistryCount = issuableMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsVerificationTotalCount(final Integer issuableMetricImageUploadsVerificationTotalCount) {
        this.issuableMetricImageUploadsVerificationTotalCount = issuableMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsVerifiedCount(final Integer issuableMetricImageUploadsVerifiedCount) {
        this.issuableMetricImageUploadsVerifiedCount = issuableMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsVerificationFailedCount(final Integer issuableMetricImageUploadsVerificationFailedCount) {
        this.issuableMetricImageUploadsVerificationFailedCount = issuableMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsOldestUnsyncedTime(final Integer issuableMetricImageUploadsOldestUnsyncedTime) {
        this.issuableMetricImageUploadsOldestUnsyncedTime = issuableMetricImageUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsSyncedInPercentage(final String issuableMetricImageUploadsSyncedInPercentage) {
        this.issuableMetricImageUploadsSyncedInPercentage = issuableMetricImageUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsVerifiedInPercentage(final String issuableMetricImageUploadsVerifiedInPercentage) {
        this.issuableMetricImageUploadsVerifiedInPercentage = issuableMetricImageUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusIssuable build() {
        return new GitLabGeoNodeStatusIssuable(issuableMetricImageUploadsCount, issuableMetricImageUploadsChecksumTotalCount, issuableMetricImageUploadsChecksummedCount, issuableMetricImageUploadsChecksumFailedCount, issuableMetricImageUploadsSyncedCount, issuableMetricImageUploadsFailedCount, issuableMetricImageUploadsRegistryCount, issuableMetricImageUploadsVerificationTotalCount, issuableMetricImageUploadsVerifiedCount, issuableMetricImageUploadsVerificationFailedCount, issuableMetricImageUploadsOldestUnsyncedTime, issuableMetricImageUploadsSyncedInPercentage, issuableMetricImageUploadsVerifiedInPercentage);
    }
}
