package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusMergeBuilder {

    private String mergeRequestDiffsCount;
    private String mergeRequestDiffsChecksumTotalCount;
    private String mergeRequestDiffsChecksummedCount;
    private String mergeRequestDiffsChecksumFailedCount;
    private String mergeRequestDiffsSyncedCount;
    private String mergeRequestDiffsFailedCount;
    private String mergeRequestDiffsRegistryCount;
    private String mergeRequestDiffsVerificationTotalCount;
    private String mergeRequestDiffsVerifiedCount;
    private String mergeRequestDiffsVerificationFailedCount;
    private String mergeRequestDiffsOldestUnsyncedTime;
    private String mergeRequestDiffsSyncedInPercentage;
    private String mergeRequestDiffsVerifiedInPercentage;

    private GitLabGeoNodeStatusMergeBuilder() {}

    public static GitLabGeoNodeStatusMergeBuilder builder() {
        return new GitLabGeoNodeStatusMergeBuilder();
    }

    public static GitLabGeoNodeStatusMergeBuilder builder(final GitLabGeoNodeStatusMerge from) {
        return new GitLabGeoNodeStatusMergeBuilder()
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
                .mergeRequestDiffsOldestUnsyncedTime(from.mergeRequestDiffsOldestUnsyncedTime())
                .mergeRequestDiffsSyncedInPercentage(from.mergeRequestDiffsSyncedInPercentage())
                .mergeRequestDiffsVerifiedInPercentage(from.mergeRequestDiffsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsCount(final String mergeRequestDiffsCount) {
        this.mergeRequestDiffsCount = mergeRequestDiffsCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsChecksumTotalCount(final String mergeRequestDiffsChecksumTotalCount) {
        this.mergeRequestDiffsChecksumTotalCount = mergeRequestDiffsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsChecksummedCount(final String mergeRequestDiffsChecksummedCount) {
        this.mergeRequestDiffsChecksummedCount = mergeRequestDiffsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsChecksumFailedCount(final String mergeRequestDiffsChecksumFailedCount) {
        this.mergeRequestDiffsChecksumFailedCount = mergeRequestDiffsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsSyncedCount(final String mergeRequestDiffsSyncedCount) {
        this.mergeRequestDiffsSyncedCount = mergeRequestDiffsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsFailedCount(final String mergeRequestDiffsFailedCount) {
        this.mergeRequestDiffsFailedCount = mergeRequestDiffsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsRegistryCount(final String mergeRequestDiffsRegistryCount) {
        this.mergeRequestDiffsRegistryCount = mergeRequestDiffsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsVerificationTotalCount(final String mergeRequestDiffsVerificationTotalCount) {
        this.mergeRequestDiffsVerificationTotalCount = mergeRequestDiffsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsVerifiedCount(final String mergeRequestDiffsVerifiedCount) {
        this.mergeRequestDiffsVerifiedCount = mergeRequestDiffsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsVerificationFailedCount(final String mergeRequestDiffsVerificationFailedCount) {
        this.mergeRequestDiffsVerificationFailedCount = mergeRequestDiffsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsOldestUnsyncedTime(final String mergeRequestDiffsOldestUnsyncedTime) {
        this.mergeRequestDiffsOldestUnsyncedTime = mergeRequestDiffsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsSyncedInPercentage(final String mergeRequestDiffsSyncedInPercentage) {
        this.mergeRequestDiffsSyncedInPercentage = mergeRequestDiffsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusMergeBuilder mergeRequestDiffsVerifiedInPercentage(final String mergeRequestDiffsVerifiedInPercentage) {
        this.mergeRequestDiffsVerifiedInPercentage = mergeRequestDiffsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusMerge build() {
        return new GitLabGeoNodeStatusMerge(mergeRequestDiffsCount, mergeRequestDiffsChecksumTotalCount, mergeRequestDiffsChecksummedCount, mergeRequestDiffsChecksumFailedCount, mergeRequestDiffsSyncedCount, mergeRequestDiffsFailedCount, mergeRequestDiffsRegistryCount, mergeRequestDiffsVerificationTotalCount, mergeRequestDiffsVerifiedCount, mergeRequestDiffsVerificationFailedCount, mergeRequestDiffsOldestUnsyncedTime, mergeRequestDiffsSyncedInPercentage, mergeRequestDiffsVerifiedInPercentage);
    }
}
