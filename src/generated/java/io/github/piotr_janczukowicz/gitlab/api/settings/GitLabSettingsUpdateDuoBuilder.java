package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSettingsUpdateDuoBuilder {

    private Boolean duoFeaturesEnabled;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private GitLabSettingsUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel;
    private Boolean duoCustomAgentsEnabled;
    private Boolean duoCustomFlowsEnabled;
    private Boolean duoExternalAgentsEnabled;
    private Boolean duoRemoteFlowsEnabled;
    private Boolean duoScheduledAutomationsEnabled;
    private Boolean duoCodeSuggestionsEnabled;
    private String duoWorkflowsDefaultImageRegistry;
    private List<GitLabSettingsUpdateDuoNamespaceAccessRule> duoNamespaceAccessRules;
    private Long duoTemplateProjectId;
    private Boolean duoAgentPlatformEnabled;
    private String duoAvailability;
    private Boolean duoTokenUsageTrackingEnabled;
    private Boolean duoWorkflowFileAttachmentsEnabled;
    private String duoChatExpirationColumn;
    private String duoChatExpirationDays;
    private String duoCliEnabled;
    private String duoRemoteFlowsAvailability;
    private String duoFoundationalFlowsEnabled;
    private String duoFoundationalFlowsAvailability;
    private String duoScheduledAutomationsAvailability;
    private String duoCodeSuggestionsAvailability;
    private String duoCustomAgentsAvailability;
    private String duoCustomFlowsAvailability;
    private String duoExternalAgentsAvailability;
    private String duoAutoModeEnabled;
    private String duoAutoModeAvailability;
    private String duoWorkflowOauthApplicationId;
    private Integer duoAgentPlatformConcurrentSessionsLimit;
    private Boolean duoProjectMemoryEnabled;

    private GitLabSettingsUpdateDuoBuilder() {}

    public static GitLabSettingsUpdateDuoBuilder builder() {
        return new GitLabSettingsUpdateDuoBuilder();
    }

    public static GitLabSettingsUpdateDuoBuilder builder(final GitLabSettingsUpdateDuo from) {
        return new GitLabSettingsUpdateDuoBuilder()
                .duoFeaturesEnabled(from.duoFeaturesEnabled())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .duoCustomAgentsEnabled(from.duoCustomAgentsEnabled())
                .duoCustomFlowsEnabled(from.duoCustomFlowsEnabled())
                .duoExternalAgentsEnabled(from.duoExternalAgentsEnabled())
                .duoRemoteFlowsEnabled(from.duoRemoteFlowsEnabled())
                .duoScheduledAutomationsEnabled(from.duoScheduledAutomationsEnabled())
                .duoCodeSuggestionsEnabled(from.duoCodeSuggestionsEnabled())
                .duoWorkflowsDefaultImageRegistry(from.duoWorkflowsDefaultImageRegistry())
                .duoNamespaceAccessRules(from.duoNamespaceAccessRules())
                .duoTemplateProjectId(from.duoTemplateProjectId())
                .duoAgentPlatformEnabled(from.duoAgentPlatformEnabled())
                .duoAvailability(from.duoAvailability())
                .duoTokenUsageTrackingEnabled(from.duoTokenUsageTrackingEnabled())
                .duoWorkflowFileAttachmentsEnabled(from.duoWorkflowFileAttachmentsEnabled())
                .duoChatExpirationColumn(from.duoChatExpirationColumn())
                .duoChatExpirationDays(from.duoChatExpirationDays())
                .duoCliEnabled(from.duoCliEnabled())
                .duoRemoteFlowsAvailability(from.duoRemoteFlowsAvailability())
                .duoFoundationalFlowsEnabled(from.duoFoundationalFlowsEnabled())
                .duoFoundationalFlowsAvailability(from.duoFoundationalFlowsAvailability())
                .duoScheduledAutomationsAvailability(from.duoScheduledAutomationsAvailability())
                .duoCodeSuggestionsAvailability(from.duoCodeSuggestionsAvailability())
                .duoCustomAgentsAvailability(from.duoCustomAgentsAvailability())
                .duoCustomFlowsAvailability(from.duoCustomFlowsAvailability())
                .duoExternalAgentsAvailability(from.duoExternalAgentsAvailability())
                .duoAutoModeEnabled(from.duoAutoModeEnabled())
                .duoAutoModeAvailability(from.duoAutoModeAvailability())
                .duoWorkflowOauthApplicationId(from.duoWorkflowOauthApplicationId())
                .duoAgentPlatformConcurrentSessionsLimit(from.duoAgentPlatformConcurrentSessionsLimit())
                .duoProjectMemoryEnabled(from.duoProjectMemoryEnabled());
    }

    public GitLabSettingsUpdateDuoBuilder duoFeaturesEnabled(final Boolean duoFeaturesEnabled) {
        this.duoFeaturesEnabled = duoFeaturesEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCodeReviewDefaultLevel(final GitLabSettingsUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCustomAgentsEnabled(final Boolean duoCustomAgentsEnabled) {
        this.duoCustomAgentsEnabled = duoCustomAgentsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCustomFlowsEnabled(final Boolean duoCustomFlowsEnabled) {
        this.duoCustomFlowsEnabled = duoCustomFlowsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoExternalAgentsEnabled(final Boolean duoExternalAgentsEnabled) {
        this.duoExternalAgentsEnabled = duoExternalAgentsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoRemoteFlowsEnabled(final Boolean duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoScheduledAutomationsEnabled(final Boolean duoScheduledAutomationsEnabled) {
        this.duoScheduledAutomationsEnabled = duoScheduledAutomationsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCodeSuggestionsEnabled(final Boolean duoCodeSuggestionsEnabled) {
        this.duoCodeSuggestionsEnabled = duoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoWorkflowsDefaultImageRegistry(final String duoWorkflowsDefaultImageRegistry) {
        this.duoWorkflowsDefaultImageRegistry = duoWorkflowsDefaultImageRegistry;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoNamespaceAccessRules(final List<GitLabSettingsUpdateDuoNamespaceAccessRule> duoNamespaceAccessRules) {
        this.duoNamespaceAccessRules = duoNamespaceAccessRules;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoTemplateProjectId(final Long duoTemplateProjectId) {
        this.duoTemplateProjectId = duoTemplateProjectId;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoAgentPlatformEnabled(final Boolean duoAgentPlatformEnabled) {
        this.duoAgentPlatformEnabled = duoAgentPlatformEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoAvailability(final String duoAvailability) {
        this.duoAvailability = duoAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoTokenUsageTrackingEnabled(final Boolean duoTokenUsageTrackingEnabled) {
        this.duoTokenUsageTrackingEnabled = duoTokenUsageTrackingEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoWorkflowFileAttachmentsEnabled(final Boolean duoWorkflowFileAttachmentsEnabled) {
        this.duoWorkflowFileAttachmentsEnabled = duoWorkflowFileAttachmentsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoChatExpirationColumn(final String duoChatExpirationColumn) {
        this.duoChatExpirationColumn = duoChatExpirationColumn;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoChatExpirationDays(final String duoChatExpirationDays) {
        this.duoChatExpirationDays = duoChatExpirationDays;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCliEnabled(final String duoCliEnabled) {
        this.duoCliEnabled = duoCliEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoRemoteFlowsAvailability(final String duoRemoteFlowsAvailability) {
        this.duoRemoteFlowsAvailability = duoRemoteFlowsAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoFoundationalFlowsEnabled(final String duoFoundationalFlowsEnabled) {
        this.duoFoundationalFlowsEnabled = duoFoundationalFlowsEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoFoundationalFlowsAvailability(final String duoFoundationalFlowsAvailability) {
        this.duoFoundationalFlowsAvailability = duoFoundationalFlowsAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoScheduledAutomationsAvailability(final String duoScheduledAutomationsAvailability) {
        this.duoScheduledAutomationsAvailability = duoScheduledAutomationsAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCodeSuggestionsAvailability(final String duoCodeSuggestionsAvailability) {
        this.duoCodeSuggestionsAvailability = duoCodeSuggestionsAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCustomAgentsAvailability(final String duoCustomAgentsAvailability) {
        this.duoCustomAgentsAvailability = duoCustomAgentsAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoCustomFlowsAvailability(final String duoCustomFlowsAvailability) {
        this.duoCustomFlowsAvailability = duoCustomFlowsAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoExternalAgentsAvailability(final String duoExternalAgentsAvailability) {
        this.duoExternalAgentsAvailability = duoExternalAgentsAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoAutoModeEnabled(final String duoAutoModeEnabled) {
        this.duoAutoModeEnabled = duoAutoModeEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoAutoModeAvailability(final String duoAutoModeAvailability) {
        this.duoAutoModeAvailability = duoAutoModeAvailability;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoWorkflowOauthApplicationId(final String duoWorkflowOauthApplicationId) {
        this.duoWorkflowOauthApplicationId = duoWorkflowOauthApplicationId;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoAgentPlatformConcurrentSessionsLimit(final Integer duoAgentPlatformConcurrentSessionsLimit) {
        this.duoAgentPlatformConcurrentSessionsLimit = duoAgentPlatformConcurrentSessionsLimit;
        return this;
    }

    public GitLabSettingsUpdateDuoBuilder duoProjectMemoryEnabled(final Boolean duoProjectMemoryEnabled) {
        this.duoProjectMemoryEnabled = duoProjectMemoryEnabled;
        return this;
    }

    public GitLabSettingsUpdateDuo build() {
        return new GitLabSettingsUpdateDuo(duoFeaturesEnabled, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, duoCustomAgentsEnabled, duoCustomFlowsEnabled, duoExternalAgentsEnabled, duoRemoteFlowsEnabled, duoScheduledAutomationsEnabled, duoCodeSuggestionsEnabled, duoWorkflowsDefaultImageRegistry, duoNamespaceAccessRules, duoTemplateProjectId, duoAgentPlatformEnabled, duoAvailability, duoTokenUsageTrackingEnabled, duoWorkflowFileAttachmentsEnabled, duoChatExpirationColumn, duoChatExpirationDays, duoCliEnabled, duoRemoteFlowsAvailability, duoFoundationalFlowsEnabled, duoFoundationalFlowsAvailability, duoScheduledAutomationsAvailability, duoCodeSuggestionsAvailability, duoCustomAgentsAvailability, duoCustomFlowsAvailability, duoExternalAgentsAvailability, duoAutoModeEnabled, duoAutoModeAvailability, duoWorkflowOauthApplicationId, duoAgentPlatformConcurrentSessionsLimit, duoProjectMemoryEnabled);
    }
}
