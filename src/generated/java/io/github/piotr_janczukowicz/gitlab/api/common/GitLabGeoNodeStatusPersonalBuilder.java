package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPersonalBuilder {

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

    private GitLabGeoNodeStatusPersonalBuilder() {}

    public static GitLabGeoNodeStatusPersonalBuilder builder() {
        return new GitLabGeoNodeStatusPersonalBuilder();
    }

    public static GitLabGeoNodeStatusPersonalBuilder builder(final GitLabGeoNodeStatusPersonal from) {
        return new GitLabGeoNodeStatusPersonalBuilder()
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

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsCount(final String personalSnippetUploadsCount) {
        this.personalSnippetUploadsCount = personalSnippetUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsChecksumTotalCount(final String personalSnippetUploadsChecksumTotalCount) {
        this.personalSnippetUploadsChecksumTotalCount = personalSnippetUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsChecksummedCount(final String personalSnippetUploadsChecksummedCount) {
        this.personalSnippetUploadsChecksummedCount = personalSnippetUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsChecksumFailedCount(final String personalSnippetUploadsChecksumFailedCount) {
        this.personalSnippetUploadsChecksumFailedCount = personalSnippetUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsSyncedCount(final String personalSnippetUploadsSyncedCount) {
        this.personalSnippetUploadsSyncedCount = personalSnippetUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsFailedCount(final String personalSnippetUploadsFailedCount) {
        this.personalSnippetUploadsFailedCount = personalSnippetUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsRegistryCount(final String personalSnippetUploadsRegistryCount) {
        this.personalSnippetUploadsRegistryCount = personalSnippetUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsVerificationTotalCount(final String personalSnippetUploadsVerificationTotalCount) {
        this.personalSnippetUploadsVerificationTotalCount = personalSnippetUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsVerifiedCount(final String personalSnippetUploadsVerifiedCount) {
        this.personalSnippetUploadsVerifiedCount = personalSnippetUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsVerificationFailedCount(final String personalSnippetUploadsVerificationFailedCount) {
        this.personalSnippetUploadsVerificationFailedCount = personalSnippetUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsOldestUnsyncedTime(final String personalSnippetUploadsOldestUnsyncedTime) {
        this.personalSnippetUploadsOldestUnsyncedTime = personalSnippetUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsSyncedInPercentage(final String personalSnippetUploadsSyncedInPercentage) {
        this.personalSnippetUploadsSyncedInPercentage = personalSnippetUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsVerifiedInPercentage(final String personalSnippetUploadsVerifiedInPercentage) {
        this.personalSnippetUploadsVerifiedInPercentage = personalSnippetUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPersonal build() {
        return new GitLabGeoNodeStatusPersonal(personalSnippetUploadsCount, personalSnippetUploadsChecksumTotalCount, personalSnippetUploadsChecksummedCount, personalSnippetUploadsChecksumFailedCount, personalSnippetUploadsSyncedCount, personalSnippetUploadsFailedCount, personalSnippetUploadsRegistryCount, personalSnippetUploadsVerificationTotalCount, personalSnippetUploadsVerifiedCount, personalSnippetUploadsVerificationFailedCount, personalSnippetUploadsOldestUnsyncedTime, personalSnippetUploadsSyncedInPercentage, personalSnippetUploadsVerifiedInPercentage);
    }
}
