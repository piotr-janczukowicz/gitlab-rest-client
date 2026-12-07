package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusOrganizationBuilder {

    private Integer organizationDetailUploadsCount;
    private Integer organizationDetailUploadsChecksumTotalCount;
    private Integer organizationDetailUploadsChecksummedCount;
    private Integer organizationDetailUploadsChecksumFailedCount;
    private Integer organizationDetailUploadsSyncedCount;
    private Integer organizationDetailUploadsFailedCount;
    private Integer organizationDetailUploadsRegistryCount;
    private Integer organizationDetailUploadsVerificationTotalCount;
    private Integer organizationDetailUploadsVerifiedCount;
    private Integer organizationDetailUploadsVerificationFailedCount;
    private Integer organizationDetailUploadsOldestUnsyncedTime;
    private String organizationDetailUploadsSyncedInPercentage;
    private String organizationDetailUploadsVerifiedInPercentage;

    private GitLabGeoNodeStatusOrganizationBuilder() {}

    public static GitLabGeoNodeStatusOrganizationBuilder builder() {
        return new GitLabGeoNodeStatusOrganizationBuilder();
    }

    public static GitLabGeoNodeStatusOrganizationBuilder builder(final GitLabGeoNodeStatusOrganization from) {
        return new GitLabGeoNodeStatusOrganizationBuilder()
                .organizationDetailUploadsCount(from.organizationDetailUploadsCount())
                .organizationDetailUploadsChecksumTotalCount(from.organizationDetailUploadsChecksumTotalCount())
                .organizationDetailUploadsChecksummedCount(from.organizationDetailUploadsChecksummedCount())
                .organizationDetailUploadsChecksumFailedCount(from.organizationDetailUploadsChecksumFailedCount())
                .organizationDetailUploadsSyncedCount(from.organizationDetailUploadsSyncedCount())
                .organizationDetailUploadsFailedCount(from.organizationDetailUploadsFailedCount())
                .organizationDetailUploadsRegistryCount(from.organizationDetailUploadsRegistryCount())
                .organizationDetailUploadsVerificationTotalCount(from.organizationDetailUploadsVerificationTotalCount())
                .organizationDetailUploadsVerifiedCount(from.organizationDetailUploadsVerifiedCount())
                .organizationDetailUploadsVerificationFailedCount(from.organizationDetailUploadsVerificationFailedCount())
                .organizationDetailUploadsOldestUnsyncedTime(from.organizationDetailUploadsOldestUnsyncedTime())
                .organizationDetailUploadsSyncedInPercentage(from.organizationDetailUploadsSyncedInPercentage())
                .organizationDetailUploadsVerifiedInPercentage(from.organizationDetailUploadsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsCount(final Integer organizationDetailUploadsCount) {
        this.organizationDetailUploadsCount = organizationDetailUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsChecksumTotalCount(final Integer organizationDetailUploadsChecksumTotalCount) {
        this.organizationDetailUploadsChecksumTotalCount = organizationDetailUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsChecksummedCount(final Integer organizationDetailUploadsChecksummedCount) {
        this.organizationDetailUploadsChecksummedCount = organizationDetailUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsChecksumFailedCount(final Integer organizationDetailUploadsChecksumFailedCount) {
        this.organizationDetailUploadsChecksumFailedCount = organizationDetailUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsSyncedCount(final Integer organizationDetailUploadsSyncedCount) {
        this.organizationDetailUploadsSyncedCount = organizationDetailUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsFailedCount(final Integer organizationDetailUploadsFailedCount) {
        this.organizationDetailUploadsFailedCount = organizationDetailUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsRegistryCount(final Integer organizationDetailUploadsRegistryCount) {
        this.organizationDetailUploadsRegistryCount = organizationDetailUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsVerificationTotalCount(final Integer organizationDetailUploadsVerificationTotalCount) {
        this.organizationDetailUploadsVerificationTotalCount = organizationDetailUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsVerifiedCount(final Integer organizationDetailUploadsVerifiedCount) {
        this.organizationDetailUploadsVerifiedCount = organizationDetailUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsVerificationFailedCount(final Integer organizationDetailUploadsVerificationFailedCount) {
        this.organizationDetailUploadsVerificationFailedCount = organizationDetailUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsOldestUnsyncedTime(final Integer organizationDetailUploadsOldestUnsyncedTime) {
        this.organizationDetailUploadsOldestUnsyncedTime = organizationDetailUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsSyncedInPercentage(final String organizationDetailUploadsSyncedInPercentage) {
        this.organizationDetailUploadsSyncedInPercentage = organizationDetailUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsVerifiedInPercentage(final String organizationDetailUploadsVerifiedInPercentage) {
        this.organizationDetailUploadsVerifiedInPercentage = organizationDetailUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusOrganization build() {
        return new GitLabGeoNodeStatusOrganization(organizationDetailUploadsCount, organizationDetailUploadsChecksumTotalCount, organizationDetailUploadsChecksummedCount, organizationDetailUploadsChecksumFailedCount, organizationDetailUploadsSyncedCount, organizationDetailUploadsFailedCount, organizationDetailUploadsRegistryCount, organizationDetailUploadsVerificationTotalCount, organizationDetailUploadsVerifiedCount, organizationDetailUploadsVerificationFailedCount, organizationDetailUploadsOldestUnsyncedTime, organizationDetailUploadsSyncedInPercentage, organizationDetailUploadsVerifiedInPercentage);
    }
}
