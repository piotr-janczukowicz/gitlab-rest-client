package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAlertBuilder {

    private String alertManagementMetricImageUploadsCount;
    private String alertManagementMetricImageUploadsChecksumTotalCount;
    private String alertManagementMetricImageUploadsChecksummedCount;
    private String alertManagementMetricImageUploadsChecksumFailedCount;
    private String alertManagementMetricImageUploadsSyncedCount;
    private String alertManagementMetricImageUploadsFailedCount;
    private String alertManagementMetricImageUploadsRegistryCount;
    private String alertManagementMetricImageUploadsVerificationTotalCount;
    private String alertManagementMetricImageUploadsVerifiedCount;
    private String alertManagementMetricImageUploadsVerificationFailedCount;
    private String alertManagementMetricImageUploadsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsCount(final String alertManagementMetricImageUploadsCount) {
        this.alertManagementMetricImageUploadsCount = alertManagementMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsChecksumTotalCount(final String alertManagementMetricImageUploadsChecksumTotalCount) {
        this.alertManagementMetricImageUploadsChecksumTotalCount = alertManagementMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsChecksummedCount(final String alertManagementMetricImageUploadsChecksummedCount) {
        this.alertManagementMetricImageUploadsChecksummedCount = alertManagementMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsChecksumFailedCount(final String alertManagementMetricImageUploadsChecksumFailedCount) {
        this.alertManagementMetricImageUploadsChecksumFailedCount = alertManagementMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsSyncedCount(final String alertManagementMetricImageUploadsSyncedCount) {
        this.alertManagementMetricImageUploadsSyncedCount = alertManagementMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsFailedCount(final String alertManagementMetricImageUploadsFailedCount) {
        this.alertManagementMetricImageUploadsFailedCount = alertManagementMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsRegistryCount(final String alertManagementMetricImageUploadsRegistryCount) {
        this.alertManagementMetricImageUploadsRegistryCount = alertManagementMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsVerificationTotalCount(final String alertManagementMetricImageUploadsVerificationTotalCount) {
        this.alertManagementMetricImageUploadsVerificationTotalCount = alertManagementMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsVerifiedCount(final String alertManagementMetricImageUploadsVerifiedCount) {
        this.alertManagementMetricImageUploadsVerifiedCount = alertManagementMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsVerificationFailedCount(final String alertManagementMetricImageUploadsVerificationFailedCount) {
        this.alertManagementMetricImageUploadsVerificationFailedCount = alertManagementMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAlertBuilder alertManagementMetricImageUploadsOldestUnsyncedTime(final String alertManagementMetricImageUploadsOldestUnsyncedTime) {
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
