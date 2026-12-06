package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingContainerBuilder {

    private String containerExpirationPoliciesEnableHistoricEntries;
    private String containerRegistryExpirationPoliciesCaching;
    private String containerRegistryTokenExpireDelay;
    private String containerRegistryDeleteTagsServiceTimeout;
    private String containerRegistryExpirationPoliciesWorkerCapacity;
    private String containerRegistryCleanupTagsServiceMaxListSize;
    private String containerRegistryImportMaxTagsCount;
    private String containerRegistryImportMaxRetries;
    private String containerRegistryImportStartMaxRetries;
    private String containerRegistryImportMaxStepDuration;
    private String containerRegistryPreImportTagsRate;
    private String containerRegistryPreImportTimeout;
    private String containerRegistryImportTimeout;
    private String containerRegistryImportTargetPlan;
    private String containerRegistryImportCreatedBefore;

    private GitLabApplicationSettingContainerBuilder() {}

    public static GitLabApplicationSettingContainerBuilder builder() {
        return new GitLabApplicationSettingContainerBuilder();
    }

    public static GitLabApplicationSettingContainerBuilder builder(final GitLabApplicationSettingContainer from) {
        return new GitLabApplicationSettingContainerBuilder()
                .containerExpirationPoliciesEnableHistoricEntries(from.containerExpirationPoliciesEnableHistoricEntries())
                .containerRegistryExpirationPoliciesCaching(from.containerRegistryExpirationPoliciesCaching())
                .containerRegistryTokenExpireDelay(from.containerRegistryTokenExpireDelay())
                .containerRegistryDeleteTagsServiceTimeout(from.containerRegistryDeleteTagsServiceTimeout())
                .containerRegistryExpirationPoliciesWorkerCapacity(from.containerRegistryExpirationPoliciesWorkerCapacity())
                .containerRegistryCleanupTagsServiceMaxListSize(from.containerRegistryCleanupTagsServiceMaxListSize())
                .containerRegistryImportMaxTagsCount(from.containerRegistryImportMaxTagsCount())
                .containerRegistryImportMaxRetries(from.containerRegistryImportMaxRetries())
                .containerRegistryImportStartMaxRetries(from.containerRegistryImportStartMaxRetries())
                .containerRegistryImportMaxStepDuration(from.containerRegistryImportMaxStepDuration())
                .containerRegistryPreImportTagsRate(from.containerRegistryPreImportTagsRate())
                .containerRegistryPreImportTimeout(from.containerRegistryPreImportTimeout())
                .containerRegistryImportTimeout(from.containerRegistryImportTimeout())
                .containerRegistryImportTargetPlan(from.containerRegistryImportTargetPlan())
                .containerRegistryImportCreatedBefore(from.containerRegistryImportCreatedBefore());
    }

    public GitLabApplicationSettingContainerBuilder containerExpirationPoliciesEnableHistoricEntries(final String containerExpirationPoliciesEnableHistoricEntries) {
        this.containerExpirationPoliciesEnableHistoricEntries = containerExpirationPoliciesEnableHistoricEntries;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryExpirationPoliciesCaching(final String containerRegistryExpirationPoliciesCaching) {
        this.containerRegistryExpirationPoliciesCaching = containerRegistryExpirationPoliciesCaching;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryTokenExpireDelay(final String containerRegistryTokenExpireDelay) {
        this.containerRegistryTokenExpireDelay = containerRegistryTokenExpireDelay;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryDeleteTagsServiceTimeout(final String containerRegistryDeleteTagsServiceTimeout) {
        this.containerRegistryDeleteTagsServiceTimeout = containerRegistryDeleteTagsServiceTimeout;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryExpirationPoliciesWorkerCapacity(final String containerRegistryExpirationPoliciesWorkerCapacity) {
        this.containerRegistryExpirationPoliciesWorkerCapacity = containerRegistryExpirationPoliciesWorkerCapacity;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryCleanupTagsServiceMaxListSize(final String containerRegistryCleanupTagsServiceMaxListSize) {
        this.containerRegistryCleanupTagsServiceMaxListSize = containerRegistryCleanupTagsServiceMaxListSize;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryImportMaxTagsCount(final String containerRegistryImportMaxTagsCount) {
        this.containerRegistryImportMaxTagsCount = containerRegistryImportMaxTagsCount;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryImportMaxRetries(final String containerRegistryImportMaxRetries) {
        this.containerRegistryImportMaxRetries = containerRegistryImportMaxRetries;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryImportStartMaxRetries(final String containerRegistryImportStartMaxRetries) {
        this.containerRegistryImportStartMaxRetries = containerRegistryImportStartMaxRetries;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryImportMaxStepDuration(final String containerRegistryImportMaxStepDuration) {
        this.containerRegistryImportMaxStepDuration = containerRegistryImportMaxStepDuration;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryPreImportTagsRate(final String containerRegistryPreImportTagsRate) {
        this.containerRegistryPreImportTagsRate = containerRegistryPreImportTagsRate;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryPreImportTimeout(final String containerRegistryPreImportTimeout) {
        this.containerRegistryPreImportTimeout = containerRegistryPreImportTimeout;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryImportTimeout(final String containerRegistryImportTimeout) {
        this.containerRegistryImportTimeout = containerRegistryImportTimeout;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryImportTargetPlan(final String containerRegistryImportTargetPlan) {
        this.containerRegistryImportTargetPlan = containerRegistryImportTargetPlan;
        return this;
    }

    public GitLabApplicationSettingContainerBuilder containerRegistryImportCreatedBefore(final String containerRegistryImportCreatedBefore) {
        this.containerRegistryImportCreatedBefore = containerRegistryImportCreatedBefore;
        return this;
    }

    public GitLabApplicationSettingContainer build() {
        return new GitLabApplicationSettingContainer(containerExpirationPoliciesEnableHistoricEntries, containerRegistryExpirationPoliciesCaching, containerRegistryTokenExpireDelay, containerRegistryDeleteTagsServiceTimeout, containerRegistryExpirationPoliciesWorkerCapacity, containerRegistryCleanupTagsServiceMaxListSize, containerRegistryImportMaxTagsCount, containerRegistryImportMaxRetries, containerRegistryImportStartMaxRetries, containerRegistryImportMaxStepDuration, containerRegistryPreImportTagsRate, containerRegistryPreImportTimeout, containerRegistryImportTimeout, containerRegistryImportTargetPlan, containerRegistryImportCreatedBefore);
    }
}
