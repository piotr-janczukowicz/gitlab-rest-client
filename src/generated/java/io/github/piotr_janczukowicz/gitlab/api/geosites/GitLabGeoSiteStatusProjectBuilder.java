package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusProjectBuilder {

    private Integer projectImportExportRelationExportUploadUploadsCount;
    private Integer projectImportExportRelationExportUploadUploadsChecksumTotalCount;
    private Integer projectImportExportRelationExportUploadUploadsChecksummedCount;
    private Integer projectImportExportRelationExportUploadUploadsChecksumFailedCount;
    private Integer projectImportExportRelationExportUploadUploadsSyncedCount;
    private Integer projectImportExportRelationExportUploadUploadsFailedCount;
    private Integer projectImportExportRelationExportUploadUploadsRegistryCount;
    private Integer projectImportExportRelationExportUploadUploadsVerificationTotalCount;
    private Integer projectImportExportRelationExportUploadUploadsVerifiedCount;
    private Integer projectImportExportRelationExportUploadUploadsVerificationFailedCount;
    private Integer projectImportExportRelationExportUploadUploadsOldestUnsyncedTime;
    private Integer projectRepositoriesCount;
    private Integer projectRepositoriesChecksumTotalCount;
    private Integer projectRepositoriesChecksummedCount;
    private Integer projectRepositoriesChecksumFailedCount;
    private Integer projectRepositoriesSyncedCount;
    private Integer projectRepositoriesFailedCount;
    private Integer projectRepositoriesRegistryCount;
    private Integer projectRepositoriesVerificationTotalCount;
    private Integer projectRepositoriesVerifiedCount;
    private Integer projectRepositoriesVerificationFailedCount;
    private Integer projectRepositoriesOldestUnsyncedTime;
    private Integer projectTopicUploadsCount;
    private Integer projectTopicUploadsChecksumTotalCount;
    private Integer projectTopicUploadsChecksummedCount;
    private Integer projectTopicUploadsChecksumFailedCount;
    private Integer projectTopicUploadsSyncedCount;
    private Integer projectTopicUploadsFailedCount;
    private Integer projectTopicUploadsRegistryCount;
    private Integer projectTopicUploadsVerificationTotalCount;
    private Integer projectTopicUploadsVerifiedCount;
    private Integer projectTopicUploadsVerificationFailedCount;
    private Integer projectTopicUploadsOldestUnsyncedTime;
    private Integer projectUploadsCount;
    private Integer projectUploadsChecksumTotalCount;
    private Integer projectUploadsChecksummedCount;
    private Integer projectUploadsChecksumFailedCount;
    private Integer projectUploadsSyncedCount;
    private Integer projectUploadsFailedCount;
    private Integer projectUploadsRegistryCount;
    private Integer projectUploadsVerificationTotalCount;
    private Integer projectUploadsVerifiedCount;
    private Integer projectUploadsVerificationFailedCount;
    private Integer projectUploadsOldestUnsyncedTime;
    private Integer projectWikiRepositoriesCount;
    private Integer projectWikiRepositoriesChecksumTotalCount;
    private Integer projectWikiRepositoriesChecksummedCount;
    private Integer projectWikiRepositoriesChecksumFailedCount;
    private Integer projectWikiRepositoriesSyncedCount;
    private Integer projectWikiRepositoriesFailedCount;
    private Integer projectWikiRepositoriesRegistryCount;
    private Integer projectWikiRepositoriesVerificationTotalCount;
    private Integer projectWikiRepositoriesVerifiedCount;
    private Integer projectWikiRepositoriesVerificationFailedCount;
    private Integer projectWikiRepositoriesOldestUnsyncedTime;
    private String projectImportExportRelationExportUploadUploadsSyncedInPercentage;
    private String projectImportExportRelationExportUploadUploadsVerifiedInPercentage;
    private String projectRepositoriesSyncedInPercentage;
    private String projectRepositoriesVerifiedInPercentage;
    private String projectTopicUploadsSyncedInPercentage;
    private String projectTopicUploadsVerifiedInPercentage;
    private String projectUploadsSyncedInPercentage;
    private String projectUploadsVerifiedInPercentage;
    private String projectWikiRepositoriesSyncedInPercentage;
    private String projectWikiRepositoriesVerifiedInPercentage;

    private GitLabGeoSiteStatusProjectBuilder() {}

    public static GitLabGeoSiteStatusProjectBuilder builder() {
        return new GitLabGeoSiteStatusProjectBuilder();
    }

    public static GitLabGeoSiteStatusProjectBuilder builder(final GitLabGeoSiteStatusProject from) {
        return new GitLabGeoSiteStatusProjectBuilder()
                .projectImportExportRelationExportUploadUploadsCount(from.projectImportExportRelationExportUploadUploadsCount())
                .projectImportExportRelationExportUploadUploadsChecksumTotalCount(from.projectImportExportRelationExportUploadUploadsChecksumTotalCount())
                .projectImportExportRelationExportUploadUploadsChecksummedCount(from.projectImportExportRelationExportUploadUploadsChecksummedCount())
                .projectImportExportRelationExportUploadUploadsChecksumFailedCount(from.projectImportExportRelationExportUploadUploadsChecksumFailedCount())
                .projectImportExportRelationExportUploadUploadsSyncedCount(from.projectImportExportRelationExportUploadUploadsSyncedCount())
                .projectImportExportRelationExportUploadUploadsFailedCount(from.projectImportExportRelationExportUploadUploadsFailedCount())
                .projectImportExportRelationExportUploadUploadsRegistryCount(from.projectImportExportRelationExportUploadUploadsRegistryCount())
                .projectImportExportRelationExportUploadUploadsVerificationTotalCount(from.projectImportExportRelationExportUploadUploadsVerificationTotalCount())
                .projectImportExportRelationExportUploadUploadsVerifiedCount(from.projectImportExportRelationExportUploadUploadsVerifiedCount())
                .projectImportExportRelationExportUploadUploadsVerificationFailedCount(from.projectImportExportRelationExportUploadUploadsVerificationFailedCount())
                .projectImportExportRelationExportUploadUploadsOldestUnsyncedTime(from.projectImportExportRelationExportUploadUploadsOldestUnsyncedTime())
                .projectRepositoriesCount(from.projectRepositoriesCount())
                .projectRepositoriesChecksumTotalCount(from.projectRepositoriesChecksumTotalCount())
                .projectRepositoriesChecksummedCount(from.projectRepositoriesChecksummedCount())
                .projectRepositoriesChecksumFailedCount(from.projectRepositoriesChecksumFailedCount())
                .projectRepositoriesSyncedCount(from.projectRepositoriesSyncedCount())
                .projectRepositoriesFailedCount(from.projectRepositoriesFailedCount())
                .projectRepositoriesRegistryCount(from.projectRepositoriesRegistryCount())
                .projectRepositoriesVerificationTotalCount(from.projectRepositoriesVerificationTotalCount())
                .projectRepositoriesVerifiedCount(from.projectRepositoriesVerifiedCount())
                .projectRepositoriesVerificationFailedCount(from.projectRepositoriesVerificationFailedCount())
                .projectRepositoriesOldestUnsyncedTime(from.projectRepositoriesOldestUnsyncedTime())
                .projectTopicUploadsCount(from.projectTopicUploadsCount())
                .projectTopicUploadsChecksumTotalCount(from.projectTopicUploadsChecksumTotalCount())
                .projectTopicUploadsChecksummedCount(from.projectTopicUploadsChecksummedCount())
                .projectTopicUploadsChecksumFailedCount(from.projectTopicUploadsChecksumFailedCount())
                .projectTopicUploadsSyncedCount(from.projectTopicUploadsSyncedCount())
                .projectTopicUploadsFailedCount(from.projectTopicUploadsFailedCount())
                .projectTopicUploadsRegistryCount(from.projectTopicUploadsRegistryCount())
                .projectTopicUploadsVerificationTotalCount(from.projectTopicUploadsVerificationTotalCount())
                .projectTopicUploadsVerifiedCount(from.projectTopicUploadsVerifiedCount())
                .projectTopicUploadsVerificationFailedCount(from.projectTopicUploadsVerificationFailedCount())
                .projectTopicUploadsOldestUnsyncedTime(from.projectTopicUploadsOldestUnsyncedTime())
                .projectUploadsCount(from.projectUploadsCount())
                .projectUploadsChecksumTotalCount(from.projectUploadsChecksumTotalCount())
                .projectUploadsChecksummedCount(from.projectUploadsChecksummedCount())
                .projectUploadsChecksumFailedCount(from.projectUploadsChecksumFailedCount())
                .projectUploadsSyncedCount(from.projectUploadsSyncedCount())
                .projectUploadsFailedCount(from.projectUploadsFailedCount())
                .projectUploadsRegistryCount(from.projectUploadsRegistryCount())
                .projectUploadsVerificationTotalCount(from.projectUploadsVerificationTotalCount())
                .projectUploadsVerifiedCount(from.projectUploadsVerifiedCount())
                .projectUploadsVerificationFailedCount(from.projectUploadsVerificationFailedCount())
                .projectUploadsOldestUnsyncedTime(from.projectUploadsOldestUnsyncedTime())
                .projectWikiRepositoriesCount(from.projectWikiRepositoriesCount())
                .projectWikiRepositoriesChecksumTotalCount(from.projectWikiRepositoriesChecksumTotalCount())
                .projectWikiRepositoriesChecksummedCount(from.projectWikiRepositoriesChecksummedCount())
                .projectWikiRepositoriesChecksumFailedCount(from.projectWikiRepositoriesChecksumFailedCount())
                .projectWikiRepositoriesSyncedCount(from.projectWikiRepositoriesSyncedCount())
                .projectWikiRepositoriesFailedCount(from.projectWikiRepositoriesFailedCount())
                .projectWikiRepositoriesRegistryCount(from.projectWikiRepositoriesRegistryCount())
                .projectWikiRepositoriesVerificationTotalCount(from.projectWikiRepositoriesVerificationTotalCount())
                .projectWikiRepositoriesVerifiedCount(from.projectWikiRepositoriesVerifiedCount())
                .projectWikiRepositoriesVerificationFailedCount(from.projectWikiRepositoriesVerificationFailedCount())
                .projectWikiRepositoriesOldestUnsyncedTime(from.projectWikiRepositoriesOldestUnsyncedTime())
                .projectImportExportRelationExportUploadUploadsSyncedInPercentage(from.projectImportExportRelationExportUploadUploadsSyncedInPercentage())
                .projectImportExportRelationExportUploadUploadsVerifiedInPercentage(from.projectImportExportRelationExportUploadUploadsVerifiedInPercentage())
                .projectRepositoriesSyncedInPercentage(from.projectRepositoriesSyncedInPercentage())
                .projectRepositoriesVerifiedInPercentage(from.projectRepositoriesVerifiedInPercentage())
                .projectTopicUploadsSyncedInPercentage(from.projectTopicUploadsSyncedInPercentage())
                .projectTopicUploadsVerifiedInPercentage(from.projectTopicUploadsVerifiedInPercentage())
                .projectUploadsSyncedInPercentage(from.projectUploadsSyncedInPercentage())
                .projectUploadsVerifiedInPercentage(from.projectUploadsVerifiedInPercentage())
                .projectWikiRepositoriesSyncedInPercentage(from.projectWikiRepositoriesSyncedInPercentage())
                .projectWikiRepositoriesVerifiedInPercentage(from.projectWikiRepositoriesVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsCount(final Integer projectImportExportRelationExportUploadUploadsCount) {
        this.projectImportExportRelationExportUploadUploadsCount = projectImportExportRelationExportUploadUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsChecksumTotalCount(final Integer projectImportExportRelationExportUploadUploadsChecksumTotalCount) {
        this.projectImportExportRelationExportUploadUploadsChecksumTotalCount = projectImportExportRelationExportUploadUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsChecksummedCount(final Integer projectImportExportRelationExportUploadUploadsChecksummedCount) {
        this.projectImportExportRelationExportUploadUploadsChecksummedCount = projectImportExportRelationExportUploadUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsChecksumFailedCount(final Integer projectImportExportRelationExportUploadUploadsChecksumFailedCount) {
        this.projectImportExportRelationExportUploadUploadsChecksumFailedCount = projectImportExportRelationExportUploadUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsSyncedCount(final Integer projectImportExportRelationExportUploadUploadsSyncedCount) {
        this.projectImportExportRelationExportUploadUploadsSyncedCount = projectImportExportRelationExportUploadUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsFailedCount(final Integer projectImportExportRelationExportUploadUploadsFailedCount) {
        this.projectImportExportRelationExportUploadUploadsFailedCount = projectImportExportRelationExportUploadUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsRegistryCount(final Integer projectImportExportRelationExportUploadUploadsRegistryCount) {
        this.projectImportExportRelationExportUploadUploadsRegistryCount = projectImportExportRelationExportUploadUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsVerificationTotalCount(final Integer projectImportExportRelationExportUploadUploadsVerificationTotalCount) {
        this.projectImportExportRelationExportUploadUploadsVerificationTotalCount = projectImportExportRelationExportUploadUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsVerifiedCount(final Integer projectImportExportRelationExportUploadUploadsVerifiedCount) {
        this.projectImportExportRelationExportUploadUploadsVerifiedCount = projectImportExportRelationExportUploadUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsVerificationFailedCount(final Integer projectImportExportRelationExportUploadUploadsVerificationFailedCount) {
        this.projectImportExportRelationExportUploadUploadsVerificationFailedCount = projectImportExportRelationExportUploadUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsOldestUnsyncedTime(final Integer projectImportExportRelationExportUploadUploadsOldestUnsyncedTime) {
        this.projectImportExportRelationExportUploadUploadsOldestUnsyncedTime = projectImportExportRelationExportUploadUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesCount(final Integer projectRepositoriesCount) {
        this.projectRepositoriesCount = projectRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesChecksumTotalCount(final Integer projectRepositoriesChecksumTotalCount) {
        this.projectRepositoriesChecksumTotalCount = projectRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesChecksummedCount(final Integer projectRepositoriesChecksummedCount) {
        this.projectRepositoriesChecksummedCount = projectRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesChecksumFailedCount(final Integer projectRepositoriesChecksumFailedCount) {
        this.projectRepositoriesChecksumFailedCount = projectRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesSyncedCount(final Integer projectRepositoriesSyncedCount) {
        this.projectRepositoriesSyncedCount = projectRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesFailedCount(final Integer projectRepositoriesFailedCount) {
        this.projectRepositoriesFailedCount = projectRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesRegistryCount(final Integer projectRepositoriesRegistryCount) {
        this.projectRepositoriesRegistryCount = projectRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesVerificationTotalCount(final Integer projectRepositoriesVerificationTotalCount) {
        this.projectRepositoriesVerificationTotalCount = projectRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesVerifiedCount(final Integer projectRepositoriesVerifiedCount) {
        this.projectRepositoriesVerifiedCount = projectRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesVerificationFailedCount(final Integer projectRepositoriesVerificationFailedCount) {
        this.projectRepositoriesVerificationFailedCount = projectRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesOldestUnsyncedTime(final Integer projectRepositoriesOldestUnsyncedTime) {
        this.projectRepositoriesOldestUnsyncedTime = projectRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsCount(final Integer projectTopicUploadsCount) {
        this.projectTopicUploadsCount = projectTopicUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsChecksumTotalCount(final Integer projectTopicUploadsChecksumTotalCount) {
        this.projectTopicUploadsChecksumTotalCount = projectTopicUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsChecksummedCount(final Integer projectTopicUploadsChecksummedCount) {
        this.projectTopicUploadsChecksummedCount = projectTopicUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsChecksumFailedCount(final Integer projectTopicUploadsChecksumFailedCount) {
        this.projectTopicUploadsChecksumFailedCount = projectTopicUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsSyncedCount(final Integer projectTopicUploadsSyncedCount) {
        this.projectTopicUploadsSyncedCount = projectTopicUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsFailedCount(final Integer projectTopicUploadsFailedCount) {
        this.projectTopicUploadsFailedCount = projectTopicUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsRegistryCount(final Integer projectTopicUploadsRegistryCount) {
        this.projectTopicUploadsRegistryCount = projectTopicUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsVerificationTotalCount(final Integer projectTopicUploadsVerificationTotalCount) {
        this.projectTopicUploadsVerificationTotalCount = projectTopicUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsVerifiedCount(final Integer projectTopicUploadsVerifiedCount) {
        this.projectTopicUploadsVerifiedCount = projectTopicUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsVerificationFailedCount(final Integer projectTopicUploadsVerificationFailedCount) {
        this.projectTopicUploadsVerificationFailedCount = projectTopicUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsOldestUnsyncedTime(final Integer projectTopicUploadsOldestUnsyncedTime) {
        this.projectTopicUploadsOldestUnsyncedTime = projectTopicUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsCount(final Integer projectUploadsCount) {
        this.projectUploadsCount = projectUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsChecksumTotalCount(final Integer projectUploadsChecksumTotalCount) {
        this.projectUploadsChecksumTotalCount = projectUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsChecksummedCount(final Integer projectUploadsChecksummedCount) {
        this.projectUploadsChecksummedCount = projectUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsChecksumFailedCount(final Integer projectUploadsChecksumFailedCount) {
        this.projectUploadsChecksumFailedCount = projectUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsSyncedCount(final Integer projectUploadsSyncedCount) {
        this.projectUploadsSyncedCount = projectUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsFailedCount(final Integer projectUploadsFailedCount) {
        this.projectUploadsFailedCount = projectUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsRegistryCount(final Integer projectUploadsRegistryCount) {
        this.projectUploadsRegistryCount = projectUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsVerificationTotalCount(final Integer projectUploadsVerificationTotalCount) {
        this.projectUploadsVerificationTotalCount = projectUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsVerifiedCount(final Integer projectUploadsVerifiedCount) {
        this.projectUploadsVerifiedCount = projectUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsVerificationFailedCount(final Integer projectUploadsVerificationFailedCount) {
        this.projectUploadsVerificationFailedCount = projectUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsOldestUnsyncedTime(final Integer projectUploadsOldestUnsyncedTime) {
        this.projectUploadsOldestUnsyncedTime = projectUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesCount(final Integer projectWikiRepositoriesCount) {
        this.projectWikiRepositoriesCount = projectWikiRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesChecksumTotalCount(final Integer projectWikiRepositoriesChecksumTotalCount) {
        this.projectWikiRepositoriesChecksumTotalCount = projectWikiRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesChecksummedCount(final Integer projectWikiRepositoriesChecksummedCount) {
        this.projectWikiRepositoriesChecksummedCount = projectWikiRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesChecksumFailedCount(final Integer projectWikiRepositoriesChecksumFailedCount) {
        this.projectWikiRepositoriesChecksumFailedCount = projectWikiRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesSyncedCount(final Integer projectWikiRepositoriesSyncedCount) {
        this.projectWikiRepositoriesSyncedCount = projectWikiRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesFailedCount(final Integer projectWikiRepositoriesFailedCount) {
        this.projectWikiRepositoriesFailedCount = projectWikiRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesRegistryCount(final Integer projectWikiRepositoriesRegistryCount) {
        this.projectWikiRepositoriesRegistryCount = projectWikiRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesVerificationTotalCount(final Integer projectWikiRepositoriesVerificationTotalCount) {
        this.projectWikiRepositoriesVerificationTotalCount = projectWikiRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesVerifiedCount(final Integer projectWikiRepositoriesVerifiedCount) {
        this.projectWikiRepositoriesVerifiedCount = projectWikiRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesVerificationFailedCount(final Integer projectWikiRepositoriesVerificationFailedCount) {
        this.projectWikiRepositoriesVerificationFailedCount = projectWikiRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesOldestUnsyncedTime(final Integer projectWikiRepositoriesOldestUnsyncedTime) {
        this.projectWikiRepositoriesOldestUnsyncedTime = projectWikiRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsSyncedInPercentage(final String projectImportExportRelationExportUploadUploadsSyncedInPercentage) {
        this.projectImportExportRelationExportUploadUploadsSyncedInPercentage = projectImportExportRelationExportUploadUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectImportExportRelationExportUploadUploadsVerifiedInPercentage(final String projectImportExportRelationExportUploadUploadsVerifiedInPercentage) {
        this.projectImportExportRelationExportUploadUploadsVerifiedInPercentage = projectImportExportRelationExportUploadUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesSyncedInPercentage(final String projectRepositoriesSyncedInPercentage) {
        this.projectRepositoriesSyncedInPercentage = projectRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectRepositoriesVerifiedInPercentage(final String projectRepositoriesVerifiedInPercentage) {
        this.projectRepositoriesVerifiedInPercentage = projectRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsSyncedInPercentage(final String projectTopicUploadsSyncedInPercentage) {
        this.projectTopicUploadsSyncedInPercentage = projectTopicUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectTopicUploadsVerifiedInPercentage(final String projectTopicUploadsVerifiedInPercentage) {
        this.projectTopicUploadsVerifiedInPercentage = projectTopicUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsSyncedInPercentage(final String projectUploadsSyncedInPercentage) {
        this.projectUploadsSyncedInPercentage = projectUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectUploadsVerifiedInPercentage(final String projectUploadsVerifiedInPercentage) {
        this.projectUploadsVerifiedInPercentage = projectUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesSyncedInPercentage(final String projectWikiRepositoriesSyncedInPercentage) {
        this.projectWikiRepositoriesSyncedInPercentage = projectWikiRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProjectBuilder projectWikiRepositoriesVerifiedInPercentage(final String projectWikiRepositoriesVerifiedInPercentage) {
        this.projectWikiRepositoriesVerifiedInPercentage = projectWikiRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusProject build() {
        return new GitLabGeoSiteStatusProject(projectImportExportRelationExportUploadUploadsCount, projectImportExportRelationExportUploadUploadsChecksumTotalCount, projectImportExportRelationExportUploadUploadsChecksummedCount, projectImportExportRelationExportUploadUploadsChecksumFailedCount, projectImportExportRelationExportUploadUploadsSyncedCount, projectImportExportRelationExportUploadUploadsFailedCount, projectImportExportRelationExportUploadUploadsRegistryCount, projectImportExportRelationExportUploadUploadsVerificationTotalCount, projectImportExportRelationExportUploadUploadsVerifiedCount, projectImportExportRelationExportUploadUploadsVerificationFailedCount, projectImportExportRelationExportUploadUploadsOldestUnsyncedTime, projectRepositoriesCount, projectRepositoriesChecksumTotalCount, projectRepositoriesChecksummedCount, projectRepositoriesChecksumFailedCount, projectRepositoriesSyncedCount, projectRepositoriesFailedCount, projectRepositoriesRegistryCount, projectRepositoriesVerificationTotalCount, projectRepositoriesVerifiedCount, projectRepositoriesVerificationFailedCount, projectRepositoriesOldestUnsyncedTime, projectTopicUploadsCount, projectTopicUploadsChecksumTotalCount, projectTopicUploadsChecksummedCount, projectTopicUploadsChecksumFailedCount, projectTopicUploadsSyncedCount, projectTopicUploadsFailedCount, projectTopicUploadsRegistryCount, projectTopicUploadsVerificationTotalCount, projectTopicUploadsVerifiedCount, projectTopicUploadsVerificationFailedCount, projectTopicUploadsOldestUnsyncedTime, projectUploadsCount, projectUploadsChecksumTotalCount, projectUploadsChecksummedCount, projectUploadsChecksumFailedCount, projectUploadsSyncedCount, projectUploadsFailedCount, projectUploadsRegistryCount, projectUploadsVerificationTotalCount, projectUploadsVerifiedCount, projectUploadsVerificationFailedCount, projectUploadsOldestUnsyncedTime, projectWikiRepositoriesCount, projectWikiRepositoriesChecksumTotalCount, projectWikiRepositoriesChecksummedCount, projectWikiRepositoriesChecksumFailedCount, projectWikiRepositoriesSyncedCount, projectWikiRepositoriesFailedCount, projectWikiRepositoriesRegistryCount, projectWikiRepositoriesVerificationTotalCount, projectWikiRepositoriesVerifiedCount, projectWikiRepositoriesVerificationFailedCount, projectWikiRepositoriesOldestUnsyncedTime, projectImportExportRelationExportUploadUploadsSyncedInPercentage, projectImportExportRelationExportUploadUploadsVerifiedInPercentage, projectRepositoriesSyncedInPercentage, projectRepositoriesVerifiedInPercentage, projectTopicUploadsSyncedInPercentage, projectTopicUploadsVerifiedInPercentage, projectUploadsSyncedInPercentage, projectUploadsVerifiedInPercentage, projectWikiRepositoriesSyncedInPercentage, projectWikiRepositoriesVerifiedInPercentage);
    }
}
