package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusTerraformBuilder {

    private String terraformStateVersionsCount;
    private String terraformStateVersionsChecksumTotalCount;
    private String terraformStateVersionsChecksummedCount;
    private String terraformStateVersionsChecksumFailedCount;
    private String terraformStateVersionsSyncedCount;
    private String terraformStateVersionsFailedCount;
    private String terraformStateVersionsRegistryCount;
    private String terraformStateVersionsVerificationTotalCount;
    private String terraformStateVersionsVerifiedCount;
    private String terraformStateVersionsVerificationFailedCount;
    private String terraformStateVersionsOldestUnsyncedTime;
    private String terraformStateVersionsSyncedInPercentage;
    private String terraformStateVersionsVerifiedInPercentage;

    private GitLabGeoSiteStatusTerraformBuilder() {}

    public static GitLabGeoSiteStatusTerraformBuilder builder() {
        return new GitLabGeoSiteStatusTerraformBuilder();
    }

    public static GitLabGeoSiteStatusTerraformBuilder builder(final GitLabGeoSiteStatusTerraform from) {
        return new GitLabGeoSiteStatusTerraformBuilder()
                .terraformStateVersionsCount(from.terraformStateVersionsCount())
                .terraformStateVersionsChecksumTotalCount(from.terraformStateVersionsChecksumTotalCount())
                .terraformStateVersionsChecksummedCount(from.terraformStateVersionsChecksummedCount())
                .terraformStateVersionsChecksumFailedCount(from.terraformStateVersionsChecksumFailedCount())
                .terraformStateVersionsSyncedCount(from.terraformStateVersionsSyncedCount())
                .terraformStateVersionsFailedCount(from.terraformStateVersionsFailedCount())
                .terraformStateVersionsRegistryCount(from.terraformStateVersionsRegistryCount())
                .terraformStateVersionsVerificationTotalCount(from.terraformStateVersionsVerificationTotalCount())
                .terraformStateVersionsVerifiedCount(from.terraformStateVersionsVerifiedCount())
                .terraformStateVersionsVerificationFailedCount(from.terraformStateVersionsVerificationFailedCount())
                .terraformStateVersionsOldestUnsyncedTime(from.terraformStateVersionsOldestUnsyncedTime())
                .terraformStateVersionsSyncedInPercentage(from.terraformStateVersionsSyncedInPercentage())
                .terraformStateVersionsVerifiedInPercentage(from.terraformStateVersionsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsCount(final String terraformStateVersionsCount) {
        this.terraformStateVersionsCount = terraformStateVersionsCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsChecksumTotalCount(final String terraformStateVersionsChecksumTotalCount) {
        this.terraformStateVersionsChecksumTotalCount = terraformStateVersionsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsChecksummedCount(final String terraformStateVersionsChecksummedCount) {
        this.terraformStateVersionsChecksummedCount = terraformStateVersionsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsChecksumFailedCount(final String terraformStateVersionsChecksumFailedCount) {
        this.terraformStateVersionsChecksumFailedCount = terraformStateVersionsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsSyncedCount(final String terraformStateVersionsSyncedCount) {
        this.terraformStateVersionsSyncedCount = terraformStateVersionsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsFailedCount(final String terraformStateVersionsFailedCount) {
        this.terraformStateVersionsFailedCount = terraformStateVersionsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsRegistryCount(final String terraformStateVersionsRegistryCount) {
        this.terraformStateVersionsRegistryCount = terraformStateVersionsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsVerificationTotalCount(final String terraformStateVersionsVerificationTotalCount) {
        this.terraformStateVersionsVerificationTotalCount = terraformStateVersionsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsVerifiedCount(final String terraformStateVersionsVerifiedCount) {
        this.terraformStateVersionsVerifiedCount = terraformStateVersionsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsVerificationFailedCount(final String terraformStateVersionsVerificationFailedCount) {
        this.terraformStateVersionsVerificationFailedCount = terraformStateVersionsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsOldestUnsyncedTime(final String terraformStateVersionsOldestUnsyncedTime) {
        this.terraformStateVersionsOldestUnsyncedTime = terraformStateVersionsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsSyncedInPercentage(final String terraformStateVersionsSyncedInPercentage) {
        this.terraformStateVersionsSyncedInPercentage = terraformStateVersionsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsVerifiedInPercentage(final String terraformStateVersionsVerifiedInPercentage) {
        this.terraformStateVersionsVerifiedInPercentage = terraformStateVersionsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusTerraform build() {
        return new GitLabGeoSiteStatusTerraform(terraformStateVersionsCount, terraformStateVersionsChecksumTotalCount, terraformStateVersionsChecksummedCount, terraformStateVersionsChecksumFailedCount, terraformStateVersionsSyncedCount, terraformStateVersionsFailedCount, terraformStateVersionsRegistryCount, terraformStateVersionsVerificationTotalCount, terraformStateVersionsVerifiedCount, terraformStateVersionsVerificationFailedCount, terraformStateVersionsOldestUnsyncedTime, terraformStateVersionsSyncedInPercentage, terraformStateVersionsVerifiedInPercentage);
    }
}
