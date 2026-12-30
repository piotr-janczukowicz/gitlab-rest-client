package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupCreatePayload(
        String name,
        String path,
        @Nullable Long parentId,
        @Nullable Long organizationId,
        @Nullable String description,
        @Nullable GitLabGroupCreateVisibility visibility,
        @Nullable Boolean shareWithGroupLock,
        @Nullable Boolean requireTwoFactorAuthentication,
        @Nullable Integer twoFactorGracePeriod,
        @Nullable GitLabGroupCreateProjectCreationLevel projectCreationLevel,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable GitLabGroupCreateSubgroupCreationLevel subgroupCreationLevel,
        @Deprecated @Nullable Boolean emailsDisabled,
        @Nullable Boolean emailsEnabled,
        @Nullable Boolean showDiffPreviewInEmail,
        @Nullable Boolean mentionsDisabled,
        @Nullable Boolean lfsEnabled,
        @Nullable Boolean requestAccessEnabled,
        @Nullable String defaultBranch,
        @Deprecated @Nullable GitLabGroupCreateDefaultBranchProtection defaultBranchProtection,
        @Nullable GitLabGroupCreateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults,
        @Nullable GitLabGroupCreateEnabledGitAccessProtocol enabledGitAccessProtocol,
        @Nullable Boolean crmEnabled,
        @Nullable Boolean resourceAccessTokenNotifyInherited,
        @Nullable Boolean lockResourceAccessTokenNotifyInherited,
        @Nullable Boolean membershipLock,
        @Nullable String ldapCn,
        @Nullable Integer ldapAccess,
        @Nullable Integer sharedRunnersMinutesLimit,
        @Nullable Integer extraSharedRunnersMinutesLimit,
        @Nullable GitLabGroupCreateWikiAccessLevel wikiAccessLevel,
        @Nullable GitLabGroupCreateDuoAvailability duoAvailability,
        @Nullable Boolean duoRemoteFlowsAvailability,
        @Nullable Boolean duoFoundationalFlowsAvailability,
        @Nullable Boolean duoScheduledAutomationsAvailability,
        @Nullable Boolean duoCodeSuggestionsAvailability,
        @Nullable Boolean duoCustomAgentsAvailability,
        @Nullable Boolean duoCustomFlowsAvailability,
        @Nullable Boolean duoExternalAgentsAvailability,
        @Nullable GitLabGroupCreateToolApprovalForSessionAvailability toolApprovalForSessionAvailability,
        @Nullable GitLabGroupCreateDuoAutoModeAvailability duoAutoModeAvailability,

        @JsonProperty("amazon_q_auto_review_enabled") @Nullable Boolean amazonQAutoReviewEnabled,

        @Nullable Boolean experimentFeaturesEnabled,
        @Nullable Boolean modelPromptCacheEnabled,
        @Nullable List<GitLabGroupCreateFoundationalAgentsStatuse> foundationalAgentsStatuses,
        @Nullable GitLabGroupCreateAiSettingsAttributes aiSettingsAttributes) {
    public GitLabGroupCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(path, "path");
        foundationalAgentsStatuses = ListUtils.copy(foundationalAgentsStatuses);
    }
}
