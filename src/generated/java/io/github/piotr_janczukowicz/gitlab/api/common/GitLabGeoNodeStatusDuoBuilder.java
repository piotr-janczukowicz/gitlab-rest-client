package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusDuoBuilder {

    private Integer duoWorkflowsSessionFilesCount;
    private Integer duoWorkflowsSessionFilesChecksumTotalCount;
    private Integer duoWorkflowsSessionFilesChecksummedCount;
    private Integer duoWorkflowsSessionFilesChecksumFailedCount;
    private Integer duoWorkflowsSessionFilesSyncedCount;
    private Integer duoWorkflowsSessionFilesFailedCount;
    private Integer duoWorkflowsSessionFilesRegistryCount;
    private Integer duoWorkflowsSessionFilesVerificationTotalCount;
    private Integer duoWorkflowsSessionFilesVerifiedCount;
    private Integer duoWorkflowsSessionFilesVerificationFailedCount;
    private Integer duoWorkflowsSessionFilesOldestUnsyncedTime;
    private String duoWorkflowsSessionFilesSyncedInPercentage;
    private String duoWorkflowsSessionFilesVerifiedInPercentage;

    private GitLabGeoNodeStatusDuoBuilder() {}

    public static GitLabGeoNodeStatusDuoBuilder builder() {
        return new GitLabGeoNodeStatusDuoBuilder();
    }

    public static GitLabGeoNodeStatusDuoBuilder builder(final GitLabGeoNodeStatusDuo from) {
        return new GitLabGeoNodeStatusDuoBuilder()
                .duoWorkflowsSessionFilesCount(from.duoWorkflowsSessionFilesCount())
                .duoWorkflowsSessionFilesChecksumTotalCount(from.duoWorkflowsSessionFilesChecksumTotalCount())
                .duoWorkflowsSessionFilesChecksummedCount(from.duoWorkflowsSessionFilesChecksummedCount())
                .duoWorkflowsSessionFilesChecksumFailedCount(from.duoWorkflowsSessionFilesChecksumFailedCount())
                .duoWorkflowsSessionFilesSyncedCount(from.duoWorkflowsSessionFilesSyncedCount())
                .duoWorkflowsSessionFilesFailedCount(from.duoWorkflowsSessionFilesFailedCount())
                .duoWorkflowsSessionFilesRegistryCount(from.duoWorkflowsSessionFilesRegistryCount())
                .duoWorkflowsSessionFilesVerificationTotalCount(from.duoWorkflowsSessionFilesVerificationTotalCount())
                .duoWorkflowsSessionFilesVerifiedCount(from.duoWorkflowsSessionFilesVerifiedCount())
                .duoWorkflowsSessionFilesVerificationFailedCount(from.duoWorkflowsSessionFilesVerificationFailedCount())
                .duoWorkflowsSessionFilesOldestUnsyncedTime(from.duoWorkflowsSessionFilesOldestUnsyncedTime())
                .duoWorkflowsSessionFilesSyncedInPercentage(from.duoWorkflowsSessionFilesSyncedInPercentage())
                .duoWorkflowsSessionFilesVerifiedInPercentage(from.duoWorkflowsSessionFilesVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesCount(final Integer duoWorkflowsSessionFilesCount) {
        this.duoWorkflowsSessionFilesCount = duoWorkflowsSessionFilesCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesChecksumTotalCount(final Integer duoWorkflowsSessionFilesChecksumTotalCount) {
        this.duoWorkflowsSessionFilesChecksumTotalCount = duoWorkflowsSessionFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesChecksummedCount(final Integer duoWorkflowsSessionFilesChecksummedCount) {
        this.duoWorkflowsSessionFilesChecksummedCount = duoWorkflowsSessionFilesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesChecksumFailedCount(final Integer duoWorkflowsSessionFilesChecksumFailedCount) {
        this.duoWorkflowsSessionFilesChecksumFailedCount = duoWorkflowsSessionFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesSyncedCount(final Integer duoWorkflowsSessionFilesSyncedCount) {
        this.duoWorkflowsSessionFilesSyncedCount = duoWorkflowsSessionFilesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesFailedCount(final Integer duoWorkflowsSessionFilesFailedCount) {
        this.duoWorkflowsSessionFilesFailedCount = duoWorkflowsSessionFilesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesRegistryCount(final Integer duoWorkflowsSessionFilesRegistryCount) {
        this.duoWorkflowsSessionFilesRegistryCount = duoWorkflowsSessionFilesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesVerificationTotalCount(final Integer duoWorkflowsSessionFilesVerificationTotalCount) {
        this.duoWorkflowsSessionFilesVerificationTotalCount = duoWorkflowsSessionFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesVerifiedCount(final Integer duoWorkflowsSessionFilesVerifiedCount) {
        this.duoWorkflowsSessionFilesVerifiedCount = duoWorkflowsSessionFilesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesVerificationFailedCount(final Integer duoWorkflowsSessionFilesVerificationFailedCount) {
        this.duoWorkflowsSessionFilesVerificationFailedCount = duoWorkflowsSessionFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesOldestUnsyncedTime(final Integer duoWorkflowsSessionFilesOldestUnsyncedTime) {
        this.duoWorkflowsSessionFilesOldestUnsyncedTime = duoWorkflowsSessionFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesSyncedInPercentage(final String duoWorkflowsSessionFilesSyncedInPercentage) {
        this.duoWorkflowsSessionFilesSyncedInPercentage = duoWorkflowsSessionFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDuoBuilder duoWorkflowsSessionFilesVerifiedInPercentage(final String duoWorkflowsSessionFilesVerifiedInPercentage) {
        this.duoWorkflowsSessionFilesVerifiedInPercentage = duoWorkflowsSessionFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusDuo build() {
        return new GitLabGeoNodeStatusDuo(duoWorkflowsSessionFilesCount, duoWorkflowsSessionFilesChecksumTotalCount, duoWorkflowsSessionFilesChecksummedCount, duoWorkflowsSessionFilesChecksumFailedCount, duoWorkflowsSessionFilesSyncedCount, duoWorkflowsSessionFilesFailedCount, duoWorkflowsSessionFilesRegistryCount, duoWorkflowsSessionFilesVerificationTotalCount, duoWorkflowsSessionFilesVerifiedCount, duoWorkflowsSessionFilesVerificationFailedCount, duoWorkflowsSessionFilesOldestUnsyncedTime, duoWorkflowsSessionFilesSyncedInPercentage, duoWorkflowsSessionFilesVerifiedInPercentage);
    }
}
