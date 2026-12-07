package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPagesBuilder {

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

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsCount(final Integer pagesDeploymentsCount) {
        this.pagesDeploymentsCount = pagesDeploymentsCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsChecksumTotalCount(final Integer pagesDeploymentsChecksumTotalCount) {
        this.pagesDeploymentsChecksumTotalCount = pagesDeploymentsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsChecksummedCount(final Integer pagesDeploymentsChecksummedCount) {
        this.pagesDeploymentsChecksummedCount = pagesDeploymentsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsChecksumFailedCount(final Integer pagesDeploymentsChecksumFailedCount) {
        this.pagesDeploymentsChecksumFailedCount = pagesDeploymentsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsSyncedCount(final Integer pagesDeploymentsSyncedCount) {
        this.pagesDeploymentsSyncedCount = pagesDeploymentsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsFailedCount(final Integer pagesDeploymentsFailedCount) {
        this.pagesDeploymentsFailedCount = pagesDeploymentsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsRegistryCount(final Integer pagesDeploymentsRegistryCount) {
        this.pagesDeploymentsRegistryCount = pagesDeploymentsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsVerificationTotalCount(final Integer pagesDeploymentsVerificationTotalCount) {
        this.pagesDeploymentsVerificationTotalCount = pagesDeploymentsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsVerifiedCount(final Integer pagesDeploymentsVerifiedCount) {
        this.pagesDeploymentsVerifiedCount = pagesDeploymentsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsVerificationFailedCount(final Integer pagesDeploymentsVerificationFailedCount) {
        this.pagesDeploymentsVerificationFailedCount = pagesDeploymentsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPagesBuilder pagesDeploymentsOldestUnsyncedTime(final Integer pagesDeploymentsOldestUnsyncedTime) {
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
