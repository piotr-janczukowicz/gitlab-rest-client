package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusMergeBuilder {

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
    private Integer mergeRequestDiffsOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsCount(final Integer mergeRequestDiffsCount) {
        this.mergeRequestDiffsCount = mergeRequestDiffsCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsChecksumTotalCount(final Integer mergeRequestDiffsChecksumTotalCount) {
        this.mergeRequestDiffsChecksumTotalCount = mergeRequestDiffsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsChecksummedCount(final Integer mergeRequestDiffsChecksummedCount) {
        this.mergeRequestDiffsChecksummedCount = mergeRequestDiffsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsChecksumFailedCount(final Integer mergeRequestDiffsChecksumFailedCount) {
        this.mergeRequestDiffsChecksumFailedCount = mergeRequestDiffsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsSyncedCount(final Integer mergeRequestDiffsSyncedCount) {
        this.mergeRequestDiffsSyncedCount = mergeRequestDiffsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsFailedCount(final Integer mergeRequestDiffsFailedCount) {
        this.mergeRequestDiffsFailedCount = mergeRequestDiffsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsRegistryCount(final Integer mergeRequestDiffsRegistryCount) {
        this.mergeRequestDiffsRegistryCount = mergeRequestDiffsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsVerificationTotalCount(final Integer mergeRequestDiffsVerificationTotalCount) {
        this.mergeRequestDiffsVerificationTotalCount = mergeRequestDiffsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsVerifiedCount(final Integer mergeRequestDiffsVerifiedCount) {
        this.mergeRequestDiffsVerifiedCount = mergeRequestDiffsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsVerificationFailedCount(final Integer mergeRequestDiffsVerificationFailedCount) {
        this.mergeRequestDiffsVerificationFailedCount = mergeRequestDiffsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusMergeBuilder mergeRequestDiffsOldestUnsyncedTime(final Integer mergeRequestDiffsOldestUnsyncedTime) {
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
