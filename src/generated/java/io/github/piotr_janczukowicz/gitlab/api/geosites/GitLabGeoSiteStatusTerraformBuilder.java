package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusTerraformBuilder {

    private Integer terraformStateVersionsCount;
    private Integer terraformStateVersionsChecksumTotalCount;
    private Integer terraformStateVersionsChecksummedCount;
    private Integer terraformStateVersionsChecksumFailedCount;
    private Integer terraformStateVersionsSyncedCount;
    private Integer terraformStateVersionsFailedCount;
    private Integer terraformStateVersionsRegistryCount;
    private Integer terraformStateVersionsVerificationTotalCount;
    private Integer terraformStateVersionsVerifiedCount;
    private Integer terraformStateVersionsVerificationFailedCount;
    private Integer terraformStateVersionsOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsCount(final Integer terraformStateVersionsCount) {
        this.terraformStateVersionsCount = terraformStateVersionsCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsChecksumTotalCount(final Integer terraformStateVersionsChecksumTotalCount) {
        this.terraformStateVersionsChecksumTotalCount = terraformStateVersionsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsChecksummedCount(final Integer terraformStateVersionsChecksummedCount) {
        this.terraformStateVersionsChecksummedCount = terraformStateVersionsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsChecksumFailedCount(final Integer terraformStateVersionsChecksumFailedCount) {
        this.terraformStateVersionsChecksumFailedCount = terraformStateVersionsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsSyncedCount(final Integer terraformStateVersionsSyncedCount) {
        this.terraformStateVersionsSyncedCount = terraformStateVersionsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsFailedCount(final Integer terraformStateVersionsFailedCount) {
        this.terraformStateVersionsFailedCount = terraformStateVersionsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsRegistryCount(final Integer terraformStateVersionsRegistryCount) {
        this.terraformStateVersionsRegistryCount = terraformStateVersionsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsVerificationTotalCount(final Integer terraformStateVersionsVerificationTotalCount) {
        this.terraformStateVersionsVerificationTotalCount = terraformStateVersionsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsVerifiedCount(final Integer terraformStateVersionsVerifiedCount) {
        this.terraformStateVersionsVerifiedCount = terraformStateVersionsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsVerificationFailedCount(final Integer terraformStateVersionsVerificationFailedCount) {
        this.terraformStateVersionsVerificationFailedCount = terraformStateVersionsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusTerraformBuilder terraformStateVersionsOldestUnsyncedTime(final Integer terraformStateVersionsOldestUnsyncedTime) {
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
