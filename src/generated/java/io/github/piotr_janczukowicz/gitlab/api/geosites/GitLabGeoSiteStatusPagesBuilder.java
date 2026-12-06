package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPagesBuilder {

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

    private GitLabGeoSiteStatusPagesBuilder() {}

    public static GitLabGeoSiteStatusPagesBuilder builder() {
        return new GitLabGeoSiteStatusPagesBuilder();
    }

    public static GitLabGeoSiteStatusPagesBuilder builder(final GitLabGeoSiteStatusPages from) {
        return new GitLabGeoSiteStatusPagesBuilder()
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

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsCount(final String pagesDeploymentsCount) {
        this.pagesDeploymentsCount = pagesDeploymentsCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsChecksumTotalCount(final String pagesDeploymentsChecksumTotalCount) {
        this.pagesDeploymentsChecksumTotalCount = pagesDeploymentsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsChecksummedCount(final String pagesDeploymentsChecksummedCount) {
        this.pagesDeploymentsChecksummedCount = pagesDeploymentsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsChecksumFailedCount(final String pagesDeploymentsChecksumFailedCount) {
        this.pagesDeploymentsChecksumFailedCount = pagesDeploymentsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsSyncedCount(final String pagesDeploymentsSyncedCount) {
        this.pagesDeploymentsSyncedCount = pagesDeploymentsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsFailedCount(final String pagesDeploymentsFailedCount) {
        this.pagesDeploymentsFailedCount = pagesDeploymentsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsRegistryCount(final String pagesDeploymentsRegistryCount) {
        this.pagesDeploymentsRegistryCount = pagesDeploymentsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsVerificationTotalCount(final String pagesDeploymentsVerificationTotalCount) {
        this.pagesDeploymentsVerificationTotalCount = pagesDeploymentsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsVerifiedCount(final String pagesDeploymentsVerifiedCount) {
        this.pagesDeploymentsVerifiedCount = pagesDeploymentsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsVerificationFailedCount(final String pagesDeploymentsVerificationFailedCount) {
        this.pagesDeploymentsVerificationFailedCount = pagesDeploymentsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsOldestUnsyncedTime(final String pagesDeploymentsOldestUnsyncedTime) {
        this.pagesDeploymentsOldestUnsyncedTime = pagesDeploymentsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsSyncedInPercentage(final String pagesDeploymentsSyncedInPercentage) {
        this.pagesDeploymentsSyncedInPercentage = pagesDeploymentsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsVerifiedInPercentage(final String pagesDeploymentsVerifiedInPercentage) {
        this.pagesDeploymentsVerifiedInPercentage = pagesDeploymentsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPages build() {
        return new GitLabGeoSiteStatusPages(pagesDeploymentsCount, pagesDeploymentsChecksumTotalCount, pagesDeploymentsChecksummedCount, pagesDeploymentsChecksumFailedCount, pagesDeploymentsSyncedCount, pagesDeploymentsFailedCount, pagesDeploymentsRegistryCount, pagesDeploymentsVerificationTotalCount, pagesDeploymentsVerifiedCount, pagesDeploymentsVerificationFailedCount, pagesDeploymentsOldestUnsyncedTime, pagesDeploymentsSyncedInPercentage, pagesDeploymentsVerifiedInPercentage);
    }
}
