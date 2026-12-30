package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoCreateStatusDataStatusBuilder {

    private Boolean logicalReplicationEnabled;
    private Integer logicalReplicationSubscriptionsCount;
    private Integer logicalReplicationSubscriptionsDownCount;
    private Integer logicalReplicationSubscriptionsDisabledCount;
    private Integer logicalReplicationSubscriptionErrorsCount;
    private Integer logicalReplicationRelationsNotReadyCount;
    private Integer projectsCount;
    private Boolean containerRepositoriesReplicationEnabled;
    private Integer lfsObjectsCount;
    private Integer lfsObjectsChecksumTotalCount;
    private Integer lfsObjectsChecksummedCount;
    private Integer lfsObjectsChecksumFailedCount;
    private Integer lfsObjectsSyncedCount;
    private Integer lfsObjectsFailedCount;
    private Integer lfsObjectsRegistryCount;
    private Integer lfsObjectsVerificationTotalCount;
    private Integer lfsObjectsVerifiedCount;
    private Integer lfsObjectsVerificationFailedCount;
    private Integer mergeRequestDiffsCount;
    private Integer mergeRequestDiffsChecksumTotalCount;
    private Integer mergeRequestDiffsChecksummedCount;
    private Integer mergeRequestDiffsChecksumFailedCount;
    private Integer mergeRequestDiffsSyncedCount;
    private Integer mergeRequestDiffsFailedCount;
    private Integer mergeRequestDiffsRegistryCount;
    private Integer mergeRequestDiffsVerificationTotalCount;
    private Integer mergeRequestDiffsVerifiedCount;
    private Integer mergeRequestDiffsVerificationFailedCount;
    private Integer packageFilesCount;
    private Integer packageFilesChecksumTotalCount;
    private Integer packageFilesChecksummedCount;
    private Integer packageFilesChecksumFailedCount;
    private Integer packageFilesSyncedCount;
    private Integer packageFilesFailedCount;
    private Integer packageFilesRegistryCount;
    private Integer packageFilesVerificationTotalCount;
    private Integer packageFilesVerifiedCount;
    private Integer packageFilesVerificationFailedCount;
    private Integer packagesNugetSymbolsCount;
    private Integer packagesNugetSymbolsChecksumTotalCount;
    private Integer packagesNugetSymbolsChecksummedCount;
    private Integer packagesNugetSymbolsChecksumFailedCount;
    private Integer packagesNugetSymbolsSyncedCount;
    private Integer packagesNugetSymbolsFailedCount;
    private Integer packagesNugetSymbolsRegistryCount;
    private Integer packagesNugetSymbolsVerificationTotalCount;
    private Integer packagesNugetSymbolsVerifiedCount;
    private Integer packagesNugetSymbolsVerificationFailedCount;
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
    private Integer snippetRepositoriesCount;
    private Integer snippetRepositoriesChecksumTotalCount;
    private Integer snippetRepositoriesChecksummedCount;
    private Integer snippetRepositoriesChecksumFailedCount;
    private Integer snippetRepositoriesSyncedCount;
    private Integer snippetRepositoriesFailedCount;
    private Integer snippetRepositoriesRegistryCount;
    private Integer snippetRepositoriesVerificationTotalCount;
    private Integer snippetRepositoriesVerifiedCount;
    private Integer snippetRepositoriesVerificationFailedCount;
    private Integer groupWikiRepositoriesCount;
    private Integer groupWikiRepositoriesChecksumTotalCount;
    private Integer groupWikiRepositoriesChecksummedCount;
    private Integer groupWikiRepositoriesChecksumFailedCount;
    private Integer groupWikiRepositoriesSyncedCount;
    private Integer groupWikiRepositoriesFailedCount;
    private Integer groupWikiRepositoriesRegistryCount;
    private Integer groupWikiRepositoriesVerificationTotalCount;
    private Integer groupWikiRepositoriesVerifiedCount;
    private Integer groupWikiRepositoriesVerificationFailedCount;
    private Integer pipelineArtifactsCount;
    private Integer pipelineArtifactsChecksumTotalCount;
    private Integer pipelineArtifactsChecksummedCount;
    private Integer pipelineArtifactsChecksumFailedCount;
    private Integer pipelineArtifactsSyncedCount;
    private Integer pipelineArtifactsFailedCount;
    private Integer pipelineArtifactsRegistryCount;
    private Integer pipelineArtifactsVerificationTotalCount;
    private Integer pipelineArtifactsVerifiedCount;
    private Integer pipelineArtifactsVerificationFailedCount;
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
    private Integer uploadsCount;
    private Integer uploadsChecksumTotalCount;
    private Integer uploadsChecksummedCount;
    private Integer uploadsChecksumFailedCount;
    private Integer uploadsSyncedCount;
    private Integer uploadsFailedCount;
    private Integer uploadsRegistryCount;
    private Integer uploadsVerificationTotalCount;
    private Integer uploadsVerifiedCount;
    private Integer uploadsVerificationFailedCount;
    private Integer jobArtifactsCount;
    private Integer jobArtifactsChecksumTotalCount;
    private Integer jobArtifactsChecksummedCount;
    private Integer jobArtifactsChecksumFailedCount;
    private Integer jobArtifactsSyncedCount;
    private Integer jobArtifactsFailedCount;
    private Integer jobArtifactsRegistryCount;
    private Integer jobArtifactsVerificationTotalCount;
    private Integer jobArtifactsVerifiedCount;
    private Integer jobArtifactsVerificationFailedCount;
    private Integer ciSecureFilesCount;
    private Integer ciSecureFilesChecksumTotalCount;
    private Integer ciSecureFilesChecksummedCount;
    private Integer ciSecureFilesChecksumFailedCount;
    private Integer ciSecureFilesSyncedCount;
    private Integer ciSecureFilesFailedCount;
    private Integer ciSecureFilesRegistryCount;
    private Integer ciSecureFilesVerificationTotalCount;
    private Integer ciSecureFilesVerifiedCount;
    private Integer ciSecureFilesVerificationFailedCount;
    private Integer containerRepositoriesCount;
    private Integer containerRepositoriesChecksumTotalCount;
    private Integer containerRepositoriesChecksummedCount;
    private Integer containerRepositoriesChecksumFailedCount;
    private Integer containerRepositoriesSyncedCount;
    private Integer containerRepositoriesFailedCount;
    private Integer containerRepositoriesRegistryCount;
    private Integer containerRepositoriesVerificationTotalCount;
    private Integer containerRepositoriesVerifiedCount;
    private Integer containerRepositoriesVerificationFailedCount;
    private Integer gitFetchEventCountWeekly;
    private Integer gitPushEventCountWeekly;
    private Integer proxyRemoteRequestsEventCountWeekly;
    private Integer proxyLocalRequestsEventCountWeekly;

    private GitLabGeoCreateStatusDataStatusBuilder() {}

    public static GitLabGeoCreateStatusDataStatusBuilder builder() {
        return new GitLabGeoCreateStatusDataStatusBuilder();
    }

    public static GitLabGeoCreateStatusDataStatusBuilder builder(final GitLabGeoCreateStatusDataStatus from) {
        return new GitLabGeoCreateStatusDataStatusBuilder()
                .logicalReplicationEnabled(from.logicalReplicationEnabled())
                .logicalReplicationSubscriptionsCount(from.logicalReplicationSubscriptionsCount())
                .logicalReplicationSubscriptionsDownCount(from.logicalReplicationSubscriptionsDownCount())
                .logicalReplicationSubscriptionsDisabledCount(from.logicalReplicationSubscriptionsDisabledCount())
                .logicalReplicationSubscriptionErrorsCount(from.logicalReplicationSubscriptionErrorsCount())
                .logicalReplicationRelationsNotReadyCount(from.logicalReplicationRelationsNotReadyCount())
                .projectsCount(from.projectsCount())
                .containerRepositoriesReplicationEnabled(from.containerRepositoriesReplicationEnabled())
                .lfsObjectsCount(from.lfsObjectsCount())
                .lfsObjectsChecksumTotalCount(from.lfsObjectsChecksumTotalCount())
                .lfsObjectsChecksummedCount(from.lfsObjectsChecksummedCount())
                .lfsObjectsChecksumFailedCount(from.lfsObjectsChecksumFailedCount())
                .lfsObjectsSyncedCount(from.lfsObjectsSyncedCount())
                .lfsObjectsFailedCount(from.lfsObjectsFailedCount())
                .lfsObjectsRegistryCount(from.lfsObjectsRegistryCount())
                .lfsObjectsVerificationTotalCount(from.lfsObjectsVerificationTotalCount())
                .lfsObjectsVerifiedCount(from.lfsObjectsVerifiedCount())
                .lfsObjectsVerificationFailedCount(from.lfsObjectsVerificationFailedCount())
                .mergeRequestDiffsCount(from.mergeRequestDiffsCount())
                .mergeRequestDiffsChecksumTotalCount(from.mergeRequestDiffsChecksumTotalCount())
                .mergeRequestDiffsChecksummedCount(from.mergeRequestDiffsChecksummedCount())
                .mergeRequestDiffsChecksumFailedCount(from.mergeRequestDiffsChecksumFailedCount())
                .mergeRequestDiffsSyncedCount(from.mergeRequestDiffsSyncedCount())
                .mergeRequestDiffsFailedCount(from.mergeRequestDiffsFailedCount())
                .mergeRequestDiffsRegistryCount(from.mergeRequestDiffsRegistryCount())
                .mergeRequestDiffsVerificationTotalCount(from.mergeRequestDiffsVerificationTotalCount())
                .mergeRequestDiffsVerifiedCount(from.mergeRequestDiffsVerifiedCount())
                .mergeRequestDiffsVerificationFailedCount(from.mergeRequestDiffsVerificationFailedCount())
                .packageFilesCount(from.packageFilesCount())
                .packageFilesChecksumTotalCount(from.packageFilesChecksumTotalCount())
                .packageFilesChecksummedCount(from.packageFilesChecksummedCount())
                .packageFilesChecksumFailedCount(from.packageFilesChecksumFailedCount())
                .packageFilesSyncedCount(from.packageFilesSyncedCount())
                .packageFilesFailedCount(from.packageFilesFailedCount())
                .packageFilesRegistryCount(from.packageFilesRegistryCount())
                .packageFilesVerificationTotalCount(from.packageFilesVerificationTotalCount())
                .packageFilesVerifiedCount(from.packageFilesVerifiedCount())
                .packageFilesVerificationFailedCount(from.packageFilesVerificationFailedCount())
                .packagesNugetSymbolsCount(from.packagesNugetSymbolsCount())
                .packagesNugetSymbolsChecksumTotalCount(from.packagesNugetSymbolsChecksumTotalCount())
                .packagesNugetSymbolsChecksummedCount(from.packagesNugetSymbolsChecksummedCount())
                .packagesNugetSymbolsChecksumFailedCount(from.packagesNugetSymbolsChecksumFailedCount())
                .packagesNugetSymbolsSyncedCount(from.packagesNugetSymbolsSyncedCount())
                .packagesNugetSymbolsFailedCount(from.packagesNugetSymbolsFailedCount())
                .packagesNugetSymbolsRegistryCount(from.packagesNugetSymbolsRegistryCount())
                .packagesNugetSymbolsVerificationTotalCount(from.packagesNugetSymbolsVerificationTotalCount())
                .packagesNugetSymbolsVerifiedCount(from.packagesNugetSymbolsVerifiedCount())
                .packagesNugetSymbolsVerificationFailedCount(from.packagesNugetSymbolsVerificationFailedCount())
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
                .snippetRepositoriesCount(from.snippetRepositoriesCount())
                .snippetRepositoriesChecksumTotalCount(from.snippetRepositoriesChecksumTotalCount())
                .snippetRepositoriesChecksummedCount(from.snippetRepositoriesChecksummedCount())
                .snippetRepositoriesChecksumFailedCount(from.snippetRepositoriesChecksumFailedCount())
                .snippetRepositoriesSyncedCount(from.snippetRepositoriesSyncedCount())
                .snippetRepositoriesFailedCount(from.snippetRepositoriesFailedCount())
                .snippetRepositoriesRegistryCount(from.snippetRepositoriesRegistryCount())
                .snippetRepositoriesVerificationTotalCount(from.snippetRepositoriesVerificationTotalCount())
                .snippetRepositoriesVerifiedCount(from.snippetRepositoriesVerifiedCount())
                .snippetRepositoriesVerificationFailedCount(from.snippetRepositoriesVerificationFailedCount())
                .groupWikiRepositoriesCount(from.groupWikiRepositoriesCount())
                .groupWikiRepositoriesChecksumTotalCount(from.groupWikiRepositoriesChecksumTotalCount())
                .groupWikiRepositoriesChecksummedCount(from.groupWikiRepositoriesChecksummedCount())
                .groupWikiRepositoriesChecksumFailedCount(from.groupWikiRepositoriesChecksumFailedCount())
                .groupWikiRepositoriesSyncedCount(from.groupWikiRepositoriesSyncedCount())
                .groupWikiRepositoriesFailedCount(from.groupWikiRepositoriesFailedCount())
                .groupWikiRepositoriesRegistryCount(from.groupWikiRepositoriesRegistryCount())
                .groupWikiRepositoriesVerificationTotalCount(from.groupWikiRepositoriesVerificationTotalCount())
                .groupWikiRepositoriesVerifiedCount(from.groupWikiRepositoriesVerifiedCount())
                .groupWikiRepositoriesVerificationFailedCount(from.groupWikiRepositoriesVerificationFailedCount())
                .pipelineArtifactsCount(from.pipelineArtifactsCount())
                .pipelineArtifactsChecksumTotalCount(from.pipelineArtifactsChecksumTotalCount())
                .pipelineArtifactsChecksummedCount(from.pipelineArtifactsChecksummedCount())
                .pipelineArtifactsChecksumFailedCount(from.pipelineArtifactsChecksumFailedCount())
                .pipelineArtifactsSyncedCount(from.pipelineArtifactsSyncedCount())
                .pipelineArtifactsFailedCount(from.pipelineArtifactsFailedCount())
                .pipelineArtifactsRegistryCount(from.pipelineArtifactsRegistryCount())
                .pipelineArtifactsVerificationTotalCount(from.pipelineArtifactsVerificationTotalCount())
                .pipelineArtifactsVerifiedCount(from.pipelineArtifactsVerifiedCount())
                .pipelineArtifactsVerificationFailedCount(from.pipelineArtifactsVerificationFailedCount())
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
                .uploadsCount(from.uploadsCount())
                .uploadsChecksumTotalCount(from.uploadsChecksumTotalCount())
                .uploadsChecksummedCount(from.uploadsChecksummedCount())
                .uploadsChecksumFailedCount(from.uploadsChecksumFailedCount())
                .uploadsSyncedCount(from.uploadsSyncedCount())
                .uploadsFailedCount(from.uploadsFailedCount())
                .uploadsRegistryCount(from.uploadsRegistryCount())
                .uploadsVerificationTotalCount(from.uploadsVerificationTotalCount())
                .uploadsVerifiedCount(from.uploadsVerifiedCount())
                .uploadsVerificationFailedCount(from.uploadsVerificationFailedCount())
                .jobArtifactsCount(from.jobArtifactsCount())
                .jobArtifactsChecksumTotalCount(from.jobArtifactsChecksumTotalCount())
                .jobArtifactsChecksummedCount(from.jobArtifactsChecksummedCount())
                .jobArtifactsChecksumFailedCount(from.jobArtifactsChecksumFailedCount())
                .jobArtifactsSyncedCount(from.jobArtifactsSyncedCount())
                .jobArtifactsFailedCount(from.jobArtifactsFailedCount())
                .jobArtifactsRegistryCount(from.jobArtifactsRegistryCount())
                .jobArtifactsVerificationTotalCount(from.jobArtifactsVerificationTotalCount())
                .jobArtifactsVerifiedCount(from.jobArtifactsVerifiedCount())
                .jobArtifactsVerificationFailedCount(from.jobArtifactsVerificationFailedCount())
                .ciSecureFilesCount(from.ciSecureFilesCount())
                .ciSecureFilesChecksumTotalCount(from.ciSecureFilesChecksumTotalCount())
                .ciSecureFilesChecksummedCount(from.ciSecureFilesChecksummedCount())
                .ciSecureFilesChecksumFailedCount(from.ciSecureFilesChecksumFailedCount())
                .ciSecureFilesSyncedCount(from.ciSecureFilesSyncedCount())
                .ciSecureFilesFailedCount(from.ciSecureFilesFailedCount())
                .ciSecureFilesRegistryCount(from.ciSecureFilesRegistryCount())
                .ciSecureFilesVerificationTotalCount(from.ciSecureFilesVerificationTotalCount())
                .ciSecureFilesVerifiedCount(from.ciSecureFilesVerifiedCount())
                .ciSecureFilesVerificationFailedCount(from.ciSecureFilesVerificationFailedCount())
                .containerRepositoriesCount(from.containerRepositoriesCount())
                .containerRepositoriesChecksumTotalCount(from.containerRepositoriesChecksumTotalCount())
                .containerRepositoriesChecksummedCount(from.containerRepositoriesChecksummedCount())
                .containerRepositoriesChecksumFailedCount(from.containerRepositoriesChecksumFailedCount())
                .containerRepositoriesSyncedCount(from.containerRepositoriesSyncedCount())
                .containerRepositoriesFailedCount(from.containerRepositoriesFailedCount())
                .containerRepositoriesRegistryCount(from.containerRepositoriesRegistryCount())
                .containerRepositoriesVerificationTotalCount(from.containerRepositoriesVerificationTotalCount())
                .containerRepositoriesVerifiedCount(from.containerRepositoriesVerifiedCount())
                .containerRepositoriesVerificationFailedCount(from.containerRepositoriesVerificationFailedCount())
                .gitFetchEventCountWeekly(from.gitFetchEventCountWeekly())
                .gitPushEventCountWeekly(from.gitPushEventCountWeekly())
                .proxyRemoteRequestsEventCountWeekly(from.proxyRemoteRequestsEventCountWeekly())
                .proxyLocalRequestsEventCountWeekly(from.proxyLocalRequestsEventCountWeekly());
    }

    public GitLabGeoCreateStatusDataStatusBuilder logicalReplicationEnabled(final Boolean logicalReplicationEnabled) {
        this.logicalReplicationEnabled = logicalReplicationEnabled;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder logicalReplicationSubscriptionsCount(final Integer logicalReplicationSubscriptionsCount) {
        this.logicalReplicationSubscriptionsCount = logicalReplicationSubscriptionsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder logicalReplicationSubscriptionsDownCount(final Integer logicalReplicationSubscriptionsDownCount) {
        this.logicalReplicationSubscriptionsDownCount = logicalReplicationSubscriptionsDownCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder logicalReplicationSubscriptionsDisabledCount(final Integer logicalReplicationSubscriptionsDisabledCount) {
        this.logicalReplicationSubscriptionsDisabledCount = logicalReplicationSubscriptionsDisabledCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder logicalReplicationSubscriptionErrorsCount(final Integer logicalReplicationSubscriptionErrorsCount) {
        this.logicalReplicationSubscriptionErrorsCount = logicalReplicationSubscriptionErrorsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder logicalReplicationRelationsNotReadyCount(final Integer logicalReplicationRelationsNotReadyCount) {
        this.logicalReplicationRelationsNotReadyCount = logicalReplicationRelationsNotReadyCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder projectsCount(final Integer projectsCount) {
        this.projectsCount = projectsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesReplicationEnabled(final Boolean containerRepositoriesReplicationEnabled) {
        this.containerRepositoriesReplicationEnabled = containerRepositoriesReplicationEnabled;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsCount(final Integer lfsObjectsCount) {
        this.lfsObjectsCount = lfsObjectsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsChecksumTotalCount(final Integer lfsObjectsChecksumTotalCount) {
        this.lfsObjectsChecksumTotalCount = lfsObjectsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsChecksummedCount(final Integer lfsObjectsChecksummedCount) {
        this.lfsObjectsChecksummedCount = lfsObjectsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsChecksumFailedCount(final Integer lfsObjectsChecksumFailedCount) {
        this.lfsObjectsChecksumFailedCount = lfsObjectsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsSyncedCount(final Integer lfsObjectsSyncedCount) {
        this.lfsObjectsSyncedCount = lfsObjectsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsFailedCount(final Integer lfsObjectsFailedCount) {
        this.lfsObjectsFailedCount = lfsObjectsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsRegistryCount(final Integer lfsObjectsRegistryCount) {
        this.lfsObjectsRegistryCount = lfsObjectsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsVerificationTotalCount(final Integer lfsObjectsVerificationTotalCount) {
        this.lfsObjectsVerificationTotalCount = lfsObjectsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsVerifiedCount(final Integer lfsObjectsVerifiedCount) {
        this.lfsObjectsVerifiedCount = lfsObjectsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder lfsObjectsVerificationFailedCount(final Integer lfsObjectsVerificationFailedCount) {
        this.lfsObjectsVerificationFailedCount = lfsObjectsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsCount(final Integer mergeRequestDiffsCount) {
        this.mergeRequestDiffsCount = mergeRequestDiffsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsChecksumTotalCount(final Integer mergeRequestDiffsChecksumTotalCount) {
        this.mergeRequestDiffsChecksumTotalCount = mergeRequestDiffsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsChecksummedCount(final Integer mergeRequestDiffsChecksummedCount) {
        this.mergeRequestDiffsChecksummedCount = mergeRequestDiffsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsChecksumFailedCount(final Integer mergeRequestDiffsChecksumFailedCount) {
        this.mergeRequestDiffsChecksumFailedCount = mergeRequestDiffsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsSyncedCount(final Integer mergeRequestDiffsSyncedCount) {
        this.mergeRequestDiffsSyncedCount = mergeRequestDiffsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsFailedCount(final Integer mergeRequestDiffsFailedCount) {
        this.mergeRequestDiffsFailedCount = mergeRequestDiffsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsRegistryCount(final Integer mergeRequestDiffsRegistryCount) {
        this.mergeRequestDiffsRegistryCount = mergeRequestDiffsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsVerificationTotalCount(final Integer mergeRequestDiffsVerificationTotalCount) {
        this.mergeRequestDiffsVerificationTotalCount = mergeRequestDiffsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsVerifiedCount(final Integer mergeRequestDiffsVerifiedCount) {
        this.mergeRequestDiffsVerifiedCount = mergeRequestDiffsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder mergeRequestDiffsVerificationFailedCount(final Integer mergeRequestDiffsVerificationFailedCount) {
        this.mergeRequestDiffsVerificationFailedCount = mergeRequestDiffsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesCount(final Integer packageFilesCount) {
        this.packageFilesCount = packageFilesCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesChecksumTotalCount(final Integer packageFilesChecksumTotalCount) {
        this.packageFilesChecksumTotalCount = packageFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesChecksummedCount(final Integer packageFilesChecksummedCount) {
        this.packageFilesChecksummedCount = packageFilesChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesChecksumFailedCount(final Integer packageFilesChecksumFailedCount) {
        this.packageFilesChecksumFailedCount = packageFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesSyncedCount(final Integer packageFilesSyncedCount) {
        this.packageFilesSyncedCount = packageFilesSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesFailedCount(final Integer packageFilesFailedCount) {
        this.packageFilesFailedCount = packageFilesFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesRegistryCount(final Integer packageFilesRegistryCount) {
        this.packageFilesRegistryCount = packageFilesRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesVerificationTotalCount(final Integer packageFilesVerificationTotalCount) {
        this.packageFilesVerificationTotalCount = packageFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesVerifiedCount(final Integer packageFilesVerifiedCount) {
        this.packageFilesVerifiedCount = packageFilesVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packageFilesVerificationFailedCount(final Integer packageFilesVerificationFailedCount) {
        this.packageFilesVerificationFailedCount = packageFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsCount(final Integer packagesNugetSymbolsCount) {
        this.packagesNugetSymbolsCount = packagesNugetSymbolsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsChecksumTotalCount(final Integer packagesNugetSymbolsChecksumTotalCount) {
        this.packagesNugetSymbolsChecksumTotalCount = packagesNugetSymbolsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsChecksummedCount(final Integer packagesNugetSymbolsChecksummedCount) {
        this.packagesNugetSymbolsChecksummedCount = packagesNugetSymbolsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsChecksumFailedCount(final Integer packagesNugetSymbolsChecksumFailedCount) {
        this.packagesNugetSymbolsChecksumFailedCount = packagesNugetSymbolsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsSyncedCount(final Integer packagesNugetSymbolsSyncedCount) {
        this.packagesNugetSymbolsSyncedCount = packagesNugetSymbolsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsFailedCount(final Integer packagesNugetSymbolsFailedCount) {
        this.packagesNugetSymbolsFailedCount = packagesNugetSymbolsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsRegistryCount(final Integer packagesNugetSymbolsRegistryCount) {
        this.packagesNugetSymbolsRegistryCount = packagesNugetSymbolsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsVerificationTotalCount(final Integer packagesNugetSymbolsVerificationTotalCount) {
        this.packagesNugetSymbolsVerificationTotalCount = packagesNugetSymbolsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsVerifiedCount(final Integer packagesNugetSymbolsVerifiedCount) {
        this.packagesNugetSymbolsVerifiedCount = packagesNugetSymbolsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder packagesNugetSymbolsVerificationFailedCount(final Integer packagesNugetSymbolsVerificationFailedCount) {
        this.packagesNugetSymbolsVerificationFailedCount = packagesNugetSymbolsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsCount(final Integer terraformStateVersionsCount) {
        this.terraformStateVersionsCount = terraformStateVersionsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsChecksumTotalCount(final Integer terraformStateVersionsChecksumTotalCount) {
        this.terraformStateVersionsChecksumTotalCount = terraformStateVersionsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsChecksummedCount(final Integer terraformStateVersionsChecksummedCount) {
        this.terraformStateVersionsChecksummedCount = terraformStateVersionsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsChecksumFailedCount(final Integer terraformStateVersionsChecksumFailedCount) {
        this.terraformStateVersionsChecksumFailedCount = terraformStateVersionsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsSyncedCount(final Integer terraformStateVersionsSyncedCount) {
        this.terraformStateVersionsSyncedCount = terraformStateVersionsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsFailedCount(final Integer terraformStateVersionsFailedCount) {
        this.terraformStateVersionsFailedCount = terraformStateVersionsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsRegistryCount(final Integer terraformStateVersionsRegistryCount) {
        this.terraformStateVersionsRegistryCount = terraformStateVersionsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsVerificationTotalCount(final Integer terraformStateVersionsVerificationTotalCount) {
        this.terraformStateVersionsVerificationTotalCount = terraformStateVersionsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsVerifiedCount(final Integer terraformStateVersionsVerifiedCount) {
        this.terraformStateVersionsVerifiedCount = terraformStateVersionsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder terraformStateVersionsVerificationFailedCount(final Integer terraformStateVersionsVerificationFailedCount) {
        this.terraformStateVersionsVerificationFailedCount = terraformStateVersionsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesCount(final Integer snippetRepositoriesCount) {
        this.snippetRepositoriesCount = snippetRepositoriesCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesChecksumTotalCount(final Integer snippetRepositoriesChecksumTotalCount) {
        this.snippetRepositoriesChecksumTotalCount = snippetRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesChecksummedCount(final Integer snippetRepositoriesChecksummedCount) {
        this.snippetRepositoriesChecksummedCount = snippetRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesChecksumFailedCount(final Integer snippetRepositoriesChecksumFailedCount) {
        this.snippetRepositoriesChecksumFailedCount = snippetRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesSyncedCount(final Integer snippetRepositoriesSyncedCount) {
        this.snippetRepositoriesSyncedCount = snippetRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesFailedCount(final Integer snippetRepositoriesFailedCount) {
        this.snippetRepositoriesFailedCount = snippetRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesRegistryCount(final Integer snippetRepositoriesRegistryCount) {
        this.snippetRepositoriesRegistryCount = snippetRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesVerificationTotalCount(final Integer snippetRepositoriesVerificationTotalCount) {
        this.snippetRepositoriesVerificationTotalCount = snippetRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesVerifiedCount(final Integer snippetRepositoriesVerifiedCount) {
        this.snippetRepositoriesVerifiedCount = snippetRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder snippetRepositoriesVerificationFailedCount(final Integer snippetRepositoriesVerificationFailedCount) {
        this.snippetRepositoriesVerificationFailedCount = snippetRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesCount(final Integer groupWikiRepositoriesCount) {
        this.groupWikiRepositoriesCount = groupWikiRepositoriesCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesChecksumTotalCount(final Integer groupWikiRepositoriesChecksumTotalCount) {
        this.groupWikiRepositoriesChecksumTotalCount = groupWikiRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesChecksummedCount(final Integer groupWikiRepositoriesChecksummedCount) {
        this.groupWikiRepositoriesChecksummedCount = groupWikiRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesChecksumFailedCount(final Integer groupWikiRepositoriesChecksumFailedCount) {
        this.groupWikiRepositoriesChecksumFailedCount = groupWikiRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesSyncedCount(final Integer groupWikiRepositoriesSyncedCount) {
        this.groupWikiRepositoriesSyncedCount = groupWikiRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesFailedCount(final Integer groupWikiRepositoriesFailedCount) {
        this.groupWikiRepositoriesFailedCount = groupWikiRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesRegistryCount(final Integer groupWikiRepositoriesRegistryCount) {
        this.groupWikiRepositoriesRegistryCount = groupWikiRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesVerificationTotalCount(final Integer groupWikiRepositoriesVerificationTotalCount) {
        this.groupWikiRepositoriesVerificationTotalCount = groupWikiRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesVerifiedCount(final Integer groupWikiRepositoriesVerifiedCount) {
        this.groupWikiRepositoriesVerifiedCount = groupWikiRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder groupWikiRepositoriesVerificationFailedCount(final Integer groupWikiRepositoriesVerificationFailedCount) {
        this.groupWikiRepositoriesVerificationFailedCount = groupWikiRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsCount(final Integer pipelineArtifactsCount) {
        this.pipelineArtifactsCount = pipelineArtifactsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsChecksumTotalCount(final Integer pipelineArtifactsChecksumTotalCount) {
        this.pipelineArtifactsChecksumTotalCount = pipelineArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsChecksummedCount(final Integer pipelineArtifactsChecksummedCount) {
        this.pipelineArtifactsChecksummedCount = pipelineArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsChecksumFailedCount(final Integer pipelineArtifactsChecksumFailedCount) {
        this.pipelineArtifactsChecksumFailedCount = pipelineArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsSyncedCount(final Integer pipelineArtifactsSyncedCount) {
        this.pipelineArtifactsSyncedCount = pipelineArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsFailedCount(final Integer pipelineArtifactsFailedCount) {
        this.pipelineArtifactsFailedCount = pipelineArtifactsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsRegistryCount(final Integer pipelineArtifactsRegistryCount) {
        this.pipelineArtifactsRegistryCount = pipelineArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsVerificationTotalCount(final Integer pipelineArtifactsVerificationTotalCount) {
        this.pipelineArtifactsVerificationTotalCount = pipelineArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsVerifiedCount(final Integer pipelineArtifactsVerifiedCount) {
        this.pipelineArtifactsVerifiedCount = pipelineArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pipelineArtifactsVerificationFailedCount(final Integer pipelineArtifactsVerificationFailedCount) {
        this.pipelineArtifactsVerificationFailedCount = pipelineArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsCount(final Integer pagesDeploymentsCount) {
        this.pagesDeploymentsCount = pagesDeploymentsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsChecksumTotalCount(final Integer pagesDeploymentsChecksumTotalCount) {
        this.pagesDeploymentsChecksumTotalCount = pagesDeploymentsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsChecksummedCount(final Integer pagesDeploymentsChecksummedCount) {
        this.pagesDeploymentsChecksummedCount = pagesDeploymentsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsChecksumFailedCount(final Integer pagesDeploymentsChecksumFailedCount) {
        this.pagesDeploymentsChecksumFailedCount = pagesDeploymentsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsSyncedCount(final Integer pagesDeploymentsSyncedCount) {
        this.pagesDeploymentsSyncedCount = pagesDeploymentsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsFailedCount(final Integer pagesDeploymentsFailedCount) {
        this.pagesDeploymentsFailedCount = pagesDeploymentsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsRegistryCount(final Integer pagesDeploymentsRegistryCount) {
        this.pagesDeploymentsRegistryCount = pagesDeploymentsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsVerificationTotalCount(final Integer pagesDeploymentsVerificationTotalCount) {
        this.pagesDeploymentsVerificationTotalCount = pagesDeploymentsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsVerifiedCount(final Integer pagesDeploymentsVerifiedCount) {
        this.pagesDeploymentsVerifiedCount = pagesDeploymentsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder pagesDeploymentsVerificationFailedCount(final Integer pagesDeploymentsVerificationFailedCount) {
        this.pagesDeploymentsVerificationFailedCount = pagesDeploymentsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsCount(final Integer uploadsCount) {
        this.uploadsCount = uploadsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsChecksumTotalCount(final Integer uploadsChecksumTotalCount) {
        this.uploadsChecksumTotalCount = uploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsChecksummedCount(final Integer uploadsChecksummedCount) {
        this.uploadsChecksummedCount = uploadsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsChecksumFailedCount(final Integer uploadsChecksumFailedCount) {
        this.uploadsChecksumFailedCount = uploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsSyncedCount(final Integer uploadsSyncedCount) {
        this.uploadsSyncedCount = uploadsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsFailedCount(final Integer uploadsFailedCount) {
        this.uploadsFailedCount = uploadsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsRegistryCount(final Integer uploadsRegistryCount) {
        this.uploadsRegistryCount = uploadsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsVerificationTotalCount(final Integer uploadsVerificationTotalCount) {
        this.uploadsVerificationTotalCount = uploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsVerifiedCount(final Integer uploadsVerifiedCount) {
        this.uploadsVerifiedCount = uploadsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder uploadsVerificationFailedCount(final Integer uploadsVerificationFailedCount) {
        this.uploadsVerificationFailedCount = uploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsCount(final Integer jobArtifactsCount) {
        this.jobArtifactsCount = jobArtifactsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsChecksumTotalCount(final Integer jobArtifactsChecksumTotalCount) {
        this.jobArtifactsChecksumTotalCount = jobArtifactsChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsChecksummedCount(final Integer jobArtifactsChecksummedCount) {
        this.jobArtifactsChecksummedCount = jobArtifactsChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsChecksumFailedCount(final Integer jobArtifactsChecksumFailedCount) {
        this.jobArtifactsChecksumFailedCount = jobArtifactsChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsSyncedCount(final Integer jobArtifactsSyncedCount) {
        this.jobArtifactsSyncedCount = jobArtifactsSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsFailedCount(final Integer jobArtifactsFailedCount) {
        this.jobArtifactsFailedCount = jobArtifactsFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsRegistryCount(final Integer jobArtifactsRegistryCount) {
        this.jobArtifactsRegistryCount = jobArtifactsRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsVerificationTotalCount(final Integer jobArtifactsVerificationTotalCount) {
        this.jobArtifactsVerificationTotalCount = jobArtifactsVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsVerifiedCount(final Integer jobArtifactsVerifiedCount) {
        this.jobArtifactsVerifiedCount = jobArtifactsVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder jobArtifactsVerificationFailedCount(final Integer jobArtifactsVerificationFailedCount) {
        this.jobArtifactsVerificationFailedCount = jobArtifactsVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesCount(final Integer ciSecureFilesCount) {
        this.ciSecureFilesCount = ciSecureFilesCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesChecksumTotalCount(final Integer ciSecureFilesChecksumTotalCount) {
        this.ciSecureFilesChecksumTotalCount = ciSecureFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesChecksummedCount(final Integer ciSecureFilesChecksummedCount) {
        this.ciSecureFilesChecksummedCount = ciSecureFilesChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesChecksumFailedCount(final Integer ciSecureFilesChecksumFailedCount) {
        this.ciSecureFilesChecksumFailedCount = ciSecureFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesSyncedCount(final Integer ciSecureFilesSyncedCount) {
        this.ciSecureFilesSyncedCount = ciSecureFilesSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesFailedCount(final Integer ciSecureFilesFailedCount) {
        this.ciSecureFilesFailedCount = ciSecureFilesFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesRegistryCount(final Integer ciSecureFilesRegistryCount) {
        this.ciSecureFilesRegistryCount = ciSecureFilesRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesVerificationTotalCount(final Integer ciSecureFilesVerificationTotalCount) {
        this.ciSecureFilesVerificationTotalCount = ciSecureFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesVerifiedCount(final Integer ciSecureFilesVerifiedCount) {
        this.ciSecureFilesVerifiedCount = ciSecureFilesVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder ciSecureFilesVerificationFailedCount(final Integer ciSecureFilesVerificationFailedCount) {
        this.ciSecureFilesVerificationFailedCount = ciSecureFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesCount(final Integer containerRepositoriesCount) {
        this.containerRepositoriesCount = containerRepositoriesCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesChecksumTotalCount(final Integer containerRepositoriesChecksumTotalCount) {
        this.containerRepositoriesChecksumTotalCount = containerRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesChecksummedCount(final Integer containerRepositoriesChecksummedCount) {
        this.containerRepositoriesChecksummedCount = containerRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesChecksumFailedCount(final Integer containerRepositoriesChecksumFailedCount) {
        this.containerRepositoriesChecksumFailedCount = containerRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesSyncedCount(final Integer containerRepositoriesSyncedCount) {
        this.containerRepositoriesSyncedCount = containerRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesFailedCount(final Integer containerRepositoriesFailedCount) {
        this.containerRepositoriesFailedCount = containerRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesRegistryCount(final Integer containerRepositoriesRegistryCount) {
        this.containerRepositoriesRegistryCount = containerRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesVerificationTotalCount(final Integer containerRepositoriesVerificationTotalCount) {
        this.containerRepositoriesVerificationTotalCount = containerRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesVerifiedCount(final Integer containerRepositoriesVerifiedCount) {
        this.containerRepositoriesVerifiedCount = containerRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder containerRepositoriesVerificationFailedCount(final Integer containerRepositoriesVerificationFailedCount) {
        this.containerRepositoriesVerificationFailedCount = containerRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder gitFetchEventCountWeekly(final Integer gitFetchEventCountWeekly) {
        this.gitFetchEventCountWeekly = gitFetchEventCountWeekly;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder gitPushEventCountWeekly(final Integer gitPushEventCountWeekly) {
        this.gitPushEventCountWeekly = gitPushEventCountWeekly;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder proxyRemoteRequestsEventCountWeekly(final Integer proxyRemoteRequestsEventCountWeekly) {
        this.proxyRemoteRequestsEventCountWeekly = proxyRemoteRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoCreateStatusDataStatusBuilder proxyLocalRequestsEventCountWeekly(final Integer proxyLocalRequestsEventCountWeekly) {
        this.proxyLocalRequestsEventCountWeekly = proxyLocalRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoCreateStatusDataStatus build() {
        return new GitLabGeoCreateStatusDataStatus(logicalReplicationEnabled, logicalReplicationSubscriptionsCount, logicalReplicationSubscriptionsDownCount, logicalReplicationSubscriptionsDisabledCount, logicalReplicationSubscriptionErrorsCount, logicalReplicationRelationsNotReadyCount, projectsCount, containerRepositoriesReplicationEnabled, lfsObjectsCount, lfsObjectsChecksumTotalCount, lfsObjectsChecksummedCount, lfsObjectsChecksumFailedCount, lfsObjectsSyncedCount, lfsObjectsFailedCount, lfsObjectsRegistryCount, lfsObjectsVerificationTotalCount, lfsObjectsVerifiedCount, lfsObjectsVerificationFailedCount, mergeRequestDiffsCount, mergeRequestDiffsChecksumTotalCount, mergeRequestDiffsChecksummedCount, mergeRequestDiffsChecksumFailedCount, mergeRequestDiffsSyncedCount, mergeRequestDiffsFailedCount, mergeRequestDiffsRegistryCount, mergeRequestDiffsVerificationTotalCount, mergeRequestDiffsVerifiedCount, mergeRequestDiffsVerificationFailedCount, packageFilesCount, packageFilesChecksumTotalCount, packageFilesChecksummedCount, packageFilesChecksumFailedCount, packageFilesSyncedCount, packageFilesFailedCount, packageFilesRegistryCount, packageFilesVerificationTotalCount, packageFilesVerifiedCount, packageFilesVerificationFailedCount, packagesNugetSymbolsCount, packagesNugetSymbolsChecksumTotalCount, packagesNugetSymbolsChecksummedCount, packagesNugetSymbolsChecksumFailedCount, packagesNugetSymbolsSyncedCount, packagesNugetSymbolsFailedCount, packagesNugetSymbolsRegistryCount, packagesNugetSymbolsVerificationTotalCount, packagesNugetSymbolsVerifiedCount, packagesNugetSymbolsVerificationFailedCount, terraformStateVersionsCount, terraformStateVersionsChecksumTotalCount, terraformStateVersionsChecksummedCount, terraformStateVersionsChecksumFailedCount, terraformStateVersionsSyncedCount, terraformStateVersionsFailedCount, terraformStateVersionsRegistryCount, terraformStateVersionsVerificationTotalCount, terraformStateVersionsVerifiedCount, terraformStateVersionsVerificationFailedCount, snippetRepositoriesCount, snippetRepositoriesChecksumTotalCount, snippetRepositoriesChecksummedCount, snippetRepositoriesChecksumFailedCount, snippetRepositoriesSyncedCount, snippetRepositoriesFailedCount, snippetRepositoriesRegistryCount, snippetRepositoriesVerificationTotalCount, snippetRepositoriesVerifiedCount, snippetRepositoriesVerificationFailedCount, groupWikiRepositoriesCount, groupWikiRepositoriesChecksumTotalCount, groupWikiRepositoriesChecksummedCount, groupWikiRepositoriesChecksumFailedCount, groupWikiRepositoriesSyncedCount, groupWikiRepositoriesFailedCount, groupWikiRepositoriesRegistryCount, groupWikiRepositoriesVerificationTotalCount, groupWikiRepositoriesVerifiedCount, groupWikiRepositoriesVerificationFailedCount, pipelineArtifactsCount, pipelineArtifactsChecksumTotalCount, pipelineArtifactsChecksummedCount, pipelineArtifactsChecksumFailedCount, pipelineArtifactsSyncedCount, pipelineArtifactsFailedCount, pipelineArtifactsRegistryCount, pipelineArtifactsVerificationTotalCount, pipelineArtifactsVerifiedCount, pipelineArtifactsVerificationFailedCount, pagesDeploymentsCount, pagesDeploymentsChecksumTotalCount, pagesDeploymentsChecksummedCount, pagesDeploymentsChecksumFailedCount, pagesDeploymentsSyncedCount, pagesDeploymentsFailedCount, pagesDeploymentsRegistryCount, pagesDeploymentsVerificationTotalCount, pagesDeploymentsVerifiedCount, pagesDeploymentsVerificationFailedCount, uploadsCount, uploadsChecksumTotalCount, uploadsChecksummedCount, uploadsChecksumFailedCount, uploadsSyncedCount, uploadsFailedCount, uploadsRegistryCount, uploadsVerificationTotalCount, uploadsVerifiedCount, uploadsVerificationFailedCount, jobArtifactsCount, jobArtifactsChecksumTotalCount, jobArtifactsChecksummedCount, jobArtifactsChecksumFailedCount, jobArtifactsSyncedCount, jobArtifactsFailedCount, jobArtifactsRegistryCount, jobArtifactsVerificationTotalCount, jobArtifactsVerifiedCount, jobArtifactsVerificationFailedCount, ciSecureFilesCount, ciSecureFilesChecksumTotalCount, ciSecureFilesChecksummedCount, ciSecureFilesChecksumFailedCount, ciSecureFilesSyncedCount, ciSecureFilesFailedCount, ciSecureFilesRegistryCount, ciSecureFilesVerificationTotalCount, ciSecureFilesVerifiedCount, ciSecureFilesVerificationFailedCount, containerRepositoriesCount, containerRepositoriesChecksumTotalCount, containerRepositoriesChecksummedCount, containerRepositoriesChecksumFailedCount, containerRepositoriesSyncedCount, containerRepositoriesFailedCount, containerRepositoriesRegistryCount, containerRepositoriesVerificationTotalCount, containerRepositoriesVerifiedCount, containerRepositoriesVerificationFailedCount, gitFetchEventCountWeekly, gitPushEventCountWeekly, proxyRemoteRequestsEventCountWeekly, proxyLocalRequestsEventCountWeekly);
    }
}
