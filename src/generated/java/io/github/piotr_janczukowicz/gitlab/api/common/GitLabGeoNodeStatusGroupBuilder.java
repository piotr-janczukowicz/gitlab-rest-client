package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusGroupBuilder {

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

    private GitLabGeoNodeStatusGroupBuilder() {}

    public static GitLabGeoNodeStatusGroupBuilder builder() {
        return new GitLabGeoNodeStatusGroupBuilder();
    }

    public static GitLabGeoNodeStatusGroupBuilder builder(final GitLabGeoNodeStatusGroup from) {
        return new GitLabGeoNodeStatusGroupBuilder()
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

    public GitLabGeoNodeStatusGroupBuilder groupUploadsCount(final Integer groupUploadsCount) {
        this.groupUploadsCount = groupUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsChecksumTotalCount(final Integer groupUploadsChecksumTotalCount) {
        this.groupUploadsChecksumTotalCount = groupUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsChecksummedCount(final Integer groupUploadsChecksummedCount) {
        this.groupUploadsChecksummedCount = groupUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsChecksumFailedCount(final Integer groupUploadsChecksumFailedCount) {
        this.groupUploadsChecksumFailedCount = groupUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsSyncedCount(final Integer groupUploadsSyncedCount) {
        this.groupUploadsSyncedCount = groupUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsFailedCount(final Integer groupUploadsFailedCount) {
        this.groupUploadsFailedCount = groupUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsRegistryCount(final Integer groupUploadsRegistryCount) {
        this.groupUploadsRegistryCount = groupUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsVerificationTotalCount(final Integer groupUploadsVerificationTotalCount) {
        this.groupUploadsVerificationTotalCount = groupUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsVerifiedCount(final Integer groupUploadsVerifiedCount) {
        this.groupUploadsVerifiedCount = groupUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsVerificationFailedCount(final Integer groupUploadsVerificationFailedCount) {
        this.groupUploadsVerificationFailedCount = groupUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsOldestUnsyncedTime(final Integer groupUploadsOldestUnsyncedTime) {
        this.groupUploadsOldestUnsyncedTime = groupUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesCount(final Integer groupWikiRepositoriesCount) {
        this.groupWikiRepositoriesCount = groupWikiRepositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesChecksumTotalCount(final Integer groupWikiRepositoriesChecksumTotalCount) {
        this.groupWikiRepositoriesChecksumTotalCount = groupWikiRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesChecksummedCount(final Integer groupWikiRepositoriesChecksummedCount) {
        this.groupWikiRepositoriesChecksummedCount = groupWikiRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesChecksumFailedCount(final Integer groupWikiRepositoriesChecksumFailedCount) {
        this.groupWikiRepositoriesChecksumFailedCount = groupWikiRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesSyncedCount(final Integer groupWikiRepositoriesSyncedCount) {
        this.groupWikiRepositoriesSyncedCount = groupWikiRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesFailedCount(final Integer groupWikiRepositoriesFailedCount) {
        this.groupWikiRepositoriesFailedCount = groupWikiRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesRegistryCount(final Integer groupWikiRepositoriesRegistryCount) {
        this.groupWikiRepositoriesRegistryCount = groupWikiRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesVerificationTotalCount(final Integer groupWikiRepositoriesVerificationTotalCount) {
        this.groupWikiRepositoriesVerificationTotalCount = groupWikiRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesVerifiedCount(final Integer groupWikiRepositoriesVerifiedCount) {
        this.groupWikiRepositoriesVerifiedCount = groupWikiRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesVerificationFailedCount(final Integer groupWikiRepositoriesVerificationFailedCount) {
        this.groupWikiRepositoriesVerificationFailedCount = groupWikiRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesOldestUnsyncedTime(final Integer groupWikiRepositoriesOldestUnsyncedTime) {
        this.groupWikiRepositoriesOldestUnsyncedTime = groupWikiRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsSyncedInPercentage(final String groupUploadsSyncedInPercentage) {
        this.groupUploadsSyncedInPercentage = groupUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsVerifiedInPercentage(final String groupUploadsVerifiedInPercentage) {
        this.groupUploadsVerifiedInPercentage = groupUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesSyncedInPercentage(final String groupWikiRepositoriesSyncedInPercentage) {
        this.groupWikiRepositoriesSyncedInPercentage = groupWikiRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesVerifiedInPercentage(final String groupWikiRepositoriesVerifiedInPercentage) {
        this.groupWikiRepositoriesVerifiedInPercentage = groupWikiRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusGroup build() {
        return new GitLabGeoNodeStatusGroup(groupUploadsCount, groupUploadsChecksumTotalCount, groupUploadsChecksummedCount, groupUploadsChecksumFailedCount, groupUploadsSyncedCount, groupUploadsFailedCount, groupUploadsRegistryCount, groupUploadsVerificationTotalCount, groupUploadsVerifiedCount, groupUploadsVerificationFailedCount, groupUploadsOldestUnsyncedTime, groupWikiRepositoriesCount, groupWikiRepositoriesChecksumTotalCount, groupWikiRepositoriesChecksummedCount, groupWikiRepositoriesChecksumFailedCount, groupWikiRepositoriesSyncedCount, groupWikiRepositoriesFailedCount, groupWikiRepositoriesRegistryCount, groupWikiRepositoriesVerificationTotalCount, groupWikiRepositoriesVerifiedCount, groupWikiRepositoriesVerificationFailedCount, groupWikiRepositoriesOldestUnsyncedTime, groupUploadsSyncedInPercentage, groupUploadsVerifiedInPercentage, groupWikiRepositoriesSyncedInPercentage, groupWikiRepositoriesVerifiedInPercentage);
    }
}
