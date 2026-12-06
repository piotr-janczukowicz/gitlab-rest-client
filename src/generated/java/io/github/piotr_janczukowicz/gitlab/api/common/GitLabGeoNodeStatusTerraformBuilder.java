package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusTerraformBuilder {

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

    private GitLabGeoNodeStatusTerraformBuilder() {}

    public static GitLabGeoNodeStatusTerraformBuilder builder() {
        return new GitLabGeoNodeStatusTerraformBuilder();
    }

    public static GitLabGeoNodeStatusTerraformBuilder builder(final GitLabGeoNodeStatusTerraform from) {
        return new GitLabGeoNodeStatusTerraformBuilder()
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

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsCount(final String terraformStateVersionsCount) {
        this.terraformStateVersionsCount = terraformStateVersionsCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsChecksumTotalCount(final String terraformStateVersionsChecksumTotalCount) {
        this.terraformStateVersionsChecksumTotalCount = terraformStateVersionsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsChecksummedCount(final String terraformStateVersionsChecksummedCount) {
        this.terraformStateVersionsChecksummedCount = terraformStateVersionsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsChecksumFailedCount(final String terraformStateVersionsChecksumFailedCount) {
        this.terraformStateVersionsChecksumFailedCount = terraformStateVersionsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsSyncedCount(final String terraformStateVersionsSyncedCount) {
        this.terraformStateVersionsSyncedCount = terraformStateVersionsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsFailedCount(final String terraformStateVersionsFailedCount) {
        this.terraformStateVersionsFailedCount = terraformStateVersionsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsRegistryCount(final String terraformStateVersionsRegistryCount) {
        this.terraformStateVersionsRegistryCount = terraformStateVersionsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsVerificationTotalCount(final String terraformStateVersionsVerificationTotalCount) {
        this.terraformStateVersionsVerificationTotalCount = terraformStateVersionsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsVerifiedCount(final String terraformStateVersionsVerifiedCount) {
        this.terraformStateVersionsVerifiedCount = terraformStateVersionsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsVerificationFailedCount(final String terraformStateVersionsVerificationFailedCount) {
        this.terraformStateVersionsVerificationFailedCount = terraformStateVersionsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsOldestUnsyncedTime(final String terraformStateVersionsOldestUnsyncedTime) {
        this.terraformStateVersionsOldestUnsyncedTime = terraformStateVersionsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsSyncedInPercentage(final String terraformStateVersionsSyncedInPercentage) {
        this.terraformStateVersionsSyncedInPercentage = terraformStateVersionsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsVerifiedInPercentage(final String terraformStateVersionsVerifiedInPercentage) {
        this.terraformStateVersionsVerifiedInPercentage = terraformStateVersionsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusTerraform build() {
        return new GitLabGeoNodeStatusTerraform(terraformStateVersionsCount, terraformStateVersionsChecksumTotalCount, terraformStateVersionsChecksummedCount, terraformStateVersionsChecksumFailedCount, terraformStateVersionsSyncedCount, terraformStateVersionsFailedCount, terraformStateVersionsRegistryCount, terraformStateVersionsVerificationTotalCount, terraformStateVersionsVerifiedCount, terraformStateVersionsVerificationFailedCount, terraformStateVersionsOldestUnsyncedTime, terraformStateVersionsSyncedInPercentage, terraformStateVersionsVerifiedInPercentage);
    }
}
