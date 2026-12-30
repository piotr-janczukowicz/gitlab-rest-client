package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateDuo(
        @Nullable Boolean duoFeaturesEnabled,
        @Nullable Boolean duoCodeReviewDecisionsEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable GitLabSettingsUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel,
        @Nullable Boolean duoCustomAgentsEnabled,
        @Nullable Boolean duoCustomFlowsEnabled,
        @Nullable Boolean duoExternalAgentsEnabled,
        @Nullable Boolean duoRemoteFlowsEnabled,
        @Nullable Boolean duoScheduledAutomationsEnabled,
        @Nullable Boolean duoCodeSuggestionsEnabled,
        @Nullable String duoWorkflowsDefaultImageRegistry,
        @Nullable List<GitLabSettingsUpdateDuoNamespaceAccessRule> duoNamespaceAccessRules,
        @Nullable Long duoTemplateProjectId,
        @Nullable Boolean duoAgentPlatformEnabled,
        @Nullable String duoAvailability,
        @Nullable Boolean duoTokenUsageTrackingEnabled,
        @Nullable Boolean duoWorkflowFileAttachmentsEnabled,
        @Nullable String duoChatExpirationColumn,
        @Nullable String duoChatExpirationDays,
        @Nullable String duoCliEnabled,
        @Nullable String duoRemoteFlowsAvailability,
        @Nullable String duoFoundationalFlowsEnabled,
        @Nullable String duoFoundationalFlowsAvailability,
        @Nullable String duoScheduledAutomationsAvailability,
        @Nullable String duoCodeSuggestionsAvailability,
        @Nullable String duoCustomAgentsAvailability,
        @Nullable String duoCustomFlowsAvailability,
        @Nullable String duoExternalAgentsAvailability,
        @Nullable String duoAutoModeEnabled,
        @Nullable String duoAutoModeAvailability,
        @Nullable String duoWorkflowOauthApplicationId,
        @Nullable Integer duoAgentPlatformConcurrentSessionsLimit,
        @Nullable Boolean duoProjectMemoryEnabled) {
    public GitLabSettingsUpdateDuo {
        duoNamespaceAccessRules = ListUtils.copy(duoNamespaceAccessRules);
    }
}
