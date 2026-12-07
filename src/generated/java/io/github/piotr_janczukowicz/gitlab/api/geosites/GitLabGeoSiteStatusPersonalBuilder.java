package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPersonalBuilder {

    private Integer personalSnippetUploadsCount;
    private Integer personalSnippetUploadsChecksumTotalCount;
    private Integer personalSnippetUploadsChecksummedCount;
    private Integer personalSnippetUploadsChecksumFailedCount;
    private Integer personalSnippetUploadsSyncedCount;
    private Integer personalSnippetUploadsFailedCount;
    private Integer personalSnippetUploadsRegistryCount;
    private Integer personalSnippetUploadsVerificationTotalCount;
    private Integer personalSnippetUploadsVerifiedCount;
    private Integer personalSnippetUploadsVerificationFailedCount;
    private Integer personalSnippetUploadsOldestUnsyncedTime;
    private String personalSnippetUploadsSyncedInPercentage;
    private String personalSnippetUploadsVerifiedInPercentage;

    private GitLabGeoSiteStatusPersonalBuilder() {}

    public static GitLabGeoSiteStatusPersonalBuilder builder() {
        return new GitLabGeoSiteStatusPersonalBuilder();
    }

    public static GitLabGeoSiteStatusPersonalBuilder builder(final GitLabGeoSiteStatusPersonal from) {
        return new GitLabGeoSiteStatusPersonalBuilder()
                .personalSnippetUploadsCount(from.personalSnippetUploadsCount())
                .personalSnippetUploadsChecksumTotalCount(from.personalSnippetUploadsChecksumTotalCount())
                .personalSnippetUploadsChecksummedCount(from.personalSnippetUploadsChecksummedCount())
                .personalSnippetUploadsChecksumFailedCount(from.personalSnippetUploadsChecksumFailedCount())
                .personalSnippetUploadsSyncedCount(from.personalSnippetUploadsSyncedCount())
                .personalSnippetUploadsFailedCount(from.personalSnippetUploadsFailedCount())
                .personalSnippetUploadsRegistryCount(from.personalSnippetUploadsRegistryCount())
                .personalSnippetUploadsVerificationTotalCount(from.personalSnippetUploadsVerificationTotalCount())
                .personalSnippetUploadsVerifiedCount(from.personalSnippetUploadsVerifiedCount())
                .personalSnippetUploadsVerificationFailedCount(from.personalSnippetUploadsVerificationFailedCount())
                .personalSnippetUploadsOldestUnsyncedTime(from.personalSnippetUploadsOldestUnsyncedTime())
                .personalSnippetUploadsSyncedInPercentage(from.personalSnippetUploadsSyncedInPercentage())
                .personalSnippetUploadsVerifiedInPercentage(from.personalSnippetUploadsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsCount(final Integer personalSnippetUploadsCount) {
        this.personalSnippetUploadsCount = personalSnippetUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsChecksumTotalCount(final Integer personalSnippetUploadsChecksumTotalCount) {
        this.personalSnippetUploadsChecksumTotalCount = personalSnippetUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsChecksummedCount(final Integer personalSnippetUploadsChecksummedCount) {
        this.personalSnippetUploadsChecksummedCount = personalSnippetUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsChecksumFailedCount(final Integer personalSnippetUploadsChecksumFailedCount) {
        this.personalSnippetUploadsChecksumFailedCount = personalSnippetUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsSyncedCount(final Integer personalSnippetUploadsSyncedCount) {
        this.personalSnippetUploadsSyncedCount = personalSnippetUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsFailedCount(final Integer personalSnippetUploadsFailedCount) {
        this.personalSnippetUploadsFailedCount = personalSnippetUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsRegistryCount(final Integer personalSnippetUploadsRegistryCount) {
        this.personalSnippetUploadsRegistryCount = personalSnippetUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsVerificationTotalCount(final Integer personalSnippetUploadsVerificationTotalCount) {
        this.personalSnippetUploadsVerificationTotalCount = personalSnippetUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsVerifiedCount(final Integer personalSnippetUploadsVerifiedCount) {
        this.personalSnippetUploadsVerifiedCount = personalSnippetUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsVerificationFailedCount(final Integer personalSnippetUploadsVerificationFailedCount) {
        this.personalSnippetUploadsVerificationFailedCount = personalSnippetUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsOldestUnsyncedTime(final Integer personalSnippetUploadsOldestUnsyncedTime) {
        this.personalSnippetUploadsOldestUnsyncedTime = personalSnippetUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsSyncedInPercentage(final String personalSnippetUploadsSyncedInPercentage) {
        this.personalSnippetUploadsSyncedInPercentage = personalSnippetUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsVerifiedInPercentage(final String personalSnippetUploadsVerifiedInPercentage) {
        this.personalSnippetUploadsVerifiedInPercentage = personalSnippetUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPersonal build() {
        return new GitLabGeoSiteStatusPersonal(personalSnippetUploadsCount, personalSnippetUploadsChecksumTotalCount, personalSnippetUploadsChecksummedCount, personalSnippetUploadsChecksumFailedCount, personalSnippetUploadsSyncedCount, personalSnippetUploadsFailedCount, personalSnippetUploadsRegistryCount, personalSnippetUploadsVerificationTotalCount, personalSnippetUploadsVerifiedCount, personalSnippetUploadsVerificationFailedCount, personalSnippetUploadsOldestUnsyncedTime, personalSnippetUploadsSyncedInPercentage, personalSnippetUploadsVerifiedInPercentage);
    }
}
