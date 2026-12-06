package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusMergeBuilder {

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

    private GitLabGeoSiteStatusMergeBuilder() {}

    public static GitLabGeoSiteStatusMergeBuilder builder() {
        return new GitLabGeoSiteStatusMergeBuilder();
    }

    public static GitLabGeoSiteStatusMergeBuilder builder(final GitLabGeoSiteStatusMerge from) {
        return new GitLabGeoSiteStatusMergeBuilder()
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

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsCount(final String mergeRequestDiffsCount) {
        this.mergeRequestDiffsCount = mergeRequestDiffsCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsChecksumTotalCount(final String mergeRequestDiffsChecksumTotalCount) {
        this.mergeRequestDiffsChecksumTotalCount = mergeRequestDiffsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsChecksummedCount(final String mergeRequestDiffsChecksummedCount) {
        this.mergeRequestDiffsChecksummedCount = mergeRequestDiffsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsChecksumFailedCount(final String mergeRequestDiffsChecksumFailedCount) {
        this.mergeRequestDiffsChecksumFailedCount = mergeRequestDiffsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsSyncedCount(final String mergeRequestDiffsSyncedCount) {
        this.mergeRequestDiffsSyncedCount = mergeRequestDiffsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsFailedCount(final String mergeRequestDiffsFailedCount) {
        this.mergeRequestDiffsFailedCount = mergeRequestDiffsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsRegistryCount(final String mergeRequestDiffsRegistryCount) {
        this.mergeRequestDiffsRegistryCount = mergeRequestDiffsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsVerificationTotalCount(final String mergeRequestDiffsVerificationTotalCount) {
        this.mergeRequestDiffsVerificationTotalCount = mergeRequestDiffsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsVerifiedCount(final String mergeRequestDiffsVerifiedCount) {
        this.mergeRequestDiffsVerifiedCount = mergeRequestDiffsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsVerificationFailedCount(final String mergeRequestDiffsVerificationFailedCount) {
        this.mergeRequestDiffsVerificationFailedCount = mergeRequestDiffsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsOldestUnsyncedTime(final String mergeRequestDiffsOldestUnsyncedTime) {
        this.mergeRequestDiffsOldestUnsyncedTime = mergeRequestDiffsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsSyncedInPercentage(final String mergeRequestDiffsSyncedInPercentage) {
        this.mergeRequestDiffsSyncedInPercentage = mergeRequestDiffsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsVerifiedInPercentage(final String mergeRequestDiffsVerifiedInPercentage) {
        this.mergeRequestDiffsVerifiedInPercentage = mergeRequestDiffsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusMerge build() {
        return new GitLabGeoSiteStatusMerge(mergeRequestDiffsCount, mergeRequestDiffsChecksumTotalCount, mergeRequestDiffsChecksummedCount, mergeRequestDiffsChecksumFailedCount, mergeRequestDiffsSyncedCount, mergeRequestDiffsFailedCount, mergeRequestDiffsRegistryCount, mergeRequestDiffsVerificationTotalCount, mergeRequestDiffsVerifiedCount, mergeRequestDiffsVerificationFailedCount, mergeRequestDiffsOldestUnsyncedTime, mergeRequestDiffsSyncedInPercentage, mergeRequestDiffsVerifiedInPercentage);
    }
}
