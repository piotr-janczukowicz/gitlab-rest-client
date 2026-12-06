package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusSupplyBuilder {

    private String supplyChainAttestationsCount;
    private String supplyChainAttestationsChecksumTotalCount;
    private String supplyChainAttestationsChecksummedCount;
    private String supplyChainAttestationsChecksumFailedCount;
    private String supplyChainAttestationsSyncedCount;
    private String supplyChainAttestationsFailedCount;
    private String supplyChainAttestationsRegistryCount;
    private String supplyChainAttestationsVerificationTotalCount;
    private String supplyChainAttestationsVerifiedCount;
    private String supplyChainAttestationsVerificationFailedCount;
    private String supplyChainAttestationsOldestUnsyncedTime;
    private String supplyChainAttestationsSyncedInPercentage;
    private String supplyChainAttestationsVerifiedInPercentage;

    private GitLabGeoSiteStatusSupplyBuilder() {}

    public static GitLabGeoSiteStatusSupplyBuilder builder() {
        return new GitLabGeoSiteStatusSupplyBuilder();
    }

    public static GitLabGeoSiteStatusSupplyBuilder builder(final GitLabGeoSiteStatusSupply from) {
        return new GitLabGeoSiteStatusSupplyBuilder()
                .supplyChainAttestationsCount(from.supplyChainAttestationsCount())
                .supplyChainAttestationsChecksumTotalCount(from.supplyChainAttestationsChecksumTotalCount())
                .supplyChainAttestationsChecksummedCount(from.supplyChainAttestationsChecksummedCount())
                .supplyChainAttestationsChecksumFailedCount(from.supplyChainAttestationsChecksumFailedCount())
                .supplyChainAttestationsSyncedCount(from.supplyChainAttestationsSyncedCount())
                .supplyChainAttestationsFailedCount(from.supplyChainAttestationsFailedCount())
                .supplyChainAttestationsRegistryCount(from.supplyChainAttestationsRegistryCount())
                .supplyChainAttestationsVerificationTotalCount(from.supplyChainAttestationsVerificationTotalCount())
                .supplyChainAttestationsVerifiedCount(from.supplyChainAttestationsVerifiedCount())
                .supplyChainAttestationsVerificationFailedCount(from.supplyChainAttestationsVerificationFailedCount())
                .supplyChainAttestationsOldestUnsyncedTime(from.supplyChainAttestationsOldestUnsyncedTime())
                .supplyChainAttestationsSyncedInPercentage(from.supplyChainAttestationsSyncedInPercentage())
                .supplyChainAttestationsVerifiedInPercentage(from.supplyChainAttestationsVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsCount(final String supplyChainAttestationsCount) {
        this.supplyChainAttestationsCount = supplyChainAttestationsCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsChecksumTotalCount(final String supplyChainAttestationsChecksumTotalCount) {
        this.supplyChainAttestationsChecksumTotalCount = supplyChainAttestationsChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsChecksummedCount(final String supplyChainAttestationsChecksummedCount) {
        this.supplyChainAttestationsChecksummedCount = supplyChainAttestationsChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsChecksumFailedCount(final String supplyChainAttestationsChecksumFailedCount) {
        this.supplyChainAttestationsChecksumFailedCount = supplyChainAttestationsChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsSyncedCount(final String supplyChainAttestationsSyncedCount) {
        this.supplyChainAttestationsSyncedCount = supplyChainAttestationsSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsFailedCount(final String supplyChainAttestationsFailedCount) {
        this.supplyChainAttestationsFailedCount = supplyChainAttestationsFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsRegistryCount(final String supplyChainAttestationsRegistryCount) {
        this.supplyChainAttestationsRegistryCount = supplyChainAttestationsRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsVerificationTotalCount(final String supplyChainAttestationsVerificationTotalCount) {
        this.supplyChainAttestationsVerificationTotalCount = supplyChainAttestationsVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsVerifiedCount(final String supplyChainAttestationsVerifiedCount) {
        this.supplyChainAttestationsVerifiedCount = supplyChainAttestationsVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsVerificationFailedCount(final String supplyChainAttestationsVerificationFailedCount) {
        this.supplyChainAttestationsVerificationFailedCount = supplyChainAttestationsVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsOldestUnsyncedTime(final String supplyChainAttestationsOldestUnsyncedTime) {
        this.supplyChainAttestationsOldestUnsyncedTime = supplyChainAttestationsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsSyncedInPercentage(final String supplyChainAttestationsSyncedInPercentage) {
        this.supplyChainAttestationsSyncedInPercentage = supplyChainAttestationsSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusSupplyBuilder supplyChainAttestationsVerifiedInPercentage(final String supplyChainAttestationsVerifiedInPercentage) {
        this.supplyChainAttestationsVerifiedInPercentage = supplyChainAttestationsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusSupply build() {
        return new GitLabGeoSiteStatusSupply(supplyChainAttestationsCount, supplyChainAttestationsChecksumTotalCount, supplyChainAttestationsChecksummedCount, supplyChainAttestationsChecksumFailedCount, supplyChainAttestationsSyncedCount, supplyChainAttestationsFailedCount, supplyChainAttestationsRegistryCount, supplyChainAttestationsVerificationTotalCount, supplyChainAttestationsVerifiedCount, supplyChainAttestationsVerificationFailedCount, supplyChainAttestationsOldestUnsyncedTime, supplyChainAttestationsSyncedInPercentage, supplyChainAttestationsVerifiedInPercentage);
    }
}
