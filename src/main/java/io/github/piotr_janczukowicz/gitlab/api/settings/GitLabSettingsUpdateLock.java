package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateLock(
        @Nullable String lockRequireShaForMerge,
        @Nullable Boolean lockDuoFeaturesEnabled,
        @Nullable Boolean lockDuoCustomAgentsEnabled,
        @Nullable Boolean lockDuoCustomFlowsEnabled,
        @Nullable Boolean lockDuoExternalAgentsEnabled,
        @Nullable Boolean lockDuoRemoteFlowsEnabled,
        @Nullable Boolean lockDuoScheduledAutomationsEnabled,
        @Nullable Boolean lockDuoCodeSuggestionsEnabled,
        @Nullable Boolean lockBuiltInProjectTemplatesEnabled,
        @Nullable String lockMembershipsToSaml,
        @Nullable String lockResourceAccessTokenNotifyInherited,
        @Nullable String lockMembershipsToLdap,
        @Nullable String lockModelPromptCacheEnabled) {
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
                + ", lockModelPromptCacheEnabled=" + lockModelPromptCacheEnabled + "]";
    }
}
