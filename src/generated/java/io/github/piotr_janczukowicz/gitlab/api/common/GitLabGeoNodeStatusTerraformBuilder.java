package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusTerraformBuilder {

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

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsCount(final Integer terraformStateVersionsCount) {
        this.terraformStateVersionsCount = terraformStateVersionsCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsChecksumTotalCount(final Integer terraformStateVersionsChecksumTotalCount) {
        this.terraformStateVersionsChecksumTotalCount = terraformStateVersionsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsChecksummedCount(final Integer terraformStateVersionsChecksummedCount) {
        this.terraformStateVersionsChecksummedCount = terraformStateVersionsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsChecksumFailedCount(final Integer terraformStateVersionsChecksumFailedCount) {
        this.terraformStateVersionsChecksumFailedCount = terraformStateVersionsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsSyncedCount(final Integer terraformStateVersionsSyncedCount) {
        this.terraformStateVersionsSyncedCount = terraformStateVersionsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsFailedCount(final Integer terraformStateVersionsFailedCount) {
        this.terraformStateVersionsFailedCount = terraformStateVersionsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsRegistryCount(final Integer terraformStateVersionsRegistryCount) {
        this.terraformStateVersionsRegistryCount = terraformStateVersionsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsVerificationTotalCount(final Integer terraformStateVersionsVerificationTotalCount) {
        this.terraformStateVersionsVerificationTotalCount = terraformStateVersionsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsVerifiedCount(final Integer terraformStateVersionsVerifiedCount) {
        this.terraformStateVersionsVerifiedCount = terraformStateVersionsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsVerificationFailedCount(final Integer terraformStateVersionsVerificationFailedCount) {
        this.terraformStateVersionsVerificationFailedCount = terraformStateVersionsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusTerraformBuilder terraformStateVersionsOldestUnsyncedTime(final Integer terraformStateVersionsOldestUnsyncedTime) {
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
