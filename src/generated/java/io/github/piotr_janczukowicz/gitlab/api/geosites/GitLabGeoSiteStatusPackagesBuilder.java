package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusPackagesBuilder {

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

    private GitLabGeoSiteStatusPackagesBuilder() {}

    public static GitLabGeoSiteStatusPackagesBuilder builder() {
        return new GitLabGeoSiteStatusPackagesBuilder();
    }

    public static GitLabGeoSiteStatusPackagesBuilder builder(final GitLabGeoSiteStatusPackages from) {
        return new GitLabGeoSiteStatusPackagesBuilder()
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

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesCount(final Integer packagesDebianProjectComponentFilesCount) {
        this.packagesDebianProjectComponentFilesCount = packagesDebianProjectComponentFilesCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesChecksumTotalCount(final Integer packagesDebianProjectComponentFilesChecksumTotalCount) {
        this.packagesDebianProjectComponentFilesChecksumTotalCount = packagesDebianProjectComponentFilesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesChecksummedCount(final Integer packagesDebianProjectComponentFilesChecksummedCount) {
        this.packagesDebianProjectComponentFilesChecksummedCount = packagesDebianProjectComponentFilesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesChecksumFailedCount(final Integer packagesDebianProjectComponentFilesChecksumFailedCount) {
        this.packagesDebianProjectComponentFilesChecksumFailedCount = packagesDebianProjectComponentFilesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesSyncedCount(final Integer packagesDebianProjectComponentFilesSyncedCount) {
        this.packagesDebianProjectComponentFilesSyncedCount = packagesDebianProjectComponentFilesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesFailedCount(final Integer packagesDebianProjectComponentFilesFailedCount) {
        this.packagesDebianProjectComponentFilesFailedCount = packagesDebianProjectComponentFilesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesRegistryCount(final Integer packagesDebianProjectComponentFilesRegistryCount) {
        this.packagesDebianProjectComponentFilesRegistryCount = packagesDebianProjectComponentFilesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesVerificationTotalCount(final Integer packagesDebianProjectComponentFilesVerificationTotalCount) {
        this.packagesDebianProjectComponentFilesVerificationTotalCount = packagesDebianProjectComponentFilesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesVerifiedCount(final Integer packagesDebianProjectComponentFilesVerifiedCount) {
        this.packagesDebianProjectComponentFilesVerifiedCount = packagesDebianProjectComponentFilesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesVerificationFailedCount(final Integer packagesDebianProjectComponentFilesVerificationFailedCount) {
        this.packagesDebianProjectComponentFilesVerificationFailedCount = packagesDebianProjectComponentFilesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesOldestUnsyncedTime(final Integer packagesDebianProjectComponentFilesOldestUnsyncedTime) {
        this.packagesDebianProjectComponentFilesOldestUnsyncedTime = packagesDebianProjectComponentFilesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesCount(final Integer packagesHelmMetadataCachesCount) {
        this.packagesHelmMetadataCachesCount = packagesHelmMetadataCachesCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesChecksumTotalCount(final Integer packagesHelmMetadataCachesChecksumTotalCount) {
        this.packagesHelmMetadataCachesChecksumTotalCount = packagesHelmMetadataCachesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesChecksummedCount(final Integer packagesHelmMetadataCachesChecksummedCount) {
        this.packagesHelmMetadataCachesChecksummedCount = packagesHelmMetadataCachesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesChecksumFailedCount(final Integer packagesHelmMetadataCachesChecksumFailedCount) {
        this.packagesHelmMetadataCachesChecksumFailedCount = packagesHelmMetadataCachesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesSyncedCount(final Integer packagesHelmMetadataCachesSyncedCount) {
        this.packagesHelmMetadataCachesSyncedCount = packagesHelmMetadataCachesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesFailedCount(final Integer packagesHelmMetadataCachesFailedCount) {
        this.packagesHelmMetadataCachesFailedCount = packagesHelmMetadataCachesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesRegistryCount(final Integer packagesHelmMetadataCachesRegistryCount) {
        this.packagesHelmMetadataCachesRegistryCount = packagesHelmMetadataCachesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesVerificationTotalCount(final Integer packagesHelmMetadataCachesVerificationTotalCount) {
        this.packagesHelmMetadataCachesVerificationTotalCount = packagesHelmMetadataCachesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesVerifiedCount(final Integer packagesHelmMetadataCachesVerifiedCount) {
        this.packagesHelmMetadataCachesVerifiedCount = packagesHelmMetadataCachesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesVerificationFailedCount(final Integer packagesHelmMetadataCachesVerificationFailedCount) {
        this.packagesHelmMetadataCachesVerificationFailedCount = packagesHelmMetadataCachesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesOldestUnsyncedTime(final Integer packagesHelmMetadataCachesOldestUnsyncedTime) {
        this.packagesHelmMetadataCachesOldestUnsyncedTime = packagesHelmMetadataCachesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsCount(final Integer packagesNugetSymbolsCount) {
        this.packagesNugetSymbolsCount = packagesNugetSymbolsCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsChecksumTotalCount(final Integer packagesNugetSymbolsChecksumTotalCount) {
        this.packagesNugetSymbolsChecksumTotalCount = packagesNugetSymbolsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsChecksummedCount(final Integer packagesNugetSymbolsChecksummedCount) {
        this.packagesNugetSymbolsChecksummedCount = packagesNugetSymbolsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsChecksumFailedCount(final Integer packagesNugetSymbolsChecksumFailedCount) {
        this.packagesNugetSymbolsChecksumFailedCount = packagesNugetSymbolsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsSyncedCount(final Integer packagesNugetSymbolsSyncedCount) {
        this.packagesNugetSymbolsSyncedCount = packagesNugetSymbolsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsFailedCount(final Integer packagesNugetSymbolsFailedCount) {
        this.packagesNugetSymbolsFailedCount = packagesNugetSymbolsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsRegistryCount(final Integer packagesNugetSymbolsRegistryCount) {
        this.packagesNugetSymbolsRegistryCount = packagesNugetSymbolsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsVerificationTotalCount(final Integer packagesNugetSymbolsVerificationTotalCount) {
        this.packagesNugetSymbolsVerificationTotalCount = packagesNugetSymbolsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsVerifiedCount(final Integer packagesNugetSymbolsVerifiedCount) {
        this.packagesNugetSymbolsVerifiedCount = packagesNugetSymbolsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsVerificationFailedCount(final Integer packagesNugetSymbolsVerificationFailedCount) {
        this.packagesNugetSymbolsVerificationFailedCount = packagesNugetSymbolsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsOldestUnsyncedTime(final Integer packagesNugetSymbolsOldestUnsyncedTime) {
        this.packagesNugetSymbolsOldestUnsyncedTime = packagesNugetSymbolsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesSyncedInPercentage(final String packagesDebianProjectComponentFilesSyncedInPercentage) {
        this.packagesDebianProjectComponentFilesSyncedInPercentage = packagesDebianProjectComponentFilesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesDebianProjectComponentFilesVerifiedInPercentage(final String packagesDebianProjectComponentFilesVerifiedInPercentage) {
        this.packagesDebianProjectComponentFilesVerifiedInPercentage = packagesDebianProjectComponentFilesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesSyncedInPercentage(final String packagesHelmMetadataCachesSyncedInPercentage) {
        this.packagesHelmMetadataCachesSyncedInPercentage = packagesHelmMetadataCachesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesHelmMetadataCachesVerifiedInPercentage(final String packagesHelmMetadataCachesVerifiedInPercentage) {
        this.packagesHelmMetadataCachesVerifiedInPercentage = packagesHelmMetadataCachesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsSyncedInPercentage(final String packagesNugetSymbolsSyncedInPercentage) {
        this.packagesNugetSymbolsSyncedInPercentage = packagesNugetSymbolsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackagesBuilder packagesNugetSymbolsVerifiedInPercentage(final String packagesNugetSymbolsVerifiedInPercentage) {
        this.packagesNugetSymbolsVerifiedInPercentage = packagesNugetSymbolsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusPackages build() {
        return new GitLabGeoSiteStatusPackages(packagesDebianProjectComponentFilesCount, packagesDebianProjectComponentFilesChecksumTotalCount, packagesDebianProjectComponentFilesChecksummedCount, packagesDebianProjectComponentFilesChecksumFailedCount, packagesDebianProjectComponentFilesSyncedCount, packagesDebianProjectComponentFilesFailedCount, packagesDebianProjectComponentFilesRegistryCount, packagesDebianProjectComponentFilesVerificationTotalCount, packagesDebianProjectComponentFilesVerifiedCount, packagesDebianProjectComponentFilesVerificationFailedCount, packagesDebianProjectComponentFilesOldestUnsyncedTime, packagesHelmMetadataCachesCount, packagesHelmMetadataCachesChecksumTotalCount, packagesHelmMetadataCachesChecksummedCount, packagesHelmMetadataCachesChecksumFailedCount, packagesHelmMetadataCachesSyncedCount, packagesHelmMetadataCachesFailedCount, packagesHelmMetadataCachesRegistryCount, packagesHelmMetadataCachesVerificationTotalCount, packagesHelmMetadataCachesVerifiedCount, packagesHelmMetadataCachesVerificationFailedCount, packagesHelmMetadataCachesOldestUnsyncedTime, packagesNugetSymbolsCount, packagesNugetSymbolsChecksumTotalCount, packagesNugetSymbolsChecksummedCount, packagesNugetSymbolsChecksumFailedCount, packagesNugetSymbolsSyncedCount, packagesNugetSymbolsFailedCount, packagesNugetSymbolsRegistryCount, packagesNugetSymbolsVerificationTotalCount, packagesNugetSymbolsVerifiedCount, packagesNugetSymbolsVerificationFailedCount, packagesNugetSymbolsOldestUnsyncedTime, packagesDebianProjectComponentFilesSyncedInPercentage, packagesDebianProjectComponentFilesVerifiedInPercentage, packagesHelmMetadataCachesSyncedInPercentage, packagesHelmMetadataCachesVerifiedInPercentage, packagesNugetSymbolsSyncedInPercentage, packagesNugetSymbolsVerifiedInPercentage);
    }
}
