package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupCreatePayloadBuilder {

    private String name;
    private String path;
    private Long parentId;
    private Long organizationId;
    private String description;
    private GitLabGroupCreateVisibility visibility;
    private Boolean shareWithGroupLock;
    private Boolean requireTwoFactorAuthentication;
    private Integer twoFactorGracePeriod;
    private GitLabGroupCreateProjectCreationLevel projectCreationLevel;
    private Boolean autoDevopsEnabled;
    private GitLabGroupCreateSubgroupCreationLevel subgroupCreationLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDiffPreviewInEmail;
    private Boolean mentionsDisabled;
    private Boolean lfsEnabled;
    private Boolean requestAccessEnabled;
    private String defaultBranch;
    private GitLabGroupCreateDefaultBranchProtection defaultBranchProtection;
    private GitLabGroupCreateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults;
    private GitLabGroupCreateEnabledGitAccessProtocol enabledGitAccessProtocol;
    private Boolean crmEnabled;
    private Boolean resourceAccessTokenNotifyInherited;
    private Boolean lockResourceAccessTokenNotifyInherited;
    private Boolean membershipLock;
    private String ldapCn;
    private Integer ldapAccess;
    private Integer sharedRunnersMinutesLimit;
    private Integer extraSharedRunnersMinutesLimit;
    private GitLabGroupCreateWikiAccessLevel wikiAccessLevel;
    private GitLabGroupCreateDuoAvailability duoAvailability;
    private Boolean duoRemoteFlowsAvailability;
    private Boolean duoFoundationalFlowsAvailability;
    private Boolean duoScheduledAutomationsAvailability;
    private Boolean duoCodeSuggestionsAvailability;
    private Boolean duoCustomAgentsAvailability;
    private Boolean duoCustomFlowsAvailability;
    private Boolean duoExternalAgentsAvailability;
    private GitLabGroupCreateToolApprovalForSessionAvailability toolApprovalForSessionAvailability;
    private GitLabGroupCreateDuoAutoModeAvailability duoAutoModeAvailability;
    private Boolean amazonQAutoReviewEnabled;
    private Boolean experimentFeaturesEnabled;
    private Boolean modelPromptCacheEnabled;
    private List<GitLabGroupCreateFoundationalAgentsStatuse> foundationalAgentsStatuses;
    private GitLabGroupCreateAiSettingsAttributes aiSettingsAttributes;

    private GitLabGroupCreatePayloadBuilder() {}

    public static GitLabGroupCreatePayloadBuilder builder() {
        return new GitLabGroupCreatePayloadBuilder();
    }

    public static GitLabGroupCreatePayloadBuilder builder(final GitLabGroupCreatePayload from) {
        return new GitLabGroupCreatePayloadBuilder()
                .name(from.name())
                .path(from.path())
                .parentId(from.parentId())
                .organizationId(from.organizationId())
                .description(from.description())
                .visibility(from.visibility())
                .shareWithGroupLock(from.shareWithGroupLock())
                .requireTwoFactorAuthentication(from.requireTwoFactorAuthentication())
                .twoFactorGracePeriod(from.twoFactorGracePeriod())
                .projectCreationLevel(from.projectCreationLevel())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .subgroupCreationLevel(from.subgroupCreationLevel())
                .emailsDisabled(from.emailsDisabled())
                .emailsEnabled(from.emailsEnabled())
                .showDiffPreviewInEmail(from.showDiffPreviewInEmail())
                .mentionsDisabled(from.mentionsDisabled())
                .lfsEnabled(from.lfsEnabled())
                .requestAccessEnabled(from.requestAccessEnabled())
                .defaultBranch(from.defaultBranch())
                .defaultBranchProtection(from.defaultBranchProtection())
                .defaultBranchProtectionDefaults(from.defaultBranchProtectionDefaults())
                .enabledGitAccessProtocol(from.enabledGitAccessProtocol())
                .crmEnabled(from.crmEnabled())
                .resourceAccessTokenNotifyInherited(from.resourceAccessTokenNotifyInherited())
                .lockResourceAccessTokenNotifyInherited(from.lockResourceAccessTokenNotifyInherited())
                .membershipLock(from.membershipLock())
                .ldapCn(from.ldapCn())
                .ldapAccess(from.ldapAccess())
                .sharedRunnersMinutesLimit(from.sharedRunnersMinutesLimit())
                .extraSharedRunnersMinutesLimit(from.extraSharedRunnersMinutesLimit())
                .wikiAccessLevel(from.wikiAccessLevel())
                .duoAvailability(from.duoAvailability())
                .duoRemoteFlowsAvailability(from.duoRemoteFlowsAvailability())
                .duoFoundationalFlowsAvailability(from.duoFoundationalFlowsAvailability())
                .duoScheduledAutomationsAvailability(from.duoScheduledAutomationsAvailability())
                .duoCodeSuggestionsAvailability(from.duoCodeSuggestionsAvailability())
                .duoCustomAgentsAvailability(from.duoCustomAgentsAvailability())
                .duoCustomFlowsAvailability(from.duoCustomFlowsAvailability())
                .duoExternalAgentsAvailability(from.duoExternalAgentsAvailability())
                .toolApprovalForSessionAvailability(from.toolApprovalForSessionAvailability())
                .duoAutoModeAvailability(from.duoAutoModeAvailability())
                .amazonQAutoReviewEnabled(from.amazonQAutoReviewEnabled())
                .experimentFeaturesEnabled(from.experimentFeaturesEnabled())
                .modelPromptCacheEnabled(from.modelPromptCacheEnabled())
                .foundationalAgentsStatuses(from.foundationalAgentsStatuses())
                .aiSettingsAttributes(from.aiSettingsAttributes());
    }

    public GitLabGroupCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder visibility(final GitLabGroupCreateVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder shareWithGroupLock(final Boolean shareWithGroupLock) {
        this.shareWithGroupLock = shareWithGroupLock;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder requireTwoFactorAuthentication(final Boolean requireTwoFactorAuthentication) {
        this.requireTwoFactorAuthentication = requireTwoFactorAuthentication;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder twoFactorGracePeriod(final Integer twoFactorGracePeriod) {
        this.twoFactorGracePeriod = twoFactorGracePeriod;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder projectCreationLevel(final GitLabGroupCreateProjectCreationLevel projectCreationLevel) {
        this.projectCreationLevel = projectCreationLevel;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder subgroupCreationLevel(final GitLabGroupCreateSubgroupCreationLevel subgroupCreationLevel) {
        this.subgroupCreationLevel = subgroupCreationLevel;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder mentionsDisabled(final Boolean mentionsDisabled) {
        this.mentionsDisabled = mentionsDisabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder defaultBranchProtection(final GitLabGroupCreateDefaultBranchProtection defaultBranchProtection) {
        this.defaultBranchProtection = defaultBranchProtection;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder defaultBranchProtectionDefaults(final GitLabGroupCreateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults) {
        this.defaultBranchProtectionDefaults = defaultBranchProtectionDefaults;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder enabledGitAccessProtocol(final GitLabGroupCreateEnabledGitAccessProtocol enabledGitAccessProtocol) {
        this.enabledGitAccessProtocol = enabledGitAccessProtocol;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder crmEnabled(final Boolean crmEnabled) {
        this.crmEnabled = crmEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder resourceAccessTokenNotifyInherited(final Boolean resourceAccessTokenNotifyInherited) {
        this.resourceAccessTokenNotifyInherited = resourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder lockResourceAccessTokenNotifyInherited(final Boolean lockResourceAccessTokenNotifyInherited) {
        this.lockResourceAccessTokenNotifyInherited = lockResourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder membershipLock(final Boolean membershipLock) {
        this.membershipLock = membershipLock;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder ldapCn(final String ldapCn) {
        this.ldapCn = ldapCn;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder ldapAccess(final Integer ldapAccess) {
        this.ldapAccess = ldapAccess;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder wikiAccessLevel(final GitLabGroupCreateWikiAccessLevel wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoAvailability(final GitLabGroupCreateDuoAvailability duoAvailability) {
        this.duoAvailability = duoAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoRemoteFlowsAvailability(final Boolean duoRemoteFlowsAvailability) {
        this.duoRemoteFlowsAvailability = duoRemoteFlowsAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoFoundationalFlowsAvailability(final Boolean duoFoundationalFlowsAvailability) {
        this.duoFoundationalFlowsAvailability = duoFoundationalFlowsAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoScheduledAutomationsAvailability(final Boolean duoScheduledAutomationsAvailability) {
        this.duoScheduledAutomationsAvailability = duoScheduledAutomationsAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoCodeSuggestionsAvailability(final Boolean duoCodeSuggestionsAvailability) {
        this.duoCodeSuggestionsAvailability = duoCodeSuggestionsAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoCustomAgentsAvailability(final Boolean duoCustomAgentsAvailability) {
        this.duoCustomAgentsAvailability = duoCustomAgentsAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoCustomFlowsAvailability(final Boolean duoCustomFlowsAvailability) {
        this.duoCustomFlowsAvailability = duoCustomFlowsAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoExternalAgentsAvailability(final Boolean duoExternalAgentsAvailability) {
        this.duoExternalAgentsAvailability = duoExternalAgentsAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder toolApprovalForSessionAvailability(final GitLabGroupCreateToolApprovalForSessionAvailability toolApprovalForSessionAvailability) {
        this.toolApprovalForSessionAvailability = toolApprovalForSessionAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder duoAutoModeAvailability(final GitLabGroupCreateDuoAutoModeAvailability duoAutoModeAvailability) {
        this.duoAutoModeAvailability = duoAutoModeAvailability;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder amazonQAutoReviewEnabled(final Boolean amazonQAutoReviewEnabled) {
        this.amazonQAutoReviewEnabled = amazonQAutoReviewEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder experimentFeaturesEnabled(final Boolean experimentFeaturesEnabled) {
        this.experimentFeaturesEnabled = experimentFeaturesEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder modelPromptCacheEnabled(final Boolean modelPromptCacheEnabled) {
        this.modelPromptCacheEnabled = modelPromptCacheEnabled;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder foundationalAgentsStatuses(final List<GitLabGroupCreateFoundationalAgentsStatuse> foundationalAgentsStatuses) {
        this.foundationalAgentsStatuses = foundationalAgentsStatuses;
        return this;
    }

    public GitLabGroupCreatePayloadBuilder aiSettingsAttributes(final GitLabGroupCreateAiSettingsAttributes aiSettingsAttributes) {
        this.aiSettingsAttributes = aiSettingsAttributes;
        return this;
    }

    public GitLabGroupCreatePayload build() {
        return new GitLabGroupCreatePayload(name, path, parentId, organizationId, description, visibility, shareWithGroupLock, requireTwoFactorAuthentication, twoFactorGracePeriod, projectCreationLevel, autoDevopsEnabled, subgroupCreationLevel, emailsDisabled, emailsEnabled, showDiffPreviewInEmail, mentionsDisabled, lfsEnabled, requestAccessEnabled, defaultBranch, defaultBranchProtection, defaultBranchProtectionDefaults, enabledGitAccessProtocol, crmEnabled, resourceAccessTokenNotifyInherited, lockResourceAccessTokenNotifyInherited, membershipLock, ldapCn, ldapAccess, sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, wikiAccessLevel, duoAvailability, duoRemoteFlowsAvailability, duoFoundationalFlowsAvailability, duoScheduledAutomationsAvailability, duoCodeSuggestionsAvailability, duoCustomAgentsAvailability, duoCustomFlowsAvailability, duoExternalAgentsAvailability, toolApprovalForSessionAvailability, duoAutoModeAvailability, amazonQAutoReviewEnabled, experimentFeaturesEnabled, modelPromptCacheEnabled, foundationalAgentsStatuses, aiSettingsAttributes);
    }
}
