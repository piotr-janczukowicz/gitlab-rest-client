package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusAppearanceBuilder {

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

    private GitLabGeoNodeStatusAppearanceBuilder() {}

    public static GitLabGeoNodeStatusAppearanceBuilder builder() {
        return new GitLabGeoNodeStatusAppearanceBuilder();
    }

    public static GitLabGeoNodeStatusAppearanceBuilder builder(final GitLabGeoNodeStatusAppearance from) {
        return new GitLabGeoNodeStatusAppearanceBuilder()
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

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsCount(final String appearanceUploadsCount) {
        this.appearanceUploadsCount = appearanceUploadsCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsChecksumTotalCount(final String appearanceUploadsChecksumTotalCount) {
        this.appearanceUploadsChecksumTotalCount = appearanceUploadsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsChecksummedCount(final String appearanceUploadsChecksummedCount) {
        this.appearanceUploadsChecksummedCount = appearanceUploadsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsChecksumFailedCount(final String appearanceUploadsChecksumFailedCount) {
        this.appearanceUploadsChecksumFailedCount = appearanceUploadsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsSyncedCount(final String appearanceUploadsSyncedCount) {
        this.appearanceUploadsSyncedCount = appearanceUploadsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsFailedCount(final String appearanceUploadsFailedCount) {
        this.appearanceUploadsFailedCount = appearanceUploadsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsRegistryCount(final String appearanceUploadsRegistryCount) {
        this.appearanceUploadsRegistryCount = appearanceUploadsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsVerificationTotalCount(final String appearanceUploadsVerificationTotalCount) {
        this.appearanceUploadsVerificationTotalCount = appearanceUploadsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsVerifiedCount(final String appearanceUploadsVerifiedCount) {
        this.appearanceUploadsVerifiedCount = appearanceUploadsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsVerificationFailedCount(final String appearanceUploadsVerificationFailedCount) {
        this.appearanceUploadsVerificationFailedCount = appearanceUploadsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsOldestUnsyncedTime(final String appearanceUploadsOldestUnsyncedTime) {
        this.appearanceUploadsOldestUnsyncedTime = appearanceUploadsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsSyncedInPercentage(final String appearanceUploadsSyncedInPercentage) {
        this.appearanceUploadsSyncedInPercentage = appearanceUploadsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAppearanceBuilder appearanceUploadsVerifiedInPercentage(final String appearanceUploadsVerifiedInPercentage) {
        this.appearanceUploadsVerifiedInPercentage = appearanceUploadsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusAppearance build() {
        return new GitLabGeoNodeStatusAppearance(appearanceUploadsCount, appearanceUploadsChecksumTotalCount, appearanceUploadsChecksummedCount, appearanceUploadsChecksumFailedCount, appearanceUploadsSyncedCount, appearanceUploadsFailedCount, appearanceUploadsRegistryCount, appearanceUploadsVerificationTotalCount, appearanceUploadsVerifiedCount, appearanceUploadsVerificationFailedCount, appearanceUploadsOldestUnsyncedTime, appearanceUploadsSyncedInPercentage, appearanceUploadsVerifiedInPercentage);
    }
}
