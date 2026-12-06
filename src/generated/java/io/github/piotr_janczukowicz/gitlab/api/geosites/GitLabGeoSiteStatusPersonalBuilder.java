package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPersonalBuilder {

    private String personalSnippetUploadsCount;
    private String personalSnippetUploadsChecksumTotalCount;
    private String personalSnippetUploadsChecksummedCount;
    private String personalSnippetUploadsChecksumFailedCount;
    private String personalSnippetUploadsSyncedCount;
    private String personalSnippetUploadsFailedCount;
    private String personalSnippetUploadsRegistryCount;
    private String personalSnippetUploadsVerificationTotalCount;
    private String personalSnippetUploadsVerifiedCount;
    private String personalSnippetUploadsVerificationFailedCount;
    private String personalSnippetUploadsOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsCount(final String personalSnippetUploadsCount) {
        this.personalSnippetUploadsCount = personalSnippetUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsChecksumTotalCount(final String personalSnippetUploadsChecksumTotalCount) {
        this.personalSnippetUploadsChecksumTotalCount = personalSnippetUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsChecksummedCount(final String personalSnippetUploadsChecksummedCount) {
        this.personalSnippetUploadsChecksummedCount = personalSnippetUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsChecksumFailedCount(final String personalSnippetUploadsChecksumFailedCount) {
        this.personalSnippetUploadsChecksumFailedCount = personalSnippetUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsSyncedCount(final String personalSnippetUploadsSyncedCount) {
        this.personalSnippetUploadsSyncedCount = personalSnippetUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsFailedCount(final String personalSnippetUploadsFailedCount) {
        this.personalSnippetUploadsFailedCount = personalSnippetUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsRegistryCount(final String personalSnippetUploadsRegistryCount) {
        this.personalSnippetUploadsRegistryCount = personalSnippetUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsVerificationTotalCount(final String personalSnippetUploadsVerificationTotalCount) {
        this.personalSnippetUploadsVerificationTotalCount = personalSnippetUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsVerifiedCount(final String personalSnippetUploadsVerifiedCount) {
        this.personalSnippetUploadsVerifiedCount = personalSnippetUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsVerificationFailedCount(final String personalSnippetUploadsVerificationFailedCount) {
        this.personalSnippetUploadsVerificationFailedCount = personalSnippetUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPersonalBuilder personalSnippetUploadsOldestUnsyncedTime(final String personalSnippetUploadsOldestUnsyncedTime) {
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
