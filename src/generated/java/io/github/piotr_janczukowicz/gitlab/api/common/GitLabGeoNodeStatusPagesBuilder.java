package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPagesBuilder {

    private String pagesDeploymentsCount;
    private String pagesDeploymentsChecksumTotalCount;
    private String pagesDeploymentsChecksummedCount;
    private String pagesDeploymentsChecksumFailedCount;
    private String pagesDeploymentsSyncedCount;
    private String pagesDeploymentsFailedCount;
    private String pagesDeploymentsRegistryCount;
    private String pagesDeploymentsVerificationTotalCount;
    private String pagesDeploymentsVerifiedCount;
    private String pagesDeploymentsVerificationFailedCount;
    private String pagesDeploymentsOldestUnsyncedTime;
    private String pagesDeploymentsSyncedInPercentage;
    private String pagesDeploymentsVerifiedInPercentage;

    private GitLabGeoNodeStatusPagesBuilder() {}

    public static GitLabGeoNodeStatusPagesBuilder builder() {
        return new GitLabGeoNodeStatusPagesBuilder();
    }

    public static GitLabGeoNodeStatusPagesBuilder builder(final GitLabGeoNodeStatusPages from) {
        return new GitLabGeoNodeStatusPagesBuilder()
                .pagesDeploymentsCount(from.pagesDeploymentsCount())
                .pagesDeploymentsChecksumTotalCount(from.pagesDeploymentsChecksumTotalCount())
                .pagesDeploymentsChecksummedCount(from.pagesDeploymentsChecksummedCount())
                .pagesDeploymentsChecksumFailedCount(from.pagesDeploymentsChecksumFailedCount())
                .pagesDeploymentsSyncedCount(from.pagesDeploymentsSyncedCount())
                .pagesDeploymentsFailedCount(from.pagesDeploymentsFailedCount())
                .pagesDeploymentsRegistryCount(from.pagesDeploymentsRegistryCount())
                .pagesDeploymentsVerificationTotalCount(from.pagesDeploymentsVerificationTotalCount())
                .pagesDeploymentsVerifiedCount(from.pagesDeploymentsVerifiedCount())
                .pagesDeploymentsVerificationFailedCount(from.pagesDeploymentsVerificationFailedCount())
                .pagesDeploymentsOldestUnsyncedTime(from.pagesDeploymentsOldestUnsyncedTime())
                .pagesDeploymentsSyncedInPercentage(from.pagesDeploymentsSyncedInPercentage())
                .pagesDeploymentsVerifiedInPercentage(from.pagesDeploymentsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsCount(final String pagesDeploymentsCount) {
        this.pagesDeploymentsCount = pagesDeploymentsCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsChecksumTotalCount(final String pagesDeploymentsChecksumTotalCount) {
        this.pagesDeploymentsChecksumTotalCount = pagesDeploymentsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsChecksummedCount(final String pagesDeploymentsChecksummedCount) {
        this.pagesDeploymentsChecksummedCount = pagesDeploymentsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsChecksumFailedCount(final String pagesDeploymentsChecksumFailedCount) {
        this.pagesDeploymentsChecksumFailedCount = pagesDeploymentsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsSyncedCount(final String pagesDeploymentsSyncedCount) {
        this.pagesDeploymentsSyncedCount = pagesDeploymentsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsFailedCount(final String pagesDeploymentsFailedCount) {
        this.pagesDeploymentsFailedCount = pagesDeploymentsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsRegistryCount(final String pagesDeploymentsRegistryCount) {
        this.pagesDeploymentsRegistryCount = pagesDeploymentsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsVerificationTotalCount(final String pagesDeploymentsVerificationTotalCount) {
        this.pagesDeploymentsVerificationTotalCount = pagesDeploymentsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsVerifiedCount(final String pagesDeploymentsVerifiedCount) {
        this.pagesDeploymentsVerifiedCount = pagesDeploymentsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsVerificationFailedCount(final String pagesDeploymentsVerificationFailedCount) {
        this.pagesDeploymentsVerificationFailedCount = pagesDeploymentsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsOldestUnsyncedTime(final String pagesDeploymentsOldestUnsyncedTime) {
        this.pagesDeploymentsOldestUnsyncedTime = pagesDeploymentsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsSyncedInPercentage(final String pagesDeploymentsSyncedInPercentage) {
        this.pagesDeploymentsSyncedInPercentage = pagesDeploymentsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsVerifiedInPercentage(final String pagesDeploymentsVerifiedInPercentage) {
        this.pagesDeploymentsVerifiedInPercentage = pagesDeploymentsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPages build() {
        return new GitLabGeoNodeStatusPages(pagesDeploymentsCount, pagesDeploymentsChecksumTotalCount, pagesDeploymentsChecksummedCount, pagesDeploymentsChecksumFailedCount, pagesDeploymentsSyncedCount, pagesDeploymentsFailedCount, pagesDeploymentsRegistryCount, pagesDeploymentsVerificationTotalCount, pagesDeploymentsVerifiedCount, pagesDeploymentsVerificationFailedCount, pagesDeploymentsOldestUnsyncedTime, pagesDeploymentsSyncedInPercentage, pagesDeploymentsVerifiedInPercentage);
    }
}
