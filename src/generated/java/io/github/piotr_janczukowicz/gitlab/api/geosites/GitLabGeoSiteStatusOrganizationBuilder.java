package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusOrganizationBuilder {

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

    private GitLabGeoSiteStatusOrganizationBuilder() {}

    public static GitLabGeoSiteStatusOrganizationBuilder builder() {
        return new GitLabGeoSiteStatusOrganizationBuilder();
    }

    public static GitLabGeoSiteStatusOrganizationBuilder builder(final GitLabGeoSiteStatusOrganization from) {
        return new GitLabGeoSiteStatusOrganizationBuilder()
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

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsCount(final String organizationDetailUploadsCount) {
        this.organizationDetailUploadsCount = organizationDetailUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsChecksumTotalCount(final String organizationDetailUploadsChecksumTotalCount) {
        this.organizationDetailUploadsChecksumTotalCount = organizationDetailUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsChecksummedCount(final String organizationDetailUploadsChecksummedCount) {
        this.organizationDetailUploadsChecksummedCount = organizationDetailUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsChecksumFailedCount(final String organizationDetailUploadsChecksumFailedCount) {
        this.organizationDetailUploadsChecksumFailedCount = organizationDetailUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsSyncedCount(final String organizationDetailUploadsSyncedCount) {
        this.organizationDetailUploadsSyncedCount = organizationDetailUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsFailedCount(final String organizationDetailUploadsFailedCount) {
        this.organizationDetailUploadsFailedCount = organizationDetailUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsRegistryCount(final String organizationDetailUploadsRegistryCount) {
        this.organizationDetailUploadsRegistryCount = organizationDetailUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsVerificationTotalCount(final String organizationDetailUploadsVerificationTotalCount) {
        this.organizationDetailUploadsVerificationTotalCount = organizationDetailUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsVerifiedCount(final String organizationDetailUploadsVerifiedCount) {
        this.organizationDetailUploadsVerifiedCount = organizationDetailUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsVerificationFailedCount(final String organizationDetailUploadsVerificationFailedCount) {
        this.organizationDetailUploadsVerificationFailedCount = organizationDetailUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsOldestUnsyncedTime(final String organizationDetailUploadsOldestUnsyncedTime) {
        this.organizationDetailUploadsOldestUnsyncedTime = organizationDetailUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsSyncedInPercentage(final String organizationDetailUploadsSyncedInPercentage) {
        this.organizationDetailUploadsSyncedInPercentage = organizationDetailUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsVerifiedInPercentage(final String organizationDetailUploadsVerifiedInPercentage) {
        this.organizationDetailUploadsVerifiedInPercentage = organizationDetailUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusOrganization build() {
        return new GitLabGeoSiteStatusOrganization(organizationDetailUploadsCount, organizationDetailUploadsChecksumTotalCount, organizationDetailUploadsChecksummedCount, organizationDetailUploadsChecksumFailedCount, organizationDetailUploadsSyncedCount, organizationDetailUploadsFailedCount, organizationDetailUploadsRegistryCount, organizationDetailUploadsVerificationTotalCount, organizationDetailUploadsVerifiedCount, organizationDetailUploadsVerificationFailedCount, organizationDetailUploadsOldestUnsyncedTime, organizationDetailUploadsSyncedInPercentage, organizationDetailUploadsVerifiedInPercentage);
    }
}
