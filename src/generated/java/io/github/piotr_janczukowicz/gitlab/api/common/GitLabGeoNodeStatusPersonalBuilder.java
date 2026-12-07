package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPersonalBuilder {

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

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsCount(final Integer personalSnippetUploadsCount) {
        this.personalSnippetUploadsCount = personalSnippetUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsChecksumTotalCount(final Integer personalSnippetUploadsChecksumTotalCount) {
        this.personalSnippetUploadsChecksumTotalCount = personalSnippetUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsChecksummedCount(final Integer personalSnippetUploadsChecksummedCount) {
        this.personalSnippetUploadsChecksummedCount = personalSnippetUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsChecksumFailedCount(final Integer personalSnippetUploadsChecksumFailedCount) {
        this.personalSnippetUploadsChecksumFailedCount = personalSnippetUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsSyncedCount(final Integer personalSnippetUploadsSyncedCount) {
        this.personalSnippetUploadsSyncedCount = personalSnippetUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsFailedCount(final Integer personalSnippetUploadsFailedCount) {
        this.personalSnippetUploadsFailedCount = personalSnippetUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsRegistryCount(final Integer personalSnippetUploadsRegistryCount) {
        this.personalSnippetUploadsRegistryCount = personalSnippetUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsVerificationTotalCount(final Integer personalSnippetUploadsVerificationTotalCount) {
        this.personalSnippetUploadsVerificationTotalCount = personalSnippetUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsVerifiedCount(final Integer personalSnippetUploadsVerifiedCount) {
        this.personalSnippetUploadsVerifiedCount = personalSnippetUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsVerificationFailedCount(final Integer personalSnippetUploadsVerificationFailedCount) {
        this.personalSnippetUploadsVerificationFailedCount = personalSnippetUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPersonalBuilder personalSnippetUploadsOldestUnsyncedTime(final Integer personalSnippetUploadsOldestUnsyncedTime) {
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
