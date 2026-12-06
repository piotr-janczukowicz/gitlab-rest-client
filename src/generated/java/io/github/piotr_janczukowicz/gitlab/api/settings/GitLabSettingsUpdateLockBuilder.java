package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateLockBuilder {

    private String lockRequireShaForMerge;
    private Boolean lockDuoFeaturesEnabled;
    private Boolean lockDuoCustomAgentsEnabled;
    private Boolean lockDuoCustomFlowsEnabled;
    private Boolean lockDuoExternalAgentsEnabled;
    private Boolean lockDuoRemoteFlowsEnabled;
    private Boolean lockDuoScheduledAutomationsEnabled;
    private Boolean lockDuoCodeSuggestionsEnabled;
    private Boolean lockBuiltInProjectTemplatesEnabled;
    private String lockMembershipsToSaml;
    private String lockResourceAccessTokenNotifyInherited;
    private String lockMembershipsToLdap;
    private String lockModelPromptCacheEnabled;

    private GitLabSettingsUpdateLockBuilder() {}

    public static GitLabSettingsUpdateLockBuilder builder() {
        return new GitLabSettingsUpdateLockBuilder();
    }

    public static GitLabSettingsUpdateLockBuilder builder(final GitLabSettingsUpdateLock from) {
        return new GitLabSettingsUpdateLockBuilder()
                .lockRequireShaForMerge(from.lockRequireShaForMerge())
                .lockDuoFeaturesEnabled(from.lockDuoFeaturesEnabled())
                .lockDuoCustomAgentsEnabled(from.lockDuoCustomAgentsEnabled())
                .lockDuoCustomFlowsEnabled(from.lockDuoCustomFlowsEnabled())
                .lockDuoExternalAgentsEnabled(from.lockDuoExternalAgentsEnabled())
                .lockDuoRemoteFlowsEnabled(from.lockDuoRemoteFlowsEnabled())
                .lockDuoScheduledAutomationsEnabled(from.lockDuoScheduledAutomationsEnabled())
                .lockDuoCodeSuggestionsEnabled(from.lockDuoCodeSuggestionsEnabled())
                .lockBuiltInProjectTemplatesEnabled(from.lockBuiltInProjectTemplatesEnabled())
                .lockMembershipsToSaml(from.lockMembershipsToSaml())
                .lockResourceAccessTokenNotifyInherited(from.lockResourceAccessTokenNotifyInherited())
                .lockMembershipsToLdap(from.lockMembershipsToLdap())
                .lockModelPromptCacheEnabled(from.lockModelPromptCacheEnabled());
    }

    public GitLabSettingsUpdateLockBuilder lockRequireShaForMerge(final String lockRequireShaForMerge) {
        this.lockRequireShaForMerge = lockRequireShaForMerge;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockDuoFeaturesEnabled(final Boolean lockDuoFeaturesEnabled) {
        this.lockDuoFeaturesEnabled = lockDuoFeaturesEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockDuoCustomAgentsEnabled(final Boolean lockDuoCustomAgentsEnabled) {
        this.lockDuoCustomAgentsEnabled = lockDuoCustomAgentsEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockDuoCustomFlowsEnabled(final Boolean lockDuoCustomFlowsEnabled) {
        this.lockDuoCustomFlowsEnabled = lockDuoCustomFlowsEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockDuoExternalAgentsEnabled(final Boolean lockDuoExternalAgentsEnabled) {
        this.lockDuoExternalAgentsEnabled = lockDuoExternalAgentsEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockDuoRemoteFlowsEnabled(final Boolean lockDuoRemoteFlowsEnabled) {
        this.lockDuoRemoteFlowsEnabled = lockDuoRemoteFlowsEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockDuoScheduledAutomationsEnabled(final Boolean lockDuoScheduledAutomationsEnabled) {
        this.lockDuoScheduledAutomationsEnabled = lockDuoScheduledAutomationsEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockDuoCodeSuggestionsEnabled(final Boolean lockDuoCodeSuggestionsEnabled) {
        this.lockDuoCodeSuggestionsEnabled = lockDuoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockBuiltInProjectTemplatesEnabled(final Boolean lockBuiltInProjectTemplatesEnabled) {
        this.lockBuiltInProjectTemplatesEnabled = lockBuiltInProjectTemplatesEnabled;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockMembershipsToSaml(final String lockMembershipsToSaml) {
        this.lockMembershipsToSaml = lockMembershipsToSaml;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockResourceAccessTokenNotifyInherited(final String lockResourceAccessTokenNotifyInherited) {
        this.lockResourceAccessTokenNotifyInherited = lockResourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockMembershipsToLdap(final String lockMembershipsToLdap) {
        this.lockMembershipsToLdap = lockMembershipsToLdap;
        return this;
    }

    public GitLabSettingsUpdateLockBuilder lockModelPromptCacheEnabled(final String lockModelPromptCacheEnabled) {
        this.lockModelPromptCacheEnabled = lockModelPromptCacheEnabled;
        return this;
    }

    public GitLabSettingsUpdateLock build() {
        return new GitLabSettingsUpdateLock(lockRequireShaForMerge, lockDuoFeaturesEnabled, lockDuoCustomAgentsEnabled, lockDuoCustomFlowsEnabled, lockDuoExternalAgentsEnabled, lockDuoRemoteFlowsEnabled, lockDuoScheduledAutomationsEnabled, lockDuoCodeSuggestionsEnabled, lockBuiltInProjectTemplatesEnabled, lockMembershipsToSaml, lockResourceAccessTokenNotifyInherited, lockMembershipsToLdap, lockModelPromptCacheEnabled);
    }
}
