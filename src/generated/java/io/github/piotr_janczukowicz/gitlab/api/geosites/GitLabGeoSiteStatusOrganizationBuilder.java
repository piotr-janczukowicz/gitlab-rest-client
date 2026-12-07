package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusOrganizationBuilder {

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

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsCount(final Integer organizationDetailUploadsCount) {
        this.organizationDetailUploadsCount = organizationDetailUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsChecksumTotalCount(final Integer organizationDetailUploadsChecksumTotalCount) {
        this.organizationDetailUploadsChecksumTotalCount = organizationDetailUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsChecksummedCount(final Integer organizationDetailUploadsChecksummedCount) {
        this.organizationDetailUploadsChecksummedCount = organizationDetailUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsChecksumFailedCount(final Integer organizationDetailUploadsChecksumFailedCount) {
        this.organizationDetailUploadsChecksumFailedCount = organizationDetailUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsSyncedCount(final Integer organizationDetailUploadsSyncedCount) {
        this.organizationDetailUploadsSyncedCount = organizationDetailUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsFailedCount(final Integer organizationDetailUploadsFailedCount) {
        this.organizationDetailUploadsFailedCount = organizationDetailUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsRegistryCount(final Integer organizationDetailUploadsRegistryCount) {
        this.organizationDetailUploadsRegistryCount = organizationDetailUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsVerificationTotalCount(final Integer organizationDetailUploadsVerificationTotalCount) {
        this.organizationDetailUploadsVerificationTotalCount = organizationDetailUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsVerifiedCount(final Integer organizationDetailUploadsVerifiedCount) {
        this.organizationDetailUploadsVerifiedCount = organizationDetailUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsVerificationFailedCount(final Integer organizationDetailUploadsVerificationFailedCount) {
        this.organizationDetailUploadsVerificationFailedCount = organizationDetailUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOrganizationBuilder organizationDetailUploadsOldestUnsyncedTime(final Integer organizationDetailUploadsOldestUnsyncedTime) {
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
