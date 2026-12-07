package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPagesBuilder {

    private Integer pagesDeploymentsCount;
    private Integer pagesDeploymentsChecksumTotalCount;
    private Integer pagesDeploymentsChecksummedCount;
    private Integer pagesDeploymentsChecksumFailedCount;
    private Integer pagesDeploymentsSyncedCount;
    private Integer pagesDeploymentsFailedCount;
    private Integer pagesDeploymentsRegistryCount;
    private Integer pagesDeploymentsVerificationTotalCount;
    private Integer pagesDeploymentsVerifiedCount;
    private Integer pagesDeploymentsVerificationFailedCount;
    private Integer pagesDeploymentsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsCount(final Integer pagesDeploymentsCount) {
        this.pagesDeploymentsCount = pagesDeploymentsCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsChecksumTotalCount(final Integer pagesDeploymentsChecksumTotalCount) {
        this.pagesDeploymentsChecksumTotalCount = pagesDeploymentsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsChecksummedCount(final Integer pagesDeploymentsChecksummedCount) {
        this.pagesDeploymentsChecksummedCount = pagesDeploymentsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsChecksumFailedCount(final Integer pagesDeploymentsChecksumFailedCount) {
        this.pagesDeploymentsChecksumFailedCount = pagesDeploymentsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsSyncedCount(final Integer pagesDeploymentsSyncedCount) {
        this.pagesDeploymentsSyncedCount = pagesDeploymentsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsFailedCount(final Integer pagesDeploymentsFailedCount) {
        this.pagesDeploymentsFailedCount = pagesDeploymentsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsRegistryCount(final Integer pagesDeploymentsRegistryCount) {
        this.pagesDeploymentsRegistryCount = pagesDeploymentsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsVerificationTotalCount(final Integer pagesDeploymentsVerificationTotalCount) {
        this.pagesDeploymentsVerificationTotalCount = pagesDeploymentsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsVerifiedCount(final Integer pagesDeploymentsVerifiedCount) {
        this.pagesDeploymentsVerifiedCount = pagesDeploymentsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsVerificationFailedCount(final Integer pagesDeploymentsVerificationFailedCount) {
        this.pagesDeploymentsVerificationFailedCount = pagesDeploymentsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPagesBuilder pagesDeploymentsOldestUnsyncedTime(final Integer pagesDeploymentsOldestUnsyncedTime) {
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
