package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingLockBuilder {

    private String lockRequireShaForMerge;
    private String lockResourceAccessTokenNotifyInherited;
    private String lockMembershipsToLdap;
    private String lockMembershipsToSaml;
    private String lockModelPromptCacheEnabled;
    private String lockDuoFeaturesEnabled;
    private Boolean lockDuoCustomAgentsEnabled;
    private Boolean lockDuoCustomFlowsEnabled;
    private Boolean lockDuoExternalAgentsEnabled;
    private Boolean lockDuoCodeSuggestionsEnabled;
    private Boolean lockBuiltInProjectTemplatesEnabled;
    private Boolean lockAiGovernanceEnabled;
    private Boolean lockAiAuditEventsStorageEnabled;
    private Boolean lockAiGovernanceDapDashboardEnabled;
    private Boolean lockAiGovernanceExternalAgentsDashboardEnabled;
    private Boolean lockAiGovernanceMcpAuditingEnabled;

    private GitLabApplicationSettingLockBuilder() {}

    public static GitLabApplicationSettingLockBuilder builder() {
        return new GitLabApplicationSettingLockBuilder();
    }

    public static GitLabApplicationSettingLockBuilder builder(final GitLabApplicationSettingLock from) {
        return new GitLabApplicationSettingLockBuilder()
                .lockRequireShaForMerge(from.lockRequireShaForMerge())
                .lockResourceAccessTokenNotifyInherited(from.lockResourceAccessTokenNotifyInherited())
                .lockMembershipsToLdap(from.lockMembershipsToLdap())
                .lockMembershipsToSaml(from.lockMembershipsToSaml())
                .lockModelPromptCacheEnabled(from.lockModelPromptCacheEnabled())
                .lockDuoFeaturesEnabled(from.lockDuoFeaturesEnabled())
                .lockDuoCustomAgentsEnabled(from.lockDuoCustomAgentsEnabled())
                .lockDuoCustomFlowsEnabled(from.lockDuoCustomFlowsEnabled())
                .lockDuoExternalAgentsEnabled(from.lockDuoExternalAgentsEnabled())
                .lockDuoCodeSuggestionsEnabled(from.lockDuoCodeSuggestionsEnabled())
                .lockBuiltInProjectTemplatesEnabled(from.lockBuiltInProjectTemplatesEnabled())
                .lockAiGovernanceEnabled(from.lockAiGovernanceEnabled())
                .lockAiAuditEventsStorageEnabled(from.lockAiAuditEventsStorageEnabled())
                .lockAiGovernanceDapDashboardEnabled(from.lockAiGovernanceDapDashboardEnabled())
                .lockAiGovernanceExternalAgentsDashboardEnabled(from.lockAiGovernanceExternalAgentsDashboardEnabled())
                .lockAiGovernanceMcpAuditingEnabled(from.lockAiGovernanceMcpAuditingEnabled());
    }

    public GitLabApplicationSettingLockBuilder lockRequireShaForMerge(final String lockRequireShaForMerge) {
        this.lockRequireShaForMerge = lockRequireShaForMerge;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockResourceAccessTokenNotifyInherited(final String lockResourceAccessTokenNotifyInherited) {
        this.lockResourceAccessTokenNotifyInherited = lockResourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockMembershipsToLdap(final String lockMembershipsToLdap) {
        this.lockMembershipsToLdap = lockMembershipsToLdap;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockMembershipsToSaml(final String lockMembershipsToSaml) {
        this.lockMembershipsToSaml = lockMembershipsToSaml;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockModelPromptCacheEnabled(final String lockModelPromptCacheEnabled) {
        this.lockModelPromptCacheEnabled = lockModelPromptCacheEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockDuoFeaturesEnabled(final String lockDuoFeaturesEnabled) {
        this.lockDuoFeaturesEnabled = lockDuoFeaturesEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockDuoCustomAgentsEnabled(final Boolean lockDuoCustomAgentsEnabled) {
        this.lockDuoCustomAgentsEnabled = lockDuoCustomAgentsEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockDuoCustomFlowsEnabled(final Boolean lockDuoCustomFlowsEnabled) {
        this.lockDuoCustomFlowsEnabled = lockDuoCustomFlowsEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockDuoExternalAgentsEnabled(final Boolean lockDuoExternalAgentsEnabled) {
        this.lockDuoExternalAgentsEnabled = lockDuoExternalAgentsEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockDuoCodeSuggestionsEnabled(final Boolean lockDuoCodeSuggestionsEnabled) {
        this.lockDuoCodeSuggestionsEnabled = lockDuoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockBuiltInProjectTemplatesEnabled(final Boolean lockBuiltInProjectTemplatesEnabled) {
        this.lockBuiltInProjectTemplatesEnabled = lockBuiltInProjectTemplatesEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockAiGovernanceEnabled(final Boolean lockAiGovernanceEnabled) {
        this.lockAiGovernanceEnabled = lockAiGovernanceEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockAiAuditEventsStorageEnabled(final Boolean lockAiAuditEventsStorageEnabled) {
        this.lockAiAuditEventsStorageEnabled = lockAiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockAiGovernanceDapDashboardEnabled(final Boolean lockAiGovernanceDapDashboardEnabled) {
        this.lockAiGovernanceDapDashboardEnabled = lockAiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockAiGovernanceExternalAgentsDashboardEnabled(final Boolean lockAiGovernanceExternalAgentsDashboardEnabled) {
        this.lockAiGovernanceExternalAgentsDashboardEnabled = lockAiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabApplicationSettingLockBuilder lockAiGovernanceMcpAuditingEnabled(final Boolean lockAiGovernanceMcpAuditingEnabled) {
        this.lockAiGovernanceMcpAuditingEnabled = lockAiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabApplicationSettingLock build() {
        return new GitLabApplicationSettingLock(lockRequireShaForMerge, lockResourceAccessTokenNotifyInherited, lockMembershipsToLdap, lockMembershipsToSaml, lockModelPromptCacheEnabled, lockDuoFeaturesEnabled, lockDuoCustomAgentsEnabled, lockDuoCustomFlowsEnabled, lockDuoExternalAgentsEnabled, lockDuoCodeSuggestionsEnabled, lockBuiltInProjectTemplatesEnabled, lockAiGovernanceEnabled, lockAiAuditEventsStorageEnabled, lockAiGovernanceDapDashboardEnabled, lockAiGovernanceExternalAgentsDashboardEnabled, lockAiGovernanceMcpAuditingEnabled);
    }
}
