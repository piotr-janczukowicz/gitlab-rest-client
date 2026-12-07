package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingLock(
        @Nullable String lockRequireShaForMerge,
        @Nullable String lockResourceAccessTokenNotifyInherited,
        @Nullable String lockMembershipsToLdap,
        @Nullable String lockMembershipsToSaml,
        @Nullable String lockModelPromptCacheEnabled,
        @Nullable String lockDuoFeaturesEnabled,
        @Nullable Boolean lockDuoCustomAgentsEnabled,
        @Nullable Boolean lockDuoCustomFlowsEnabled,
        @Nullable Boolean lockDuoExternalAgentsEnabled,
        @Nullable Boolean lockDuoCodeSuggestionsEnabled,
        @Nullable Boolean lockBuiltInProjectTemplatesEnabled,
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
        return "GitLabApplicationSettingLock[lockRequireShaForMerge=" + lockRequireShaForMerge
                + ", lockResourceAccessTokenNotifyInherited=<redacted>, lockMembershipsToLdap=" + lockMembershipsToLdap
                + ", lockMembershipsToSaml=" + lockMembershipsToSaml + ", lockModelPromptCacheEnabled="
                + lockModelPromptCacheEnabled + ", lockDuoFeaturesEnabled=" + lockDuoFeaturesEnabled
                + ", lockDuoCustomAgentsEnabled=" + lockDuoCustomAgentsEnabled + ", lockDuoCustomFlowsEnabled="
                + lockDuoCustomFlowsEnabled + ", lockDuoExternalAgentsEnabled=" + lockDuoExternalAgentsEnabled
                + ", lockDuoCodeSuggestionsEnabled=" + lockDuoCodeSuggestionsEnabled
                + ", lockBuiltInProjectTemplatesEnabled=" + lockBuiltInProjectTemplatesEnabled
                + ", lockAiGovernanceEnabled=" + lockAiGovernanceEnabled + ", lockAiAuditEventsStorageEnabled="
                + lockAiAuditEventsStorageEnabled + ", lockAiGovernanceDapDashboardEnabled="
                + lockAiGovernanceDapDashboardEnabled + ", lockAiGovernanceExternalAgentsDashboardEnabled="
                + lockAiGovernanceExternalAgentsDashboardEnabled + ", lockAiGovernanceMcpAuditingEnabled="
                + lockAiGovernanceMcpAuditingEnabled + "]";
    }
}
