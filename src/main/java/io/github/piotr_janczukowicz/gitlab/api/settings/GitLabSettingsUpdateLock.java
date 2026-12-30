package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateLock(
        @Nullable Boolean lockRequireShaForMerge,
        @Nullable Boolean lockDuoFeaturesEnabled,
        @Nullable Boolean lockDuoCustomAgentsEnabled,
        @Nullable Boolean lockDuoCustomFlowsEnabled,
        @Nullable Boolean lockDuoExternalAgentsEnabled,
        @Nullable Boolean lockDuoRemoteFlowsEnabled,
        @Nullable Boolean lockDuoScheduledAutomationsEnabled,
        @Nullable Boolean lockDuoCodeSuggestionsEnabled,
        @Nullable Boolean lockBuiltInProjectTemplatesEnabled,
        @Nullable Boolean lockMembershipsToSaml,
        @Nullable String lockResourceAccessTokenNotifyInherited,
        @Nullable String lockMembershipsToLdap,
        @Nullable String lockModelPromptCacheEnabled,
        @Nullable Boolean lockAiGovernanceEnabled,
        @Nullable Boolean lockAiAuditEventsStorageEnabled,
        @Nullable Boolean lockAiGovernanceDapDashboardEnabled,
        @Nullable Boolean lockAiGovernanceExternalAgentsDashboardEnabled,
        @Nullable Boolean lockAiGovernanceMcpAuditingEnabled) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code lockResourceAccessTokenNotifyInherited} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateLock[lockRequireShaForMerge=" + lockRequireShaForMerge + ", lockDuoFeaturesEnabled="
                + lockDuoFeaturesEnabled + ", lockDuoCustomAgentsEnabled=" + lockDuoCustomAgentsEnabled
                + ", lockDuoCustomFlowsEnabled=" + lockDuoCustomFlowsEnabled + ", lockDuoExternalAgentsEnabled="
                + lockDuoExternalAgentsEnabled + ", lockDuoRemoteFlowsEnabled=" + lockDuoRemoteFlowsEnabled
                + ", lockDuoScheduledAutomationsEnabled=" + lockDuoScheduledAutomationsEnabled
                + ", lockDuoCodeSuggestionsEnabled=" + lockDuoCodeSuggestionsEnabled
                + ", lockBuiltInProjectTemplatesEnabled=" + lockBuiltInProjectTemplatesEnabled
                + ", lockMembershipsToSaml=" + lockMembershipsToSaml
                + ", lockResourceAccessTokenNotifyInherited=<redacted>, lockMembershipsToLdap=" + lockMembershipsToLdap
                + ", lockModelPromptCacheEnabled=" + lockModelPromptCacheEnabled + ", lockAiGovernanceEnabled="
                + lockAiGovernanceEnabled + ", lockAiAuditEventsStorageEnabled=" + lockAiAuditEventsStorageEnabled
                + ", lockAiGovernanceDapDashboardEnabled=" + lockAiGovernanceDapDashboardEnabled
                + ", lockAiGovernanceExternalAgentsDashboardEnabled=" + lockAiGovernanceExternalAgentsDashboardEnabled
                + ", lockAiGovernanceMcpAuditingEnabled=" + lockAiGovernanceMcpAuditingEnabled + "]";
    }
}
