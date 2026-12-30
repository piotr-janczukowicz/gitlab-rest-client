package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabApplicationSettingDuoBuilder {

    private String duoChatExpirationColumn;
    private String duoChatExpirationDays;
    private String duoFeaturesEnabled;
    private String duoAvailability;
    private String duoAgentPlatformEnabled;
    private String duoCliEnabled;
    private Boolean duoTokenUsageTrackingEnabled;
    private Boolean duoWorkflowFileAttachmentsEnabled;
    private List<Map<String, Object>> duoNamespaceAccessRules;
    private String duoRemoteFlowsEnabled;
    private String duoRemoteFlowsAvailability;
    private String duoFoundationalFlowsEnabled;
    private String duoFoundationalFlowsAvailability;
    private String duoScheduledAutomationsEnabled;
    private String duoScheduledAutomationsAvailability;
    private Boolean duoCodeSuggestionsEnabled;
    private String duoCodeSuggestionsAvailability;
    private Boolean duoCustomAgentsEnabled;
    private String duoCustomAgentsAvailability;
    private Boolean duoCustomFlowsEnabled;
    private String duoCustomFlowsAvailability;
    private Boolean duoExternalAgentsEnabled;
    private String duoExternalAgentsAvailability;
    private String duoAutoModeEnabled;
    private String duoAutoModeAvailability;
    private String duoWorkflowOauthApplicationId;
    private String duoWorkflowsDefaultImageRegistry;
    private String duoTemplateProjectId;
    private String duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private String duoCodeReviewDefaultLevel;
    private String duoAgentPlatformConcurrentSessionsLimit;
    private Boolean duoProjectMemoryEnabled;

    private GitLabApplicationSettingDuoBuilder() {}

    public static GitLabApplicationSettingDuoBuilder builder() {
        return new GitLabApplicationSettingDuoBuilder();
    }

    public static GitLabApplicationSettingDuoBuilder builder(final GitLabApplicationSettingDuo from) {
        return new GitLabApplicationSettingDuoBuilder()
                .duoChatExpirationColumn(from.duoChatExpirationColumn())
                .duoChatExpirationDays(from.duoChatExpirationDays())
                .duoFeaturesEnabled(from.duoFeaturesEnabled())
                .duoAvailability(from.duoAvailability())
                .duoAgentPlatformEnabled(from.duoAgentPlatformEnabled())
                .duoCliEnabled(from.duoCliEnabled())
                .duoTokenUsageTrackingEnabled(from.duoTokenUsageTrackingEnabled())
                .duoWorkflowFileAttachmentsEnabled(from.duoWorkflowFileAttachmentsEnabled())
                .duoNamespaceAccessRules(from.duoNamespaceAccessRules())
                .duoRemoteFlowsEnabled(from.duoRemoteFlowsEnabled())
                .duoRemoteFlowsAvailability(from.duoRemoteFlowsAvailability())
                .duoFoundationalFlowsEnabled(from.duoFoundationalFlowsEnabled())
                .duoFoundationalFlowsAvailability(from.duoFoundationalFlowsAvailability())
                .duoScheduledAutomationsEnabled(from.duoScheduledAutomationsEnabled())
                .duoScheduledAutomationsAvailability(from.duoScheduledAutomationsAvailability())
                .duoCodeSuggestionsEnabled(from.duoCodeSuggestionsEnabled())
                .duoCodeSuggestionsAvailability(from.duoCodeSuggestionsAvailability())
                .duoCustomAgentsEnabled(from.duoCustomAgentsEnabled())
                .duoCustomAgentsAvailability(from.duoCustomAgentsAvailability())
                .duoCustomFlowsEnabled(from.duoCustomFlowsEnabled())
                .duoCustomFlowsAvailability(from.duoCustomFlowsAvailability())
                .duoExternalAgentsEnabled(from.duoExternalAgentsEnabled())
                .duoExternalAgentsAvailability(from.duoExternalAgentsAvailability())
                .duoAutoModeEnabled(from.duoAutoModeEnabled())
                .duoAutoModeAvailability(from.duoAutoModeAvailability())
                .duoWorkflowOauthApplicationId(from.duoWorkflowOauthApplicationId())
                .duoWorkflowsDefaultImageRegistry(from.duoWorkflowsDefaultImageRegistry())
                .duoTemplateProjectId(from.duoTemplateProjectId())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .duoAgentPlatformConcurrentSessionsLimit(from.duoAgentPlatformConcurrentSessionsLimit())
                .duoProjectMemoryEnabled(from.duoProjectMemoryEnabled());
    }

    public GitLabApplicationSettingDuoBuilder duoChatExpirationColumn(final String duoChatExpirationColumn) {
        this.duoChatExpirationColumn = duoChatExpirationColumn;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoChatExpirationDays(final String duoChatExpirationDays) {
        this.duoChatExpirationDays = duoChatExpirationDays;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoFeaturesEnabled(final String duoFeaturesEnabled) {
        this.duoFeaturesEnabled = duoFeaturesEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoAvailability(final String duoAvailability) {
        this.duoAvailability = duoAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoAgentPlatformEnabled(final String duoAgentPlatformEnabled) {
        this.duoAgentPlatformEnabled = duoAgentPlatformEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCliEnabled(final String duoCliEnabled) {
        this.duoCliEnabled = duoCliEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoTokenUsageTrackingEnabled(final Boolean duoTokenUsageTrackingEnabled) {
        this.duoTokenUsageTrackingEnabled = duoTokenUsageTrackingEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoWorkflowFileAttachmentsEnabled(final Boolean duoWorkflowFileAttachmentsEnabled) {
        this.duoWorkflowFileAttachmentsEnabled = duoWorkflowFileAttachmentsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoNamespaceAccessRules(final List<Map<String, Object>> duoNamespaceAccessRules) {
        this.duoNamespaceAccessRules = duoNamespaceAccessRules;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoRemoteFlowsEnabled(final String duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoRemoteFlowsAvailability(final String duoRemoteFlowsAvailability) {
        this.duoRemoteFlowsAvailability = duoRemoteFlowsAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoFoundationalFlowsEnabled(final String duoFoundationalFlowsEnabled) {
        this.duoFoundationalFlowsEnabled = duoFoundationalFlowsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoFoundationalFlowsAvailability(final String duoFoundationalFlowsAvailability) {
        this.duoFoundationalFlowsAvailability = duoFoundationalFlowsAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoScheduledAutomationsEnabled(final String duoScheduledAutomationsEnabled) {
        this.duoScheduledAutomationsEnabled = duoScheduledAutomationsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoScheduledAutomationsAvailability(final String duoScheduledAutomationsAvailability) {
        this.duoScheduledAutomationsAvailability = duoScheduledAutomationsAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCodeSuggestionsEnabled(final Boolean duoCodeSuggestionsEnabled) {
        this.duoCodeSuggestionsEnabled = duoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCodeSuggestionsAvailability(final String duoCodeSuggestionsAvailability) {
        this.duoCodeSuggestionsAvailability = duoCodeSuggestionsAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCustomAgentsEnabled(final Boolean duoCustomAgentsEnabled) {
        this.duoCustomAgentsEnabled = duoCustomAgentsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCustomAgentsAvailability(final String duoCustomAgentsAvailability) {
        this.duoCustomAgentsAvailability = duoCustomAgentsAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCustomFlowsEnabled(final Boolean duoCustomFlowsEnabled) {
        this.duoCustomFlowsEnabled = duoCustomFlowsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCustomFlowsAvailability(final String duoCustomFlowsAvailability) {
        this.duoCustomFlowsAvailability = duoCustomFlowsAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoExternalAgentsEnabled(final Boolean duoExternalAgentsEnabled) {
        this.duoExternalAgentsEnabled = duoExternalAgentsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoExternalAgentsAvailability(final String duoExternalAgentsAvailability) {
        this.duoExternalAgentsAvailability = duoExternalAgentsAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoAutoModeEnabled(final String duoAutoModeEnabled) {
        this.duoAutoModeEnabled = duoAutoModeEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoAutoModeAvailability(final String duoAutoModeAvailability) {
        this.duoAutoModeAvailability = duoAutoModeAvailability;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoWorkflowOauthApplicationId(final String duoWorkflowOauthApplicationId) {
        this.duoWorkflowOauthApplicationId = duoWorkflowOauthApplicationId;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoWorkflowsDefaultImageRegistry(final String duoWorkflowsDefaultImageRegistry) {
        this.duoWorkflowsDefaultImageRegistry = duoWorkflowsDefaultImageRegistry;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoTemplateProjectId(final String duoTemplateProjectId) {
        this.duoTemplateProjectId = duoTemplateProjectId;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCodeReviewDecisionsEnabled(final String duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoCodeReviewDefaultLevel(final String duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoAgentPlatformConcurrentSessionsLimit(final String duoAgentPlatformConcurrentSessionsLimit) {
        this.duoAgentPlatformConcurrentSessionsLimit = duoAgentPlatformConcurrentSessionsLimit;
        return this;
    }

    public GitLabApplicationSettingDuoBuilder duoProjectMemoryEnabled(final Boolean duoProjectMemoryEnabled) {
        this.duoProjectMemoryEnabled = duoProjectMemoryEnabled;
        return this;
    }

    public GitLabApplicationSettingDuo build() {
        return new GitLabApplicationSettingDuo(duoChatExpirationColumn, duoChatExpirationDays, duoFeaturesEnabled, duoAvailability, duoAgentPlatformEnabled, duoCliEnabled, duoTokenUsageTrackingEnabled, duoWorkflowFileAttachmentsEnabled, duoNamespaceAccessRules, duoRemoteFlowsEnabled, duoRemoteFlowsAvailability, duoFoundationalFlowsEnabled, duoFoundationalFlowsAvailability, duoScheduledAutomationsEnabled, duoScheduledAutomationsAvailability, duoCodeSuggestionsEnabled, duoCodeSuggestionsAvailability, duoCustomAgentsEnabled, duoCustomAgentsAvailability, duoCustomFlowsEnabled, duoCustomFlowsAvailability, duoExternalAgentsEnabled, duoExternalAgentsAvailability, duoAutoModeEnabled, duoAutoModeAvailability, duoWorkflowOauthApplicationId, duoWorkflowsDefaultImageRegistry, duoTemplateProjectId, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, duoAgentPlatformConcurrentSessionsLimit, duoProjectMemoryEnabled);
    }
}
