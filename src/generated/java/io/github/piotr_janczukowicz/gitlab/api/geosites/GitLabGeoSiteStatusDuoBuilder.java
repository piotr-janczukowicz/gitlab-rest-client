package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusDuoBuilder {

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

    private GitLabGeoSiteStatusDuoBuilder() {}

    public static GitLabGeoSiteStatusDuoBuilder builder() {
        return new GitLabGeoSiteStatusDuoBuilder();
    }

    public static GitLabGeoSiteStatusDuoBuilder builder(final GitLabGeoSiteStatusDuo from) {
        return new GitLabGeoSiteStatusDuoBuilder()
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

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesCount(final Integer duoWorkflowsSessionFilesCount) {
        this.duoWorkflowsSessionFilesCount = duoWorkflowsSessionFilesCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesChecksumTotalCount(final Integer duoWorkflowsSessionFilesChecksumTotalCount) {
        this.duoWorkflowsSessionFilesChecksumTotalCount = duoWorkflowsSessionFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesChecksummedCount(final Integer duoWorkflowsSessionFilesChecksummedCount) {
        this.duoWorkflowsSessionFilesChecksummedCount = duoWorkflowsSessionFilesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesChecksumFailedCount(final Integer duoWorkflowsSessionFilesChecksumFailedCount) {
        this.duoWorkflowsSessionFilesChecksumFailedCount = duoWorkflowsSessionFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesSyncedCount(final Integer duoWorkflowsSessionFilesSyncedCount) {
        this.duoWorkflowsSessionFilesSyncedCount = duoWorkflowsSessionFilesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesFailedCount(final Integer duoWorkflowsSessionFilesFailedCount) {
        this.duoWorkflowsSessionFilesFailedCount = duoWorkflowsSessionFilesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesRegistryCount(final Integer duoWorkflowsSessionFilesRegistryCount) {
        this.duoWorkflowsSessionFilesRegistryCount = duoWorkflowsSessionFilesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesVerificationTotalCount(final Integer duoWorkflowsSessionFilesVerificationTotalCount) {
        this.duoWorkflowsSessionFilesVerificationTotalCount = duoWorkflowsSessionFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesVerifiedCount(final Integer duoWorkflowsSessionFilesVerifiedCount) {
        this.duoWorkflowsSessionFilesVerifiedCount = duoWorkflowsSessionFilesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesVerificationFailedCount(final Integer duoWorkflowsSessionFilesVerificationFailedCount) {
        this.duoWorkflowsSessionFilesVerificationFailedCount = duoWorkflowsSessionFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesOldestUnsyncedTime(final Integer duoWorkflowsSessionFilesOldestUnsyncedTime) {
        this.duoWorkflowsSessionFilesOldestUnsyncedTime = duoWorkflowsSessionFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesSyncedInPercentage(final String duoWorkflowsSessionFilesSyncedInPercentage) {
        this.duoWorkflowsSessionFilesSyncedInPercentage = duoWorkflowsSessionFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDuoBuilder duoWorkflowsSessionFilesVerifiedInPercentage(final String duoWorkflowsSessionFilesVerifiedInPercentage) {
        this.duoWorkflowsSessionFilesVerifiedInPercentage = duoWorkflowsSessionFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusDuo build() {
        return new GitLabGeoSiteStatusDuo(duoWorkflowsSessionFilesCount, duoWorkflowsSessionFilesChecksumTotalCount, duoWorkflowsSessionFilesChecksummedCount, duoWorkflowsSessionFilesChecksumFailedCount, duoWorkflowsSessionFilesSyncedCount, duoWorkflowsSessionFilesFailedCount, duoWorkflowsSessionFilesRegistryCount, duoWorkflowsSessionFilesVerificationTotalCount, duoWorkflowsSessionFilesVerifiedCount, duoWorkflowsSessionFilesVerificationFailedCount, duoWorkflowsSessionFilesOldestUnsyncedTime, duoWorkflowsSessionFilesSyncedInPercentage, duoWorkflowsSessionFilesVerifiedInPercentage);
    }
}
