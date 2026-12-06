package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusOrganizationBuilder {

    private String organizationDetailUploadsCount;
    private String organizationDetailUploadsChecksumTotalCount;
    private String organizationDetailUploadsChecksummedCount;
    private String organizationDetailUploadsChecksumFailedCount;
    private String organizationDetailUploadsSyncedCount;
    private String organizationDetailUploadsFailedCount;
    private String organizationDetailUploadsRegistryCount;
    private String organizationDetailUploadsVerificationTotalCount;
    private String organizationDetailUploadsVerifiedCount;
    private String organizationDetailUploadsVerificationFailedCount;
    private String organizationDetailUploadsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsCount(final String organizationDetailUploadsCount) {
        this.organizationDetailUploadsCount = organizationDetailUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsChecksumTotalCount(final String organizationDetailUploadsChecksumTotalCount) {
        this.organizationDetailUploadsChecksumTotalCount = organizationDetailUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsChecksummedCount(final String organizationDetailUploadsChecksummedCount) {
        this.organizationDetailUploadsChecksummedCount = organizationDetailUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsChecksumFailedCount(final String organizationDetailUploadsChecksumFailedCount) {
        this.organizationDetailUploadsChecksumFailedCount = organizationDetailUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsSyncedCount(final String organizationDetailUploadsSyncedCount) {
        this.organizationDetailUploadsSyncedCount = organizationDetailUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsFailedCount(final String organizationDetailUploadsFailedCount) {
        this.organizationDetailUploadsFailedCount = organizationDetailUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsRegistryCount(final String organizationDetailUploadsRegistryCount) {
        this.organizationDetailUploadsRegistryCount = organizationDetailUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsVerificationTotalCount(final String organizationDetailUploadsVerificationTotalCount) {
        this.organizationDetailUploadsVerificationTotalCount = organizationDetailUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsVerifiedCount(final String organizationDetailUploadsVerifiedCount) {
        this.organizationDetailUploadsVerifiedCount = organizationDetailUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsVerificationFailedCount(final String organizationDetailUploadsVerificationFailedCount) {
        this.organizationDetailUploadsVerificationFailedCount = organizationDetailUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOrganizationBuilder organizationDetailUploadsOldestUnsyncedTime(final String organizationDetailUploadsOldestUnsyncedTime) {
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
