package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAlertBuilder {

    private Integer alertManagementMetricImageUploadsCount;
    private Integer alertManagementMetricImageUploadsChecksumTotalCount;
    private Integer alertManagementMetricImageUploadsChecksummedCount;
    private Integer alertManagementMetricImageUploadsChecksumFailedCount;
    private Integer alertManagementMetricImageUploadsSyncedCount;
    private Integer alertManagementMetricImageUploadsFailedCount;
    private Integer alertManagementMetricImageUploadsRegistryCount;
    private Integer alertManagementMetricImageUploadsVerificationTotalCount;
    private Integer alertManagementMetricImageUploadsVerifiedCount;
    private Integer alertManagementMetricImageUploadsVerificationFailedCount;
    private Integer alertManagementMetricImageUploadsOldestUnsyncedTime;
    private String alertManagementMetricImageUploadsSyncedInPercentage;
    private String alertManagementMetricImageUploadsVerifiedInPercentage;

    private GitLabGeoNodeStatusAlertBuilder() {}

    public static GitLabGeoNodeStatusAlertBuilder builder() {
        return new GitLabGeoNodeStatusAlertBuilder();
    }

    public static GitLabGeoNodeStatusAlertBuilder builder(final GitLabGeoNodeStatusAlert from) {
        return new GitLabGeoNodeStatusAlertBuilder()
                .alertManagementMetricImageUploadsCount(from.alertManagementMetricImageUploadsCount())
                .alertManagementMetricImageUploadsChecksumTotalCount(from.alertManagementMetricImageUploadsChecksumTotalCount())
                .alertManagementMetricImageUploadsChecksummedCount(from.alertManagementMetricImageUploadsChecksummedCount())
                .alertManagementMetricImageUploadsChecksumFailedCount(from.alertManagementMetricImageUploadsChecksumFailedCount())
                .alertManagementMetricImageUploadsSyncedCount(from.alertManagementMetricImageUploadsSyncedCount())
                .alertManagementMetricImageUploadsFailedCount(from.alertManagementMetricImageUploadsFailedCount())
                .alertManagementMetricImageUploadsRegistryCount(from.alertManagementMetricImageUploadsRegistryCount())
                .alertManagementMetricImageUploadsVerificationTotalCount(from.alertManagementMetricImageUploadsVerificationTotalCount())
                .alertManagementMetricImageUploadsVerifiedCount(from.alertManagementMetricImageUploadsVerifiedCount())
                .alertManagementMetricImageUploadsVerificationFailedCount(from.alertManagementMetricImageUploadsVerificationFailedCount())
                .alertManagementMetricImageUploadsOldestUnsyncedTime(from.alertManagementMetricImageUploadsOldestUnsyncedTime())
                .alertManagementMetricImageUploadsSyncedInPercentage(from.alertManagementMetricImageUploadsSyncedInPercentage())
                .alertManagementMetricImageUploadsVerifiedInPercentage(from.alertManagementMetricImageUploadsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsCount(final Integer alertManagementMetricImageUploadsCount) {
        this.alertManagementMetricImageUploadsCount = alertManagementMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsChecksumTotalCount(final Integer alertManagementMetricImageUploadsChecksumTotalCount) {
        this.alertManagementMetricImageUploadsChecksumTotalCount = alertManagementMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsChecksummedCount(final Integer alertManagementMetricImageUploadsChecksummedCount) {
        this.alertManagementMetricImageUploadsChecksummedCount = alertManagementMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsChecksumFailedCount(final Integer alertManagementMetricImageUploadsChecksumFailedCount) {
        this.alertManagementMetricImageUploadsChecksumFailedCount = alertManagementMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsSyncedCount(final Integer alertManagementMetricImageUploadsSyncedCount) {
        this.alertManagementMetricImageUploadsSyncedCount = alertManagementMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsFailedCount(final Integer alertManagementMetricImageUploadsFailedCount) {
        this.alertManagementMetricImageUploadsFailedCount = alertManagementMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsRegistryCount(final Integer alertManagementMetricImageUploadsRegistryCount) {
        this.alertManagementMetricImageUploadsRegistryCount = alertManagementMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsVerificationTotalCount(final Integer alertManagementMetricImageUploadsVerificationTotalCount) {
        this.alertManagementMetricImageUploadsVerificationTotalCount = alertManagementMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsVerifiedCount(final Integer alertManagementMetricImageUploadsVerifiedCount) {
        this.alertManagementMetricImageUploadsVerifiedCount = alertManagementMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsVerificationFailedCount(final Integer alertManagementMetricImageUploadsVerificationFailedCount) {
        this.alertManagementMetricImageUploadsVerificationFailedCount = alertManagementMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsOldestUnsyncedTime(final Integer alertManagementMetricImageUploadsOldestUnsyncedTime) {
        this.alertManagementMetricImageUploadsOldestUnsyncedTime = alertManagementMetricImageUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsSyncedInPercentage(final String alertManagementMetricImageUploadsSyncedInPercentage) {
        this.alertManagementMetricImageUploadsSyncedInPercentage = alertManagementMetricImageUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsVerifiedInPercentage(final String alertManagementMetricImageUploadsVerifiedInPercentage) {
        this.alertManagementMetricImageUploadsVerifiedInPercentage = alertManagementMetricImageUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAlert build() {
        return new GitLabGeoNodeStatusAlert(alertManagementMetricImageUploadsCount, alertManagementMetricImageUploadsChecksumTotalCount, alertManagementMetricImageUploadsChecksummedCount, alertManagementMetricImageUploadsChecksumFailedCount, alertManagementMetricImageUploadsSyncedCount, alertManagementMetricImageUploadsFailedCount, alertManagementMetricImageUploadsRegistryCount, alertManagementMetricImageUploadsVerificationTotalCount, alertManagementMetricImageUploadsVerifiedCount, alertManagementMetricImageUploadsVerificationFailedCount, alertManagementMetricImageUploadsOldestUnsyncedTime, alertManagementMetricImageUploadsSyncedInPercentage, alertManagementMetricImageUploadsVerifiedInPercentage);
    }
}
