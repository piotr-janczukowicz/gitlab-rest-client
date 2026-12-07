package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusSupplyBuilder {

    private Integer supplyChainAttestationsCount;
    private Integer supplyChainAttestationsChecksumTotalCount;
    private Integer supplyChainAttestationsChecksummedCount;
    private Integer supplyChainAttestationsChecksumFailedCount;
    private Integer supplyChainAttestationsSyncedCount;
    private Integer supplyChainAttestationsFailedCount;
    private Integer supplyChainAttestationsRegistryCount;
    private Integer supplyChainAttestationsVerificationTotalCount;
    private Integer supplyChainAttestationsVerifiedCount;
    private Integer supplyChainAttestationsVerificationFailedCount;
    private Integer supplyChainAttestationsOldestUnsyncedTime;
    private String supplyChainAttestationsSyncedInPercentage;
    private String supplyChainAttestationsVerifiedInPercentage;

    private GitLabGeoNodeStatusSupplyBuilder() {}

    public static GitLabGeoNodeStatusSupplyBuilder builder() {
        return new GitLabGeoNodeStatusSupplyBuilder();
    }

    public static GitLabGeoNodeStatusSupplyBuilder builder(final GitLabGeoNodeStatusSupply from) {
        return new GitLabGeoNodeStatusSupplyBuilder()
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

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsCount(final Integer supplyChainAttestationsCount) {
        this.supplyChainAttestationsCount = supplyChainAttestationsCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsChecksumTotalCount(final Integer supplyChainAttestationsChecksumTotalCount) {
        this.supplyChainAttestationsChecksumTotalCount = supplyChainAttestationsChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsChecksummedCount(final Integer supplyChainAttestationsChecksummedCount) {
        this.supplyChainAttestationsChecksummedCount = supplyChainAttestationsChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsChecksumFailedCount(final Integer supplyChainAttestationsChecksumFailedCount) {
        this.supplyChainAttestationsChecksumFailedCount = supplyChainAttestationsChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsSyncedCount(final Integer supplyChainAttestationsSyncedCount) {
        this.supplyChainAttestationsSyncedCount = supplyChainAttestationsSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsFailedCount(final Integer supplyChainAttestationsFailedCount) {
        this.supplyChainAttestationsFailedCount = supplyChainAttestationsFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsRegistryCount(final Integer supplyChainAttestationsRegistryCount) {
        this.supplyChainAttestationsRegistryCount = supplyChainAttestationsRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsVerificationTotalCount(final Integer supplyChainAttestationsVerificationTotalCount) {
        this.supplyChainAttestationsVerificationTotalCount = supplyChainAttestationsVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsVerifiedCount(final Integer supplyChainAttestationsVerifiedCount) {
        this.supplyChainAttestationsVerifiedCount = supplyChainAttestationsVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsVerificationFailedCount(final Integer supplyChainAttestationsVerificationFailedCount) {
        this.supplyChainAttestationsVerificationFailedCount = supplyChainAttestationsVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsOldestUnsyncedTime(final Integer supplyChainAttestationsOldestUnsyncedTime) {
        this.supplyChainAttestationsOldestUnsyncedTime = supplyChainAttestationsOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsSyncedInPercentage(final String supplyChainAttestationsSyncedInPercentage) {
        this.supplyChainAttestationsSyncedInPercentage = supplyChainAttestationsSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusSupplyBuilder supplyChainAttestationsVerifiedInPercentage(final String supplyChainAttestationsVerifiedInPercentage) {
        this.supplyChainAttestationsVerifiedInPercentage = supplyChainAttestationsVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusSupply build() {
        return new GitLabGeoNodeStatusSupply(supplyChainAttestationsCount, supplyChainAttestationsChecksumTotalCount, supplyChainAttestationsChecksummedCount, supplyChainAttestationsChecksumFailedCount, supplyChainAttestationsSyncedCount, supplyChainAttestationsFailedCount, supplyChainAttestationsRegistryCount, supplyChainAttestationsVerificationTotalCount, supplyChainAttestationsVerifiedCount, supplyChainAttestationsVerificationFailedCount, supplyChainAttestationsOldestUnsyncedTime, supplyChainAttestationsSyncedInPercentage, supplyChainAttestationsVerifiedInPercentage);
    }
}
