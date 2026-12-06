package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusAppearanceBuilder {

    private String appearanceUploadsCount;
    private String appearanceUploadsChecksumTotalCount;
    private String appearanceUploadsChecksummedCount;
    private String appearanceUploadsChecksumFailedCount;
    private String appearanceUploadsSyncedCount;
    private String appearanceUploadsFailedCount;
    private String appearanceUploadsRegistryCount;
    private String appearanceUploadsVerificationTotalCount;
    private String appearanceUploadsVerifiedCount;
    private String appearanceUploadsVerificationFailedCount;
    private String appearanceUploadsOldestUnsyncedTime;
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

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsCount(final String appearanceUploadsCount) {
        this.appearanceUploadsCount = appearanceUploadsCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsChecksumTotalCount(final String appearanceUploadsChecksumTotalCount) {
        this.appearanceUploadsChecksumTotalCount = appearanceUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsChecksummedCount(final String appearanceUploadsChecksummedCount) {
        this.appearanceUploadsChecksummedCount = appearanceUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsChecksumFailedCount(final String appearanceUploadsChecksumFailedCount) {
        this.appearanceUploadsChecksumFailedCount = appearanceUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsSyncedCount(final String appearanceUploadsSyncedCount) {
        this.appearanceUploadsSyncedCount = appearanceUploadsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsFailedCount(final String appearanceUploadsFailedCount) {
        this.appearanceUploadsFailedCount = appearanceUploadsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsRegistryCount(final String appearanceUploadsRegistryCount) {
        this.appearanceUploadsRegistryCount = appearanceUploadsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsVerificationTotalCount(final String appearanceUploadsVerificationTotalCount) {
        this.appearanceUploadsVerificationTotalCount = appearanceUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsVerifiedCount(final String appearanceUploadsVerifiedCount) {
        this.appearanceUploadsVerifiedCount = appearanceUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsVerificationFailedCount(final String appearanceUploadsVerificationFailedCount) {
        this.appearanceUploadsVerificationFailedCount = appearanceUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusAppearanceBuilder appearanceUploadsOldestUnsyncedTime(final String appearanceUploadsOldestUnsyncedTime) {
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
