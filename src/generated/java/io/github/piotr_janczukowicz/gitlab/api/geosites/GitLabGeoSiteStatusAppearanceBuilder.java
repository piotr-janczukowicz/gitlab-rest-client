package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAppearanceBuilder {

    private Integer appearanceUploadsCount;
    private Integer appearanceUploadsChecksumTotalCount;
    private Integer appearanceUploadsChecksummedCount;
    private Integer appearanceUploadsChecksumFailedCount;
    private Integer appearanceUploadsSyncedCount;
    private Integer appearanceUploadsFailedCount;
    private Integer appearanceUploadsRegistryCount;
    private Integer appearanceUploadsVerificationTotalCount;
    private Integer appearanceUploadsVerifiedCount;
    private Integer appearanceUploadsVerificationFailedCount;
    private Integer appearanceUploadsOldestUnsyncedTime;
    private String appearanceUploadsSyncedInPercentage;
    private String appearanceUploadsVerifiedInPercentage;

    private GitLabGeoSiteStatusAppearanceBuilder() {}

    public static GitLabGeoSiteStatusAppearanceBuilder builder() {
        return new GitLabGeoSiteStatusAppearanceBuilder();
    }

    public static GitLabGeoSiteStatusAppearanceBuilder builder(final GitLabGeoSiteStatusAppearance from) {
        return new GitLabGeoSiteStatusAppearanceBuilder()
                .appearanceUploadsCount(from.appearanceUploadsCount())
                .appearanceUploadsChecksumTotalCount(from.appearanceUploadsChecksumTotalCount())
                .appearanceUploadsChecksummedCount(from.appearanceUploadsChecksummedCount())
                .appearanceUploadsChecksumFailedCount(from.appearanceUploadsChecksumFailedCount())
                .appearanceUploadsSyncedCount(from.appearanceUploadsSyncedCount())
                .appearanceUploadsFailedCount(from.appearanceUploadsFailedCount())
                .appearanceUploadsRegistryCount(from.appearanceUploadsRegistryCount())
                .appearanceUploadsVerificationTotalCount(from.appearanceUploadsVerificationTotalCount())
                .appearanceUploadsVerifiedCount(from.appearanceUploadsVerifiedCount())
                .appearanceUploadsVerificationFailedCount(from.appearanceUploadsVerificationFailedCount())
                .appearanceUploadsOldestUnsyncedTime(from.appearanceUploadsOldestUnsyncedTime())
                .appearanceUploadsSyncedInPercentage(from.appearanceUploadsSyncedInPercentage())
                .appearanceUploadsVerifiedInPercentage(from.appearanceUploadsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsCount(final Integer appearanceUploadsCount) {
        this.appearanceUploadsCount = appearanceUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsChecksumTotalCount(final Integer appearanceUploadsChecksumTotalCount) {
        this.appearanceUploadsChecksumTotalCount = appearanceUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsChecksummedCount(final Integer appearanceUploadsChecksummedCount) {
        this.appearanceUploadsChecksummedCount = appearanceUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsChecksumFailedCount(final Integer appearanceUploadsChecksumFailedCount) {
        this.appearanceUploadsChecksumFailedCount = appearanceUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsSyncedCount(final Integer appearanceUploadsSyncedCount) {
        this.appearanceUploadsSyncedCount = appearanceUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsFailedCount(final Integer appearanceUploadsFailedCount) {
        this.appearanceUploadsFailedCount = appearanceUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsRegistryCount(final Integer appearanceUploadsRegistryCount) {
        this.appearanceUploadsRegistryCount = appearanceUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsVerificationTotalCount(final Integer appearanceUploadsVerificationTotalCount) {
        this.appearanceUploadsVerificationTotalCount = appearanceUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsVerifiedCount(final Integer appearanceUploadsVerifiedCount) {
        this.appearanceUploadsVerifiedCount = appearanceUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsVerificationFailedCount(final Integer appearanceUploadsVerificationFailedCount) {
        this.appearanceUploadsVerificationFailedCount = appearanceUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsOldestUnsyncedTime(final Integer appearanceUploadsOldestUnsyncedTime) {
        this.appearanceUploadsOldestUnsyncedTime = appearanceUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsSyncedInPercentage(final String appearanceUploadsSyncedInPercentage) {
        this.appearanceUploadsSyncedInPercentage = appearanceUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsVerifiedInPercentage(final String appearanceUploadsVerifiedInPercentage) {
        this.appearanceUploadsVerifiedInPercentage = appearanceUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusAppearance build() {
        return new GitLabGeoSiteStatusAppearance(appearanceUploadsCount, appearanceUploadsChecksumTotalCount, appearanceUploadsChecksummedCount, appearanceUploadsChecksumFailedCount, appearanceUploadsSyncedCount, appearanceUploadsFailedCount, appearanceUploadsRegistryCount, appearanceUploadsVerificationTotalCount, appearanceUploadsVerifiedCount, appearanceUploadsVerificationFailedCount, appearanceUploadsOldestUnsyncedTime, appearanceUploadsSyncedInPercentage, appearanceUploadsVerifiedInPercentage);
    }
}
