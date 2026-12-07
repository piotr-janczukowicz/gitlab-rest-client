package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusPackagesBuilder {

    private Integer packagesDebianProjectComponentFilesCount;
    private Integer packagesDebianProjectComponentFilesChecksumTotalCount;
    private Integer packagesDebianProjectComponentFilesChecksummedCount;
    private Integer packagesDebianProjectComponentFilesChecksumFailedCount;
    private Integer packagesDebianProjectComponentFilesSyncedCount;
    private Integer packagesDebianProjectComponentFilesFailedCount;
    private Integer packagesDebianProjectComponentFilesRegistryCount;
    private Integer packagesDebianProjectComponentFilesVerificationTotalCount;
    private Integer packagesDebianProjectComponentFilesVerifiedCount;
    private Integer packagesDebianProjectComponentFilesVerificationFailedCount;
    private Integer packagesDebianProjectComponentFilesOldestUnsyncedTime;
    private Integer packagesHelmMetadataCachesCount;
    private Integer packagesHelmMetadataCachesChecksumTotalCount;
    private Integer packagesHelmMetadataCachesChecksummedCount;
    private Integer packagesHelmMetadataCachesChecksumFailedCount;
    private Integer packagesHelmMetadataCachesSyncedCount;
    private Integer packagesHelmMetadataCachesFailedCount;
    private Integer packagesHelmMetadataCachesRegistryCount;
    private Integer packagesHelmMetadataCachesVerificationTotalCount;
    private Integer packagesHelmMetadataCachesVerifiedCount;
    private Integer packagesHelmMetadataCachesVerificationFailedCount;
    private Integer packagesHelmMetadataCachesOldestUnsyncedTime;
    private Integer packagesNugetSymbolsCount;
    private Integer packagesNugetSymbolsChecksumTotalCount;
    private Integer packagesNugetSymbolsChecksummedCount;
    private Integer packagesNugetSymbolsChecksumFailedCount;
    private Integer packagesNugetSymbolsSyncedCount;
    private Integer packagesNugetSymbolsFailedCount;
    private Integer packagesNugetSymbolsRegistryCount;
    private Integer packagesNugetSymbolsVerificationTotalCount;
    private Integer packagesNugetSymbolsVerifiedCount;
    private Integer packagesNugetSymbolsVerificationFailedCount;
    private Integer packagesNugetSymbolsOldestUnsyncedTime;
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

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesCount(final Integer packagesDebianProjectComponentFilesCount) {
        this.packagesDebianProjectComponentFilesCount = packagesDebianProjectComponentFilesCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesChecksumTotalCount(final Integer packagesDebianProjectComponentFilesChecksumTotalCount) {
        this.packagesDebianProjectComponentFilesChecksumTotalCount = packagesDebianProjectComponentFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesChecksummedCount(final Integer packagesDebianProjectComponentFilesChecksummedCount) {
        this.packagesDebianProjectComponentFilesChecksummedCount = packagesDebianProjectComponentFilesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesChecksumFailedCount(final Integer packagesDebianProjectComponentFilesChecksumFailedCount) {
        this.packagesDebianProjectComponentFilesChecksumFailedCount = packagesDebianProjectComponentFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesSyncedCount(final Integer packagesDebianProjectComponentFilesSyncedCount) {
        this.packagesDebianProjectComponentFilesSyncedCount = packagesDebianProjectComponentFilesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesFailedCount(final Integer packagesDebianProjectComponentFilesFailedCount) {
        this.packagesDebianProjectComponentFilesFailedCount = packagesDebianProjectComponentFilesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesRegistryCount(final Integer packagesDebianProjectComponentFilesRegistryCount) {
        this.packagesDebianProjectComponentFilesRegistryCount = packagesDebianProjectComponentFilesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesVerificationTotalCount(final Integer packagesDebianProjectComponentFilesVerificationTotalCount) {
        this.packagesDebianProjectComponentFilesVerificationTotalCount = packagesDebianProjectComponentFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesVerifiedCount(final Integer packagesDebianProjectComponentFilesVerifiedCount) {
        this.packagesDebianProjectComponentFilesVerifiedCount = packagesDebianProjectComponentFilesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesVerificationFailedCount(final Integer packagesDebianProjectComponentFilesVerificationFailedCount) {
        this.packagesDebianProjectComponentFilesVerificationFailedCount = packagesDebianProjectComponentFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesDebianProjectComponentFilesOldestUnsyncedTime(final Integer packagesDebianProjectComponentFilesOldestUnsyncedTime) {
        this.packagesDebianProjectComponentFilesOldestUnsyncedTime = packagesDebianProjectComponentFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesCount(final Integer packagesHelmMetadataCachesCount) {
        this.packagesHelmMetadataCachesCount = packagesHelmMetadataCachesCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesChecksumTotalCount(final Integer packagesHelmMetadataCachesChecksumTotalCount) {
        this.packagesHelmMetadataCachesChecksumTotalCount = packagesHelmMetadataCachesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesChecksummedCount(final Integer packagesHelmMetadataCachesChecksummedCount) {
        this.packagesHelmMetadataCachesChecksummedCount = packagesHelmMetadataCachesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesChecksumFailedCount(final Integer packagesHelmMetadataCachesChecksumFailedCount) {
        this.packagesHelmMetadataCachesChecksumFailedCount = packagesHelmMetadataCachesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesSyncedCount(final Integer packagesHelmMetadataCachesSyncedCount) {
        this.packagesHelmMetadataCachesSyncedCount = packagesHelmMetadataCachesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesFailedCount(final Integer packagesHelmMetadataCachesFailedCount) {
        this.packagesHelmMetadataCachesFailedCount = packagesHelmMetadataCachesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesRegistryCount(final Integer packagesHelmMetadataCachesRegistryCount) {
        this.packagesHelmMetadataCachesRegistryCount = packagesHelmMetadataCachesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesVerificationTotalCount(final Integer packagesHelmMetadataCachesVerificationTotalCount) {
        this.packagesHelmMetadataCachesVerificationTotalCount = packagesHelmMetadataCachesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesVerifiedCount(final Integer packagesHelmMetadataCachesVerifiedCount) {
        this.packagesHelmMetadataCachesVerifiedCount = packagesHelmMetadataCachesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesVerificationFailedCount(final Integer packagesHelmMetadataCachesVerificationFailedCount) {
        this.packagesHelmMetadataCachesVerificationFailedCount = packagesHelmMetadataCachesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesHelmMetadataCachesOldestUnsyncedTime(final Integer packagesHelmMetadataCachesOldestUnsyncedTime) {
        this.packagesHelmMetadataCachesOldestUnsyncedTime = packagesHelmMetadataCachesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsCount(final Integer packagesNugetSymbolsCount) {
        this.packagesNugetSymbolsCount = packagesNugetSymbolsCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsChecksumTotalCount(final Integer packagesNugetSymbolsChecksumTotalCount) {
        this.packagesNugetSymbolsChecksumTotalCount = packagesNugetSymbolsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsChecksummedCount(final Integer packagesNugetSymbolsChecksummedCount) {
        this.packagesNugetSymbolsChecksummedCount = packagesNugetSymbolsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsChecksumFailedCount(final Integer packagesNugetSymbolsChecksumFailedCount) {
        this.packagesNugetSymbolsChecksumFailedCount = packagesNugetSymbolsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsSyncedCount(final Integer packagesNugetSymbolsSyncedCount) {
        this.packagesNugetSymbolsSyncedCount = packagesNugetSymbolsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsFailedCount(final Integer packagesNugetSymbolsFailedCount) {
        this.packagesNugetSymbolsFailedCount = packagesNugetSymbolsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsRegistryCount(final Integer packagesNugetSymbolsRegistryCount) {
        this.packagesNugetSymbolsRegistryCount = packagesNugetSymbolsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsVerificationTotalCount(final Integer packagesNugetSymbolsVerificationTotalCount) {
        this.packagesNugetSymbolsVerificationTotalCount = packagesNugetSymbolsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsVerifiedCount(final Integer packagesNugetSymbolsVerifiedCount) {
        this.packagesNugetSymbolsVerifiedCount = packagesNugetSymbolsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsVerificationFailedCount(final Integer packagesNugetSymbolsVerificationFailedCount) {
        this.packagesNugetSymbolsVerificationFailedCount = packagesNugetSymbolsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusPackagesBuilder packagesNugetSymbolsOldestUnsyncedTime(final Integer packagesNugetSymbolsOldestUnsyncedTime) {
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
