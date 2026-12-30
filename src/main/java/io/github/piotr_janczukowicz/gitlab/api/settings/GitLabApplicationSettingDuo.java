package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingDuo(
        @Nullable String duoChatExpirationColumn,
        @Nullable String duoChatExpirationDays,
        @Nullable String duoFeaturesEnabled,
        @Nullable String duoAvailability,
        @Nullable String duoAgentPlatformEnabled,
        @Nullable String duoCliEnabled,
        @Nullable Boolean duoTokenUsageTrackingEnabled,
        @Nullable Boolean duoWorkflowFileAttachmentsEnabled,

        @Nullable List<Map<String, Object>> duoNamespaceAccessRules,
        @Nullable String duoRemoteFlowsEnabled,
        @Nullable String duoRemoteFlowsAvailability,
        @Nullable String duoFoundationalFlowsEnabled,
        @Nullable String duoFoundationalFlowsAvailability,
        @Nullable String duoScheduledAutomationsEnabled,
        @Nullable String duoScheduledAutomationsAvailability,
        @Nullable Boolean duoCodeSuggestionsEnabled,
        @Nullable String duoCodeSuggestionsAvailability,
        @Nullable Boolean duoCustomAgentsEnabled,
        @Nullable String duoCustomAgentsAvailability,
        @Nullable Boolean duoCustomFlowsEnabled,
        @Nullable String duoCustomFlowsAvailability,
        @Nullable Boolean duoExternalAgentsEnabled,
        @Nullable String duoExternalAgentsAvailability,
        @Nullable String duoAutoModeEnabled,
        @Nullable String duoAutoModeAvailability,
        @Nullable String duoWorkflowOauthApplicationId,
        @Nullable String duoWorkflowsDefaultImageRegistry,
        @Nullable String duoTemplateProjectId,
        @Nullable String duoCodeReviewDecisionsEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable String duoCodeReviewDefaultLevel,
        @Nullable String duoAgentPlatformConcurrentSessionsLimit,
        @Nullable Boolean duoProjectMemoryEnabled) {}
