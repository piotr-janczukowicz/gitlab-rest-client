package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusIssuableBuilder {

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

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsCount(final String issuableMetricImageUploadsCount) {
        this.issuableMetricImageUploadsCount = issuableMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsChecksumTotalCount(final String issuableMetricImageUploadsChecksumTotalCount) {
        this.issuableMetricImageUploadsChecksumTotalCount = issuableMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsChecksummedCount(final String issuableMetricImageUploadsChecksummedCount) {
        this.issuableMetricImageUploadsChecksummedCount = issuableMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsChecksumFailedCount(final String issuableMetricImageUploadsChecksumFailedCount) {
        this.issuableMetricImageUploadsChecksumFailedCount = issuableMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsSyncedCount(final String issuableMetricImageUploadsSyncedCount) {
        this.issuableMetricImageUploadsSyncedCount = issuableMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsFailedCount(final String issuableMetricImageUploadsFailedCount) {
        this.issuableMetricImageUploadsFailedCount = issuableMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsRegistryCount(final String issuableMetricImageUploadsRegistryCount) {
        this.issuableMetricImageUploadsRegistryCount = issuableMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsVerificationTotalCount(final String issuableMetricImageUploadsVerificationTotalCount) {
        this.issuableMetricImageUploadsVerificationTotalCount = issuableMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsVerifiedCount(final String issuableMetricImageUploadsVerifiedCount) {
        this.issuableMetricImageUploadsVerifiedCount = issuableMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsVerificationFailedCount(final String issuableMetricImageUploadsVerificationFailedCount) {
        this.issuableMetricImageUploadsVerificationFailedCount = issuableMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusIssuableBuilder issuableMetricImageUploadsOldestUnsyncedTime(final String issuableMetricImageUploadsOldestUnsyncedTime) {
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
