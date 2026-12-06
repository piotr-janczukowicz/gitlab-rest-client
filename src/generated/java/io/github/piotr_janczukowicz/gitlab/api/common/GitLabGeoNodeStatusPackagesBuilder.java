package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPackagesBuilder {

    private String packagesDebianProjectComponentFilesCount;
    private String packagesDebianProjectComponentFilesChecksumTotalCount;
    private String packagesDebianProjectComponentFilesChecksummedCount;
    private String packagesDebianProjectComponentFilesChecksumFailedCount;
    private String packagesDebianProjectComponentFilesSyncedCount;
    private String packagesDebianProjectComponentFilesFailedCount;
    private String packagesDebianProjectComponentFilesRegistryCount;
    private String packagesDebianProjectComponentFilesVerificationTotalCount;
    private String packagesDebianProjectComponentFilesVerifiedCount;
    private String packagesDebianProjectComponentFilesVerificationFailedCount;
    private String packagesDebianProjectComponentFilesOldestUnsyncedTime;
    private String packagesHelmMetadataCachesCount;
    private String packagesHelmMetadataCachesChecksumTotalCount;
    private String packagesHelmMetadataCachesChecksummedCount;
    private String packagesHelmMetadataCachesChecksumFailedCount;
    private String packagesHelmMetadataCachesSyncedCount;
    private String packagesHelmMetadataCachesFailedCount;
    private String packagesHelmMetadataCachesRegistryCount;
    private String packagesHelmMetadataCachesVerificationTotalCount;
    private String packagesHelmMetadataCachesVerifiedCount;
    private String packagesHelmMetadataCachesVerificationFailedCount;
    private String packagesHelmMetadataCachesOldestUnsyncedTime;
    private String packagesNugetSymbolsCount;
    private String packagesNugetSymbolsChecksumTotalCount;
    private String packagesNugetSymbolsChecksummedCount;
    private String packagesNugetSymbolsChecksumFailedCount;
    private String packagesNugetSymbolsSyncedCount;
    private String packagesNugetSymbolsFailedCount;
    private String packagesNugetSymbolsRegistryCount;
    private String packagesNugetSymbolsVerificationTotalCount;
    private String packagesNugetSymbolsVerifiedCount;
    private String packagesNugetSymbolsVerificationFailedCount;
    private String packagesNugetSymbolsOldestUnsyncedTime;
    private String packagesDebianProjectComponentFilesSyncedInPercentage;
    private String packagesDebianProjectComponentFilesVerifiedInPercentage;
    private String packagesHelmMetadataCachesSyncedInPercentage;
    private String packagesHelmMetadataCachesVerifiedInPercentage;
    private String packagesNugetSymbolsSyncedInPercentage;
    private String packagesNugetSymbolsVerifiedInPercentage;

    private GitLabGeoNodeStatusPackagesBuilder() {}

    public static GitLabGeoNodeStatusPackagesBuilder builder() {
        return new GitLabGeoNodeStatusPackagesBuilder();
    }

    public static GitLabGeoNodeStatusPackagesBuilder builder(final GitLabGeoNodeStatusPackages from) {
        return new GitLabGeoNodeStatusPackagesBuilder()
                .packagesDebianProjectComponentFilesCount(from.packagesDebianProjectComponentFilesCount())
                .packagesDebianProjectComponentFilesChecksumTotalCount(from.packagesDebianProjectComponentFilesChecksumTotalCount())
                .packagesDebianProjectComponentFilesChecksummedCount(from.packagesDebianProjectComponentFilesChecksummedCount())
                .packagesDebianProjectComponentFilesChecksumFailedCount(from.packagesDebianProjectComponentFilesChecksumFailedCount())
                .packagesDebianProjectComponentFilesSyncedCount(from.packagesDebianProjectComponentFilesSyncedCount())
                .packagesDebianProjectComponentFilesFailedCount(from.packagesDebianProjectComponentFilesFailedCount())
                .packagesDebianProjectComponentFilesRegistryCount(from.packagesDebianProjectComponentFilesRegistryCount())
                .packagesDebianProjectComponentFilesVerificationTotalCount(from.packagesDebianProjectComponentFilesVerificationTotalCount())
                .packagesDebianProjectComponentFilesVerifiedCount(from.packagesDebianProjectComponentFilesVerifiedCount())
                .packagesDebianProjectComponentFilesVerificationFailedCount(from.packagesDebianProjectComponentFilesVerificationFailedCount())
                .packagesDebianProjectComponentFilesOldestUnsyncedTime(from.packagesDebianProjectComponentFilesOldestUnsyncedTime())
                .packagesHelmMetadataCachesCount(from.packagesHelmMetadataCachesCount())
                .packagesHelmMetadataCachesChecksumTotalCount(from.packagesHelmMetadataCachesChecksumTotalCount())
                .packagesHelmMetadataCachesChecksummedCount(from.packagesHelmMetadataCachesChecksummedCount())
                .packagesHelmMetadataCachesChecksumFailedCount(from.packagesHelmMetadataCachesChecksumFailedCount())
                .packagesHelmMetadataCachesSyncedCount(from.packagesHelmMetadataCachesSyncedCount())
                .packagesHelmMetadataCachesFailedCount(from.packagesHelmMetadataCachesFailedCount())
                .packagesHelmMetadataCachesRegistryCount(from.packagesHelmMetadataCachesRegistryCount())
                .packagesHelmMetadataCachesVerificationTotalCount(from.packagesHelmMetadataCachesVerificationTotalCount())
                .packagesHelmMetadataCachesVerifiedCount(from.packagesHelmMetadataCachesVerifiedCount())
                .packagesHelmMetadataCachesVerificationFailedCount(from.packagesHelmMetadataCachesVerificationFailedCount())
                .packagesHelmMetadataCachesOldestUnsyncedTime(from.packagesHelmMetadataCachesOldestUnsyncedTime())
                .packagesNugetSymbolsCount(from.packagesNugetSymbolsCount())
                .packagesNugetSymbolsChecksumTotalCount(from.packagesNugetSymbolsChecksumTotalCount())
                .packagesNugetSymbolsChecksummedCount(from.packagesNugetSymbolsChecksummedCount())
                .packagesNugetSymbolsChecksumFailedCount(from.packagesNugetSymbolsChecksumFailedCount())
                .packagesNugetSymbolsSyncedCount(from.packagesNugetSymbolsSyncedCount())
                .packagesNugetSymbolsFailedCount(from.packagesNugetSymbolsFailedCount())
                .packagesNugetSymbolsRegistryCount(from.packagesNugetSymbolsRegistryCount())
                .packagesNugetSymbolsVerificationTotalCount(from.packagesNugetSymbolsVerificationTotalCount())
                .packagesNugetSymbolsVerifiedCount(from.packagesNugetSymbolsVerifiedCount())
                .packagesNugetSymbolsVerificationFailedCount(from.packagesNugetSymbolsVerificationFailedCount())
                .packagesNugetSymbolsOldestUnsyncedTime(from.packagesNugetSymbolsOldestUnsyncedTime())
                .packagesDebianProjectComponentFilesSyncedInPercentage(from.packagesDebianProjectComponentFilesSyncedInPercentage())
                .packagesDebianProjectComponentFilesVerifiedInPercentage(from.packagesDebianProjectComponentFilesVerifiedInPercentage())
                .packagesHelmMetadataCachesSyncedInPercentage(from.packagesHelmMetadataCachesSyncedInPercentage())
                .packagesHelmMetadataCachesVerifiedInPercentage(from.packagesHelmMetadataCachesVerifiedInPercentage())
                .packagesNugetSymbolsSyncedInPercentage(from.packagesNugetSymbolsSyncedInPercentage())
                .packagesNugetSymbolsVerifiedInPercentage(from.packagesNugetSymbolsVerifiedInPercentage());
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesCount(final String packagesDebianProjectComponentFilesCount) {
        this.packagesDebianProjectComponentFilesCount = packagesDebianProjectComponentFilesCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesChecksumTotalCount(final String packagesDebianProjectComponentFilesChecksumTotalCount) {
        this.packagesDebianProjectComponentFilesChecksumTotalCount = packagesDebianProjectComponentFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesChecksummedCount(final String packagesDebianProjectComponentFilesChecksummedCount) {
        this.packagesDebianProjectComponentFilesChecksummedCount = packagesDebianProjectComponentFilesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesChecksumFailedCount(final String packagesDebianProjectComponentFilesChecksumFailedCount) {
        this.packagesDebianProjectComponentFilesChecksumFailedCount = packagesDebianProjectComponentFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesSyncedCount(final String packagesDebianProjectComponentFilesSyncedCount) {
        this.packagesDebianProjectComponentFilesSyncedCount = packagesDebianProjectComponentFilesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesFailedCount(final String packagesDebianProjectComponentFilesFailedCount) {
        this.packagesDebianProjectComponentFilesFailedCount = packagesDebianProjectComponentFilesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesRegistryCount(final String packagesDebianProjectComponentFilesRegistryCount) {
        this.packagesDebianProjectComponentFilesRegistryCount = packagesDebianProjectComponentFilesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesVerificationTotalCount(final String packagesDebianProjectComponentFilesVerificationTotalCount) {
        this.packagesDebianProjectComponentFilesVerificationTotalCount = packagesDebianProjectComponentFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesVerifiedCount(final String packagesDebianProjectComponentFilesVerifiedCount) {
        this.packagesDebianProjectComponentFilesVerifiedCount = packagesDebianProjectComponentFilesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesVerificationFailedCount(final String packagesDebianProjectComponentFilesVerificationFailedCount) {
        this.packagesDebianProjectComponentFilesVerificationFailedCount = packagesDebianProjectComponentFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesOldestUnsyncedTime(final String packagesDebianProjectComponentFilesOldestUnsyncedTime) {
        this.packagesDebianProjectComponentFilesOldestUnsyncedTime = packagesDebianProjectComponentFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesCount(final String packagesHelmMetadataCachesCount) {
        this.packagesHelmMetadataCachesCount = packagesHelmMetadataCachesCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesChecksumTotalCount(final String packagesHelmMetadataCachesChecksumTotalCount) {
        this.packagesHelmMetadataCachesChecksumTotalCount = packagesHelmMetadataCachesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesChecksummedCount(final String packagesHelmMetadataCachesChecksummedCount) {
        this.packagesHelmMetadataCachesChecksummedCount = packagesHelmMetadataCachesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesChecksumFailedCount(final String packagesHelmMetadataCachesChecksumFailedCount) {
        this.packagesHelmMetadataCachesChecksumFailedCount = packagesHelmMetadataCachesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesSyncedCount(final String packagesHelmMetadataCachesSyncedCount) {
        this.packagesHelmMetadataCachesSyncedCount = packagesHelmMetadataCachesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesFailedCount(final String packagesHelmMetadataCachesFailedCount) {
        this.packagesHelmMetadataCachesFailedCount = packagesHelmMetadataCachesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesRegistryCount(final String packagesHelmMetadataCachesRegistryCount) {
        this.packagesHelmMetadataCachesRegistryCount = packagesHelmMetadataCachesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesVerificationTotalCount(final String packagesHelmMetadataCachesVerificationTotalCount) {
        this.packagesHelmMetadataCachesVerificationTotalCount = packagesHelmMetadataCachesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesVerifiedCount(final String packagesHelmMetadataCachesVerifiedCount) {
        this.packagesHelmMetadataCachesVerifiedCount = packagesHelmMetadataCachesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesVerificationFailedCount(final String packagesHelmMetadataCachesVerificationFailedCount) {
        this.packagesHelmMetadataCachesVerificationFailedCount = packagesHelmMetadataCachesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesOldestUnsyncedTime(final String packagesHelmMetadataCachesOldestUnsyncedTime) {
        this.packagesHelmMetadataCachesOldestUnsyncedTime = packagesHelmMetadataCachesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsCount(final String packagesNugetSymbolsCount) {
        this.packagesNugetSymbolsCount = packagesNugetSymbolsCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsChecksumTotalCount(final String packagesNugetSymbolsChecksumTotalCount) {
        this.packagesNugetSymbolsChecksumTotalCount = packagesNugetSymbolsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsChecksummedCount(final String packagesNugetSymbolsChecksummedCount) {
        this.packagesNugetSymbolsChecksummedCount = packagesNugetSymbolsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsChecksumFailedCount(final String packagesNugetSymbolsChecksumFailedCount) {
        this.packagesNugetSymbolsChecksumFailedCount = packagesNugetSymbolsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsSyncedCount(final String packagesNugetSymbolsSyncedCount) {
        this.packagesNugetSymbolsSyncedCount = packagesNugetSymbolsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsFailedCount(final String packagesNugetSymbolsFailedCount) {
        this.packagesNugetSymbolsFailedCount = packagesNugetSymbolsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsRegistryCount(final String packagesNugetSymbolsRegistryCount) {
        this.packagesNugetSymbolsRegistryCount = packagesNugetSymbolsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsVerificationTotalCount(final String packagesNugetSymbolsVerificationTotalCount) {
        this.packagesNugetSymbolsVerificationTotalCount = packagesNugetSymbolsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsVerifiedCount(final String packagesNugetSymbolsVerifiedCount) {
        this.packagesNugetSymbolsVerifiedCount = packagesNugetSymbolsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsVerificationFailedCount(final String packagesNugetSymbolsVerificationFailedCount) {
        this.packagesNugetSymbolsVerificationFailedCount = packagesNugetSymbolsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsOldestUnsyncedTime(final String packagesNugetSymbolsOldestUnsyncedTime) {
        this.packagesNugetSymbolsOldestUnsyncedTime = packagesNugetSymbolsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesSyncedInPercentage(final String packagesDebianProjectComponentFilesSyncedInPercentage) {
        this.packagesDebianProjectComponentFilesSyncedInPercentage = packagesDebianProjectComponentFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesVerifiedInPercentage(final String packagesDebianProjectComponentFilesVerifiedInPercentage) {
        this.packagesDebianProjectComponentFilesVerifiedInPercentage = packagesDebianProjectComponentFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesSyncedInPercentage(final String packagesHelmMetadataCachesSyncedInPercentage) {
        this.packagesHelmMetadataCachesSyncedInPercentage = packagesHelmMetadataCachesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesVerifiedInPercentage(final String packagesHelmMetadataCachesVerifiedInPercentage) {
        this.packagesHelmMetadataCachesVerifiedInPercentage = packagesHelmMetadataCachesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsSyncedInPercentage(final String packagesNugetSymbolsSyncedInPercentage) {
        this.packagesNugetSymbolsSyncedInPercentage = packagesNugetSymbolsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsVerifiedInPercentage(final String packagesNugetSymbolsVerifiedInPercentage) {
        this.packagesNugetSymbolsVerifiedInPercentage = packagesNugetSymbolsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusPackages build() {
        return new GitLabGeoNodeStatusPackages(packagesDebianProjectComponentFilesCount, packagesDebianProjectComponentFilesChecksumTotalCount, packagesDebianProjectComponentFilesChecksummedCount, packagesDebianProjectComponentFilesChecksumFailedCount, packagesDebianProjectComponentFilesSyncedCount, packagesDebianProjectComponentFilesFailedCount, packagesDebianProjectComponentFilesRegistryCount, packagesDebianProjectComponentFilesVerificationTotalCount, packagesDebianProjectComponentFilesVerifiedCount, packagesDebianProjectComponentFilesVerificationFailedCount, packagesDebianProjectComponentFilesOldestUnsyncedTime, packagesHelmMetadataCachesCount, packagesHelmMetadataCachesChecksumTotalCount, packagesHelmMetadataCachesChecksummedCount, packagesHelmMetadataCachesChecksumFailedCount, packagesHelmMetadataCachesSyncedCount, packagesHelmMetadataCachesFailedCount, packagesHelmMetadataCachesRegistryCount, packagesHelmMetadataCachesVerificationTotalCount, packagesHelmMetadataCachesVerifiedCount, packagesHelmMetadataCachesVerificationFailedCount, packagesHelmMetadataCachesOldestUnsyncedTime, packagesNugetSymbolsCount, packagesNugetSymbolsChecksumTotalCount, packagesNugetSymbolsChecksummedCount, packagesNugetSymbolsChecksumFailedCount, packagesNugetSymbolsSyncedCount, packagesNugetSymbolsFailedCount, packagesNugetSymbolsRegistryCount, packagesNugetSymbolsVerificationTotalCount, packagesNugetSymbolsVerifiedCount, packagesNugetSymbolsVerificationFailedCount, packagesNugetSymbolsOldestUnsyncedTime, packagesDebianProjectComponentFilesSyncedInPercentage, packagesDebianProjectComponentFilesVerifiedInPercentage, packagesHelmMetadataCachesSyncedInPercentage, packagesHelmMetadataCachesVerifiedInPercentage, packagesNugetSymbolsSyncedInPercentage, packagesNugetSymbolsVerifiedInPercentage);
    }
}
