package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusGroupBuilder {

    private String groupUploadsCount;
    private String groupUploadsChecksumTotalCount;
    private String groupUploadsChecksummedCount;
    private String groupUploadsChecksumFailedCount;
    private String groupUploadsSyncedCount;
    private String groupUploadsFailedCount;
    private String groupUploadsRegistryCount;
    private String groupUploadsVerificationTotalCount;
    private String groupUploadsVerifiedCount;
    private String groupUploadsVerificationFailedCount;
    private String groupUploadsOldestUnsyncedTime;
    private String groupWikiRepositoriesCount;
    private String groupWikiRepositoriesChecksumTotalCount;
    private String groupWikiRepositoriesChecksummedCount;
    private String groupWikiRepositoriesChecksumFailedCount;
    private String groupWikiRepositoriesSyncedCount;
    private String groupWikiRepositoriesFailedCount;
    private String groupWikiRepositoriesRegistryCount;
    private String groupWikiRepositoriesVerificationTotalCount;
    private String groupWikiRepositoriesVerifiedCount;
    private String groupWikiRepositoriesVerificationFailedCount;
    private String groupWikiRepositoriesOldestUnsyncedTime;
    private String groupUploadsSyncedInPercentage;
    private String groupUploadsVerifiedInPercentage;
    private String groupWikiRepositoriesSyncedInPercentage;
    private String groupWikiRepositoriesVerifiedInPercentage;

    private GitLabGeoSiteStatusGroupBuilder() {}

    public static GitLabGeoSiteStatusGroupBuilder builder() {
        return new GitLabGeoSiteStatusGroupBuilder();
    }

    public static GitLabGeoSiteStatusGroupBuilder builder(final GitLabGeoSiteStatusGroup from) {
        return new GitLabGeoSiteStatusGroupBuilder()
                .groupUploadsCount(from.groupUploadsCount())
                .groupUploadsChecksumTotalCount(from.groupUploadsChecksumTotalCount())
                .groupUploadsChecksummedCount(from.groupUploadsChecksummedCount())
                .groupUploadsChecksumFailedCount(from.groupUploadsChecksumFailedCount())
                .groupUploadsSyncedCount(from.groupUploadsSyncedCount())
                .groupUploadsFailedCount(from.groupUploadsFailedCount())
                .groupUploadsRegistryCount(from.groupUploadsRegistryCount())
                .groupUploadsVerificationTotalCount(from.groupUploadsVerificationTotalCount())
                .groupUploadsVerifiedCount(from.groupUploadsVerifiedCount())
                .groupUploadsVerificationFailedCount(from.groupUploadsVerificationFailedCount())
                .groupUploadsOldestUnsyncedTime(from.groupUploadsOldestUnsyncedTime())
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
                .groupWikiRepositoriesOldestUnsyncedTime(from.groupWikiRepositoriesOldestUnsyncedTime())
                .groupUploadsSyncedInPercentage(from.groupUploadsSyncedInPercentage())
                .groupUploadsVerifiedInPercentage(from.groupUploadsVerifiedInPercentage())
                .groupWikiRepositoriesSyncedInPercentage(from.groupWikiRepositoriesSyncedInPercentage())
                .groupWikiRepositoriesVerifiedInPercentage(from.groupWikiRepositoriesVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsCount(final String groupUploadsCount) {
        this.groupUploadsCount = groupUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsChecksumTotalCount(final String groupUploadsChecksumTotalCount) {
        this.groupUploadsChecksumTotalCount = groupUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsChecksummedCount(final String groupUploadsChecksummedCount) {
        this.groupUploadsChecksummedCount = groupUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsChecksumFailedCount(final String groupUploadsChecksumFailedCount) {
        this.groupUploadsChecksumFailedCount = groupUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsSyncedCount(final String groupUploadsSyncedCount) {
        this.groupUploadsSyncedCount = groupUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsFailedCount(final String groupUploadsFailedCount) {
        this.groupUploadsFailedCount = groupUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsRegistryCount(final String groupUploadsRegistryCount) {
        this.groupUploadsRegistryCount = groupUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsVerificationTotalCount(final String groupUploadsVerificationTotalCount) {
        this.groupUploadsVerificationTotalCount = groupUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsVerifiedCount(final String groupUploadsVerifiedCount) {
        this.groupUploadsVerifiedCount = groupUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsVerificationFailedCount(final String groupUploadsVerificationFailedCount) {
        this.groupUploadsVerificationFailedCount = groupUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsOldestUnsyncedTime(final String groupUploadsOldestUnsyncedTime) {
        this.groupUploadsOldestUnsyncedTime = groupUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesCount(final String groupWikiRepositoriesCount) {
        this.groupWikiRepositoriesCount = groupWikiRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesChecksumTotalCount(final String groupWikiRepositoriesChecksumTotalCount) {
        this.groupWikiRepositoriesChecksumTotalCount = groupWikiRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesChecksummedCount(final String groupWikiRepositoriesChecksummedCount) {
        this.groupWikiRepositoriesChecksummedCount = groupWikiRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesChecksumFailedCount(final String groupWikiRepositoriesChecksumFailedCount) {
        this.groupWikiRepositoriesChecksumFailedCount = groupWikiRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesSyncedCount(final String groupWikiRepositoriesSyncedCount) {
        this.groupWikiRepositoriesSyncedCount = groupWikiRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesFailedCount(final String groupWikiRepositoriesFailedCount) {
        this.groupWikiRepositoriesFailedCount = groupWikiRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesRegistryCount(final String groupWikiRepositoriesRegistryCount) {
        this.groupWikiRepositoriesRegistryCount = groupWikiRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesVerificationTotalCount(final String groupWikiRepositoriesVerificationTotalCount) {
        this.groupWikiRepositoriesVerificationTotalCount = groupWikiRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesVerifiedCount(final String groupWikiRepositoriesVerifiedCount) {
        this.groupWikiRepositoriesVerifiedCount = groupWikiRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesVerificationFailedCount(final String groupWikiRepositoriesVerificationFailedCount) {
        this.groupWikiRepositoriesVerificationFailedCount = groupWikiRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesOldestUnsyncedTime(final String groupWikiRepositoriesOldestUnsyncedTime) {
        this.groupWikiRepositoriesOldestUnsyncedTime = groupWikiRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsSyncedInPercentage(final String groupUploadsSyncedInPercentage) {
        this.groupUploadsSyncedInPercentage = groupUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsVerifiedInPercentage(final String groupUploadsVerifiedInPercentage) {
        this.groupUploadsVerifiedInPercentage = groupUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesSyncedInPercentage(final String groupWikiRepositoriesSyncedInPercentage) {
        this.groupWikiRepositoriesSyncedInPercentage = groupWikiRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesVerifiedInPercentage(final String groupWikiRepositoriesVerifiedInPercentage) {
        this.groupWikiRepositoriesVerifiedInPercentage = groupWikiRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusGroup build() {
        return new GitLabGeoSiteStatusGroup(groupUploadsCount, groupUploadsChecksumTotalCount, groupUploadsChecksummedCount, groupUploadsChecksumFailedCount, groupUploadsSyncedCount, groupUploadsFailedCount, groupUploadsRegistryCount, groupUploadsVerificationTotalCount, groupUploadsVerifiedCount, groupUploadsVerificationFailedCount, groupUploadsOldestUnsyncedTime, groupWikiRepositoriesCount, groupWikiRepositoriesChecksumTotalCount, groupWikiRepositoriesChecksummedCount, groupWikiRepositoriesChecksumFailedCount, groupWikiRepositoriesSyncedCount, groupWikiRepositoriesFailedCount, groupWikiRepositoriesRegistryCount, groupWikiRepositoriesVerificationTotalCount, groupWikiRepositoriesVerifiedCount, groupWikiRepositoriesVerificationFailedCount, groupWikiRepositoriesOldestUnsyncedTime, groupUploadsSyncedInPercentage, groupUploadsVerifiedInPercentage, groupWikiRepositoriesSyncedInPercentage, groupWikiRepositoriesVerifiedInPercentage);
    }
}
