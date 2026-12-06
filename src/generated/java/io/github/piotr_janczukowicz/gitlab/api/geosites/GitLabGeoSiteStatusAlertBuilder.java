package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAlertBuilder {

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

    private GitLabGeoSiteStatusAlertBuilder() {}

    public static GitLabGeoSiteStatusAlertBuilder builder() {
        return new GitLabGeoSiteStatusAlertBuilder();
    }

    public static GitLabGeoSiteStatusAlertBuilder builder(final GitLabGeoSiteStatusAlert from) {
        return new GitLabGeoSiteStatusAlertBuilder()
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

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsCount(final String alertManagementMetricImageUploadsCount) {
        this.alertManagementMetricImageUploadsCount = alertManagementMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsChecksumTotalCount(final String alertManagementMetricImageUploadsChecksumTotalCount) {
        this.alertManagementMetricImageUploadsChecksumTotalCount = alertManagementMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsChecksummedCount(final String alertManagementMetricImageUploadsChecksummedCount) {
        this.alertManagementMetricImageUploadsChecksummedCount = alertManagementMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsChecksumFailedCount(final String alertManagementMetricImageUploadsChecksumFailedCount) {
        this.alertManagementMetricImageUploadsChecksumFailedCount = alertManagementMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsSyncedCount(final String alertManagementMetricImageUploadsSyncedCount) {
        this.alertManagementMetricImageUploadsSyncedCount = alertManagementMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsFailedCount(final String alertManagementMetricImageUploadsFailedCount) {
        this.alertManagementMetricImageUploadsFailedCount = alertManagementMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsRegistryCount(final String alertManagementMetricImageUploadsRegistryCount) {
        this.alertManagementMetricImageUploadsRegistryCount = alertManagementMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsVerificationTotalCount(final String alertManagementMetricImageUploadsVerificationTotalCount) {
        this.alertManagementMetricImageUploadsVerificationTotalCount = alertManagementMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsVerifiedCount(final String alertManagementMetricImageUploadsVerifiedCount) {
        this.alertManagementMetricImageUploadsVerifiedCount = alertManagementMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsVerificationFailedCount(final String alertManagementMetricImageUploadsVerificationFailedCount) {
        this.alertManagementMetricImageUploadsVerificationFailedCount = alertManagementMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsOldestUnsyncedTime(final String alertManagementMetricImageUploadsOldestUnsyncedTime) {
        this.alertManagementMetricImageUploadsOldestUnsyncedTime = alertManagementMetricImageUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsSyncedInPercentage(final String alertManagementMetricImageUploadsSyncedInPercentage) {
        this.alertManagementMetricImageUploadsSyncedInPercentage = alertManagementMetricImageUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsVerifiedInPercentage(final String alertManagementMetricImageUploadsVerifiedInPercentage) {
        this.alertManagementMetricImageUploadsVerifiedInPercentage = alertManagementMetricImageUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAlert build() {
        return new GitLabGeoSiteStatusAlert(alertManagementMetricImageUploadsCount, alertManagementMetricImageUploadsChecksumTotalCount, alertManagementMetricImageUploadsChecksummedCount, alertManagementMetricImageUploadsChecksumFailedCount, alertManagementMetricImageUploadsSyncedCount, alertManagementMetricImageUploadsFailedCount, alertManagementMetricImageUploadsRegistryCount, alertManagementMetricImageUploadsVerificationTotalCount, alertManagementMetricImageUploadsVerifiedCount, alertManagementMetricImageUploadsVerificationFailedCount, alertManagementMetricImageUploadsOldestUnsyncedTime, alertManagementMetricImageUploadsSyncedInPercentage, alertManagementMetricImageUploadsVerifiedInPercentage);
    }
}
