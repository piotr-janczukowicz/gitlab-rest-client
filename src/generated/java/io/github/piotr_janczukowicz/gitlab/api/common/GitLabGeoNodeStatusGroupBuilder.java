package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusGroupBuilder {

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

    public GitLabGeoNodeStatusGroupBuilder groupUploadsCount(final String groupUploadsCount) {
        this.groupUploadsCount = groupUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsChecksumTotalCount(final String groupUploadsChecksumTotalCount) {
        this.groupUploadsChecksumTotalCount = groupUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsChecksummedCount(final String groupUploadsChecksummedCount) {
        this.groupUploadsChecksummedCount = groupUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsChecksumFailedCount(final String groupUploadsChecksumFailedCount) {
        this.groupUploadsChecksumFailedCount = groupUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsSyncedCount(final String groupUploadsSyncedCount) {
        this.groupUploadsSyncedCount = groupUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsFailedCount(final String groupUploadsFailedCount) {
        this.groupUploadsFailedCount = groupUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsRegistryCount(final String groupUploadsRegistryCount) {
        this.groupUploadsRegistryCount = groupUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsVerificationTotalCount(final String groupUploadsVerificationTotalCount) {
        this.groupUploadsVerificationTotalCount = groupUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsVerifiedCount(final String groupUploadsVerifiedCount) {
        this.groupUploadsVerifiedCount = groupUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsVerificationFailedCount(final String groupUploadsVerificationFailedCount) {
        this.groupUploadsVerificationFailedCount = groupUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupUploadsOldestUnsyncedTime(final String groupUploadsOldestUnsyncedTime) {
        this.groupUploadsOldestUnsyncedTime = groupUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesCount(final String groupWikiRepositoriesCount) {
        this.groupWikiRepositoriesCount = groupWikiRepositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesChecksumTotalCount(final String groupWikiRepositoriesChecksumTotalCount) {
        this.groupWikiRepositoriesChecksumTotalCount = groupWikiRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesChecksummedCount(final String groupWikiRepositoriesChecksummedCount) {
        this.groupWikiRepositoriesChecksummedCount = groupWikiRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesChecksumFailedCount(final String groupWikiRepositoriesChecksumFailedCount) {
        this.groupWikiRepositoriesChecksumFailedCount = groupWikiRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesSyncedCount(final String groupWikiRepositoriesSyncedCount) {
        this.groupWikiRepositoriesSyncedCount = groupWikiRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesFailedCount(final String groupWikiRepositoriesFailedCount) {
        this.groupWikiRepositoriesFailedCount = groupWikiRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesRegistryCount(final String groupWikiRepositoriesRegistryCount) {
        this.groupWikiRepositoriesRegistryCount = groupWikiRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesVerificationTotalCount(final String groupWikiRepositoriesVerificationTotalCount) {
        this.groupWikiRepositoriesVerificationTotalCount = groupWikiRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesVerifiedCount(final String groupWikiRepositoriesVerifiedCount) {
        this.groupWikiRepositoriesVerifiedCount = groupWikiRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesVerificationFailedCount(final String groupWikiRepositoriesVerificationFailedCount) {
        this.groupWikiRepositoriesVerificationFailedCount = groupWikiRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusGroupBuilder groupWikiRepositoriesOldestUnsyncedTime(final String groupWikiRepositoriesOldestUnsyncedTime) {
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
