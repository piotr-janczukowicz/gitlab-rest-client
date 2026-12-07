package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusCiBuilder {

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
    private Integer ciSecureFilesOldestUnsyncedTime;
    private String ciSecureFilesSyncedInPercentage;
    private String ciSecureFilesVerifiedInPercentage;

    private GitLabGeoSiteStatusCiBuilder() {}

    public static GitLabGeoSiteStatusCiBuilder builder() {
        return new GitLabGeoSiteStatusCiBuilder();
    }

    public static GitLabGeoSiteStatusCiBuilder builder(final GitLabGeoSiteStatusCi from) {
        return new GitLabGeoSiteStatusCiBuilder()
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

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesCount(final Integer ciSecureFilesCount) {
        this.ciSecureFilesCount = ciSecureFilesCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesChecksumTotalCount(final Integer ciSecureFilesChecksumTotalCount) {
        this.ciSecureFilesChecksumTotalCount = ciSecureFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesChecksummedCount(final Integer ciSecureFilesChecksummedCount) {
        this.ciSecureFilesChecksummedCount = ciSecureFilesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesChecksumFailedCount(final Integer ciSecureFilesChecksumFailedCount) {
        this.ciSecureFilesChecksumFailedCount = ciSecureFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesSyncedCount(final Integer ciSecureFilesSyncedCount) {
        this.ciSecureFilesSyncedCount = ciSecureFilesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesFailedCount(final Integer ciSecureFilesFailedCount) {
        this.ciSecureFilesFailedCount = ciSecureFilesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesRegistryCount(final Integer ciSecureFilesRegistryCount) {
        this.ciSecureFilesRegistryCount = ciSecureFilesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesVerificationTotalCount(final Integer ciSecureFilesVerificationTotalCount) {
        this.ciSecureFilesVerificationTotalCount = ciSecureFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesVerifiedCount(final Integer ciSecureFilesVerifiedCount) {
        this.ciSecureFilesVerifiedCount = ciSecureFilesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesVerificationFailedCount(final Integer ciSecureFilesVerificationFailedCount) {
        this.ciSecureFilesVerificationFailedCount = ciSecureFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesOldestUnsyncedTime(final Integer ciSecureFilesOldestUnsyncedTime) {
        this.ciSecureFilesOldestUnsyncedTime = ciSecureFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesSyncedInPercentage(final String ciSecureFilesSyncedInPercentage) {
        this.ciSecureFilesSyncedInPercentage = ciSecureFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusCiBuilder ciSecureFilesVerifiedInPercentage(final String ciSecureFilesVerifiedInPercentage) {
        this.ciSecureFilesVerifiedInPercentage = ciSecureFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusCi build() {
        return new GitLabGeoSiteStatusCi(ciSecureFilesCount, ciSecureFilesChecksumTotalCount, ciSecureFilesChecksummedCount, ciSecureFilesChecksumFailedCount, ciSecureFilesSyncedCount, ciSecureFilesFailedCount, ciSecureFilesRegistryCount, ciSecureFilesVerificationTotalCount, ciSecureFilesVerifiedCount, ciSecureFilesVerificationFailedCount, ciSecureFilesOldestUnsyncedTime, ciSecureFilesSyncedInPercentage, ciSecureFilesVerifiedInPercentage);
    }
}
