package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusCiBuilder {

    private String ciSecureFilesCount;
    private String ciSecureFilesChecksumTotalCount;
    private String ciSecureFilesChecksummedCount;
    private String ciSecureFilesChecksumFailedCount;
    private String ciSecureFilesSyncedCount;
    private String ciSecureFilesFailedCount;
    private String ciSecureFilesRegistryCount;
    private String ciSecureFilesVerificationTotalCount;
    private String ciSecureFilesVerifiedCount;
    private String ciSecureFilesVerificationFailedCount;
    private String ciSecureFilesOldestUnsyncedTime;
    private String ciSecureFilesSyncedInPercentage;
    private String ciSecureFilesVerifiedInPercentage;

    private GitLabGeoNodeStatusCiBuilder() {}

    public static GitLabGeoNodeStatusCiBuilder builder() {
        return new GitLabGeoNodeStatusCiBuilder();
    }

    public static GitLabGeoNodeStatusCiBuilder builder(final GitLabGeoNodeStatusCi from) {
        return new GitLabGeoNodeStatusCiBuilder()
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
                .ciSecureFilesOldestUnsyncedTime(from.ciSecureFilesOldestUnsyncedTime())
                .ciSecureFilesSyncedInPercentage(from.ciSecureFilesSyncedInPercentage())
                .ciSecureFilesVerifiedInPercentage(from.ciSecureFilesVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesCount(final String ciSecureFilesCount) {
        this.ciSecureFilesCount = ciSecureFilesCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesChecksumTotalCount(final String ciSecureFilesChecksumTotalCount) {
        this.ciSecureFilesChecksumTotalCount = ciSecureFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesChecksummedCount(final String ciSecureFilesChecksummedCount) {
        this.ciSecureFilesChecksummedCount = ciSecureFilesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesChecksumFailedCount(final String ciSecureFilesChecksumFailedCount) {
        this.ciSecureFilesChecksumFailedCount = ciSecureFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesSyncedCount(final String ciSecureFilesSyncedCount) {
        this.ciSecureFilesSyncedCount = ciSecureFilesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesFailedCount(final String ciSecureFilesFailedCount) {
        this.ciSecureFilesFailedCount = ciSecureFilesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesRegistryCount(final String ciSecureFilesRegistryCount) {
        this.ciSecureFilesRegistryCount = ciSecureFilesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesVerificationTotalCount(final String ciSecureFilesVerificationTotalCount) {
        this.ciSecureFilesVerificationTotalCount = ciSecureFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesVerifiedCount(final String ciSecureFilesVerifiedCount) {
        this.ciSecureFilesVerifiedCount = ciSecureFilesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesVerificationFailedCount(final String ciSecureFilesVerificationFailedCount) {
        this.ciSecureFilesVerificationFailedCount = ciSecureFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesOldestUnsyncedTime(final String ciSecureFilesOldestUnsyncedTime) {
        this.ciSecureFilesOldestUnsyncedTime = ciSecureFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesSyncedInPercentage(final String ciSecureFilesSyncedInPercentage) {
        this.ciSecureFilesSyncedInPercentage = ciSecureFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusCiBuilder ciSecureFilesVerifiedInPercentage(final String ciSecureFilesVerifiedInPercentage) {
        this.ciSecureFilesVerifiedInPercentage = ciSecureFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusCi build() {
        return new GitLabGeoNodeStatusCi(ciSecureFilesCount, ciSecureFilesChecksumTotalCount, ciSecureFilesChecksummedCount, ciSecureFilesChecksumFailedCount, ciSecureFilesSyncedCount, ciSecureFilesFailedCount, ciSecureFilesRegistryCount, ciSecureFilesVerificationTotalCount, ciSecureFilesVerifiedCount, ciSecureFilesVerificationFailedCount, ciSecureFilesOldestUnsyncedTime, ciSecureFilesSyncedInPercentage, ciSecureFilesVerifiedInPercentage);
    }
}
