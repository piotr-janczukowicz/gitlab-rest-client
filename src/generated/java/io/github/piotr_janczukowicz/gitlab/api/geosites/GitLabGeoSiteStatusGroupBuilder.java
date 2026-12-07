package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusGroupBuilder {

    private Integer groupUploadsCount;
    private Integer groupUploadsChecksumTotalCount;
    private Integer groupUploadsChecksummedCount;
    private Integer groupUploadsChecksumFailedCount;
    private Integer groupUploadsSyncedCount;
    private Integer groupUploadsFailedCount;
    private Integer groupUploadsRegistryCount;
    private Integer groupUploadsVerificationTotalCount;
    private Integer groupUploadsVerifiedCount;
    private Integer groupUploadsVerificationFailedCount;
    private Integer groupUploadsOldestUnsyncedTime;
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
    private Integer groupWikiRepositoriesOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusGroupBuilder groupUploadsCount(final Integer groupUploadsCount) {
        this.groupUploadsCount = groupUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsChecksumTotalCount(final Integer groupUploadsChecksumTotalCount) {
        this.groupUploadsChecksumTotalCount = groupUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsChecksummedCount(final Integer groupUploadsChecksummedCount) {
        this.groupUploadsChecksummedCount = groupUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsChecksumFailedCount(final Integer groupUploadsChecksumFailedCount) {
        this.groupUploadsChecksumFailedCount = groupUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsSyncedCount(final Integer groupUploadsSyncedCount) {
        this.groupUploadsSyncedCount = groupUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsFailedCount(final Integer groupUploadsFailedCount) {
        this.groupUploadsFailedCount = groupUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsRegistryCount(final Integer groupUploadsRegistryCount) {
        this.groupUploadsRegistryCount = groupUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsVerificationTotalCount(final Integer groupUploadsVerificationTotalCount) {
        this.groupUploadsVerificationTotalCount = groupUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsVerifiedCount(final Integer groupUploadsVerifiedCount) {
        this.groupUploadsVerifiedCount = groupUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsVerificationFailedCount(final Integer groupUploadsVerificationFailedCount) {
        this.groupUploadsVerificationFailedCount = groupUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupUploadsOldestUnsyncedTime(final Integer groupUploadsOldestUnsyncedTime) {
        this.groupUploadsOldestUnsyncedTime = groupUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesCount(final Integer groupWikiRepositoriesCount) {
        this.groupWikiRepositoriesCount = groupWikiRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesChecksumTotalCount(final Integer groupWikiRepositoriesChecksumTotalCount) {
        this.groupWikiRepositoriesChecksumTotalCount = groupWikiRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesChecksummedCount(final Integer groupWikiRepositoriesChecksummedCount) {
        this.groupWikiRepositoriesChecksummedCount = groupWikiRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesChecksumFailedCount(final Integer groupWikiRepositoriesChecksumFailedCount) {
        this.groupWikiRepositoriesChecksumFailedCount = groupWikiRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesSyncedCount(final Integer groupWikiRepositoriesSyncedCount) {
        this.groupWikiRepositoriesSyncedCount = groupWikiRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesFailedCount(final Integer groupWikiRepositoriesFailedCount) {
        this.groupWikiRepositoriesFailedCount = groupWikiRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesRegistryCount(final Integer groupWikiRepositoriesRegistryCount) {
        this.groupWikiRepositoriesRegistryCount = groupWikiRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesVerificationTotalCount(final Integer groupWikiRepositoriesVerificationTotalCount) {
        this.groupWikiRepositoriesVerificationTotalCount = groupWikiRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesVerifiedCount(final Integer groupWikiRepositoriesVerifiedCount) {
        this.groupWikiRepositoriesVerifiedCount = groupWikiRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesVerificationFailedCount(final Integer groupWikiRepositoriesVerificationFailedCount) {
        this.groupWikiRepositoriesVerificationFailedCount = groupWikiRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusGroupBuilder groupWikiRepositoriesOldestUnsyncedTime(final Integer groupWikiRepositoriesOldestUnsyncedTime) {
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
