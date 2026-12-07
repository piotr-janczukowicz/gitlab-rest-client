package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAlertBuilder {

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

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsCount(final Integer alertManagementMetricImageUploadsCount) {
        this.alertManagementMetricImageUploadsCount = alertManagementMetricImageUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsChecksumTotalCount(final Integer alertManagementMetricImageUploadsChecksumTotalCount) {
        this.alertManagementMetricImageUploadsChecksumTotalCount = alertManagementMetricImageUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsChecksummedCount(final Integer alertManagementMetricImageUploadsChecksummedCount) {
        this.alertManagementMetricImageUploadsChecksummedCount = alertManagementMetricImageUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsChecksumFailedCount(final Integer alertManagementMetricImageUploadsChecksumFailedCount) {
        this.alertManagementMetricImageUploadsChecksumFailedCount = alertManagementMetricImageUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsSyncedCount(final Integer alertManagementMetricImageUploadsSyncedCount) {
        this.alertManagementMetricImageUploadsSyncedCount = alertManagementMetricImageUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsFailedCount(final Integer alertManagementMetricImageUploadsFailedCount) {
        this.alertManagementMetricImageUploadsFailedCount = alertManagementMetricImageUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsRegistryCount(final Integer alertManagementMetricImageUploadsRegistryCount) {
        this.alertManagementMetricImageUploadsRegistryCount = alertManagementMetricImageUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsVerificationTotalCount(final Integer alertManagementMetricImageUploadsVerificationTotalCount) {
        this.alertManagementMetricImageUploadsVerificationTotalCount = alertManagementMetricImageUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsVerifiedCount(final Integer alertManagementMetricImageUploadsVerifiedCount) {
        this.alertManagementMetricImageUploadsVerifiedCount = alertManagementMetricImageUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsVerificationFailedCount(final Integer alertManagementMetricImageUploadsVerificationFailedCount) {
        this.alertManagementMetricImageUploadsVerificationFailedCount = alertManagementMetricImageUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAlertBuilder alertManagementMetricImageUploadsOldestUnsyncedTime(final Integer alertManagementMetricImageUploadsOldestUnsyncedTime) {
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
