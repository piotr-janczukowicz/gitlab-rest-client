package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreatePayloadBuilder {

    private String name;
    private String path;
    private String defaultBranch;
    private String description;
    private GitLabProjectCreateBuildGitStrategy buildGitStrategy;
    private Integer buildTimeout;
    private GitLabProjectCreateAutoCancelPendingPipelines autoCancelPendingPipelines;
    private String ciConfigPath;
    private Boolean serviceDeskEnabled;
    private Boolean issuesEnabled;
    private Boolean mergeRequestsEnabled;
    private Boolean wikiEnabled;
    private Boolean jobsEnabled;
    private Boolean snippetsEnabled;
    private GitLabProjectCreateIssuesAccessLevel issuesAccessLevel;
    private GitLabProjectCreateRepositoryAccessLevel repositoryAccessLevel;
    private GitLabProjectCreateMergeRequestsAccessLevel mergeRequestsAccessLevel;
    private GitLabProjectCreateForkingAccessLevel forkingAccessLevel;
    private GitLabProjectCreateWikiAccessLevel wikiAccessLevel;
    private GitLabProjectCreateBuildsAccessLevel buildsAccessLevel;
    private GitLabProjectCreateSnippetsAccessLevel snippetsAccessLevel;
    private GitLabProjectCreatePackageRegistryAccessLevel packageRegistryAccessLevel;
    private GitLabProjectCreatePagesAccessLevel pagesAccessLevel;
    private GitLabProjectCreateAnalyticsAccessLevel analyticsAccessLevel;
    private GitLabProjectCreateContainerRegistryAccessLevel containerRegistryAccessLevel;
    private GitLabProjectCreateSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel;
    private GitLabProjectCreateReleasesAccessLevel releasesAccessLevel;
    private GitLabProjectCreateEnvironmentsAccessLevel environmentsAccessLevel;
    private GitLabProjectCreateFeatureFlagsAccessLevel featureFlagsAccessLevel;
    private GitLabProjectCreateInfrastructureAccessLevel infrastructureAccessLevel;
    private GitLabProjectCreateMonitorAccessLevel monitorAccessLevel;
    private GitLabProjectCreateModelExperimentsAccessLevel modelExperimentsAccessLevel;
    private GitLabProjectCreateModelRegistryAccessLevel modelRegistryAccessLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDefaultAwardEmojis;
    private Boolean showDiffPreviewInEmail;
    private Boolean warnAboutPotentiallyUnwantedCharacters;
    private Boolean enforceAuthChecksOnUploads;
    private Boolean sharedRunnersEnabled;
    private Boolean groupRunnersEnabled;
    private GitLabProjectCreateResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode;
    private Boolean resolveOutdatedDiffDiscussions;
    private Boolean removeSourceBranchAfterMerge;
    private Boolean packagesEnabled;
    private Boolean containerRegistryEnabled;
    private GitLabProjectCreateContainerExpirationPolicyAttributes containerExpirationPolicyAttributes;
    private Boolean lfsEnabled;
    private GitLabProjectCreateVisibility visibility;
    private Boolean publicBuilds;
    private Boolean publicJobs;
    private Boolean requestAccessEnabled;
    private Boolean onlyAllowMergeIfPipelineSucceeds;
    private Boolean allowMergeOnSkippedPipeline;
    private Boolean onlyAllowMergeIfAllDiscussionsAreResolved;
    private List<String> tagList;
    private List<String> topics;
    private Boolean printingMergeRequestLinkEnabled;
    private GitLabProjectCreateMergeMethod mergeMethod;
    private String suggestionCommitMessage;
    private String mergeCommitTemplate;
    private String squashCommitTemplate;
    private String issueBranchTemplate;
    private Boolean autoDevopsEnabled;
    private GitLabProjectCreateAutoDevopsDeployStrategy autoDevopsDeployStrategy;
    private Boolean autocloseReferencedIssues;
    private String repositoryStorage;
    private GitLabProjectCreateSquashOption squashOption;
    private Boolean mrDefaultTargetSelf;
    private String mrDefaultTitleTemplate;
    private Boolean cicdCatalogEnabled;
    private Boolean onlyAllowMergeIfAllStatusChecksPassed;
    private Integer approvalsBeforeMerge;
    private Boolean mirror;
    private Boolean mirrorTriggerBuilds;
    private String externalAuthorizationClassificationLabel;
    private GitLabProjectCreateRequirementsAccessLevel requirementsAccessLevel;
    private Boolean preventMergeWithoutJiraIssue;
    private Boolean autoDuoCodeReviewEnabled;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private GitLabProjectCreateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel;
    private Boolean duoRemoteFlowsEnabled;
    private Boolean duoSastFpDetectionEnabled;
    private Boolean duoSecretDetectionFpEnabled;
    private Boolean duoDependencyBumpBreakingChangesEnabled;
    private Boolean duoSastVrWorkflowEnabled;
    private Boolean sppRepositoryPipelineAccess;
    private String mergeRequestTitleRegex;
    private String mergeRequestTitleRegexDescription;
    private GitLabProjectCreateRepositoryObjectFormat repositoryObjectFormat;
    private Boolean initializeWithReadme;
    private Boolean useCustomTemplate;
    private Long groupWithProjectTemplatesId;
    private Long namespaceId;
    private String importUrl;
    private String templateName;
    private Long templateProjectId;

    private GitLabProjectCreatePayloadBuilder() {}

    public static GitLabProjectCreatePayloadBuilder builder() {
        return new GitLabProjectCreatePayloadBuilder();
    }

    public static GitLabProjectCreatePayloadBuilder builder(final GitLabProjectCreatePayload from) {
        return new GitLabProjectCreatePayloadBuilder()
                .name(from.name())
                .path(from.path())
                .defaultBranch(from.defaultBranch())
                .description(from.description())
                .buildGitStrategy(from.buildGitStrategy())
                .buildTimeout(from.buildTimeout())
                .autoCancelPendingPipelines(from.autoCancelPendingPipelines())
                .ciConfigPath(from.ciConfigPath())
                .serviceDeskEnabled(from.serviceDeskEnabled())
                .issuesEnabled(from.issuesEnabled())
                .mergeRequestsEnabled(from.mergeRequestsEnabled())
                .wikiEnabled(from.wikiEnabled())
                .jobsEnabled(from.jobsEnabled())
                .snippetsEnabled(from.snippetsEnabled())
                .issuesAccessLevel(from.issuesAccessLevel())
                .repositoryAccessLevel(from.repositoryAccessLevel())
                .mergeRequestsAccessLevel(from.mergeRequestsAccessLevel())
                .forkingAccessLevel(from.forkingAccessLevel())
                .wikiAccessLevel(from.wikiAccessLevel())
                .buildsAccessLevel(from.buildsAccessLevel())
                .snippetsAccessLevel(from.snippetsAccessLevel())
                .packageRegistryAccessLevel(from.packageRegistryAccessLevel())
                .pagesAccessLevel(from.pagesAccessLevel())
                .analyticsAccessLevel(from.analyticsAccessLevel())
                .containerRegistryAccessLevel(from.containerRegistryAccessLevel())
                .securityAndComplianceAccessLevel(from.securityAndComplianceAccessLevel())
                .releasesAccessLevel(from.releasesAccessLevel())
                .environmentsAccessLevel(from.environmentsAccessLevel())
                .featureFlagsAccessLevel(from.featureFlagsAccessLevel())
                .infrastructureAccessLevel(from.infrastructureAccessLevel())
                .monitorAccessLevel(from.monitorAccessLevel())
                .modelExperimentsAccessLevel(from.modelExperimentsAccessLevel())
                .modelRegistryAccessLevel(from.modelRegistryAccessLevel())
                .emailsDisabled(from.emailsDisabled())
                .emailsEnabled(from.emailsEnabled())
                .showDefaultAwardEmojis(from.showDefaultAwardEmojis())
                .showDiffPreviewInEmail(from.showDiffPreviewInEmail())
                .warnAboutPotentiallyUnwantedCharacters(from.warnAboutPotentiallyUnwantedCharacters())
                .enforceAuthChecksOnUploads(from.enforceAuthChecksOnUploads())
                .sharedRunnersEnabled(from.sharedRunnersEnabled())
                .groupRunnersEnabled(from.groupRunnersEnabled())
                .resourceGroupDefaultProcessMode(from.resourceGroupDefaultProcessMode())
                .resolveOutdatedDiffDiscussions(from.resolveOutdatedDiffDiscussions())
                .removeSourceBranchAfterMerge(from.removeSourceBranchAfterMerge())
                .packagesEnabled(from.packagesEnabled())
                .containerRegistryEnabled(from.containerRegistryEnabled())
                .containerExpirationPolicyAttributes(from.containerExpirationPolicyAttributes())
                .lfsEnabled(from.lfsEnabled())
                .visibility(from.visibility())
                .publicBuilds(from.publicBuilds())
                .publicJobs(from.publicJobs())
                .requestAccessEnabled(from.requestAccessEnabled())
                .onlyAllowMergeIfPipelineSucceeds(from.onlyAllowMergeIfPipelineSucceeds())
                .allowMergeOnSkippedPipeline(from.allowMergeOnSkippedPipeline())
                .onlyAllowMergeIfAllDiscussionsAreResolved(from.onlyAllowMergeIfAllDiscussionsAreResolved())
                .tagList(from.tagList())
                .topics(from.topics())
                .printingMergeRequestLinkEnabled(from.printingMergeRequestLinkEnabled())
                .mergeMethod(from.mergeMethod())
                .suggestionCommitMessage(from.suggestionCommitMessage())
                .mergeCommitTemplate(from.mergeCommitTemplate())
                .squashCommitTemplate(from.squashCommitTemplate())
                .issueBranchTemplate(from.issueBranchTemplate())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .autoDevopsDeployStrategy(from.autoDevopsDeployStrategy())
                .autocloseReferencedIssues(from.autocloseReferencedIssues())
                .repositoryStorage(from.repositoryStorage())
                .squashOption(from.squashOption())
                .mrDefaultTargetSelf(from.mrDefaultTargetSelf())
                .mrDefaultTitleTemplate(from.mrDefaultTitleTemplate())
                .cicdCatalogEnabled(from.cicdCatalogEnabled())
                .onlyAllowMergeIfAllStatusChecksPassed(from.onlyAllowMergeIfAllStatusChecksPassed())
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .mirror(from.mirror())
                .mirrorTriggerBuilds(from.mirrorTriggerBuilds())
                .externalAuthorizationClassificationLabel(from.externalAuthorizationClassificationLabel())
                .requirementsAccessLevel(from.requirementsAccessLevel())
                .preventMergeWithoutJiraIssue(from.preventMergeWithoutJiraIssue())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .duoRemoteFlowsEnabled(from.duoRemoteFlowsEnabled())
                .duoSastFpDetectionEnabled(from.duoSastFpDetectionEnabled())
                .duoSecretDetectionFpEnabled(from.duoSecretDetectionFpEnabled())
                .duoDependencyBumpBreakingChangesEnabled(from.duoDependencyBumpBreakingChangesEnabled())
                .duoSastVrWorkflowEnabled(from.duoSastVrWorkflowEnabled())
                .sppRepositoryPipelineAccess(from.sppRepositoryPipelineAccess())
                .mergeRequestTitleRegex(from.mergeRequestTitleRegex())
                .mergeRequestTitleRegexDescription(from.mergeRequestTitleRegexDescription())
                .repositoryObjectFormat(from.repositoryObjectFormat())
                .initializeWithReadme(from.initializeWithReadme())
                .useCustomTemplate(from.useCustomTemplate())
                .groupWithProjectTemplatesId(from.groupWithProjectTemplatesId())
                .namespaceId(from.namespaceId())
                .importUrl(from.importUrl())
                .templateName(from.templateName())
                .templateProjectId(from.templateProjectId());
    }

    public GitLabProjectCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder buildGitStrategy(final GitLabProjectCreateBuildGitStrategy buildGitStrategy) {
        this.buildGitStrategy = buildGitStrategy;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder buildTimeout(final Integer buildTimeout) {
        this.buildTimeout = buildTimeout;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder autoCancelPendingPipelines(final GitLabProjectCreateAutoCancelPendingPipelines autoCancelPendingPipelines) {
        this.autoCancelPendingPipelines = autoCancelPendingPipelines;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder ciConfigPath(final String ciConfigPath) {
        this.ciConfigPath = ciConfigPath;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder serviceDeskEnabled(final Boolean serviceDeskEnabled) {
        this.serviceDeskEnabled = serviceDeskEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder issuesEnabled(final Boolean issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mergeRequestsEnabled(final Boolean mergeRequestsEnabled) {
        this.mergeRequestsEnabled = mergeRequestsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder wikiEnabled(final Boolean wikiEnabled) {
        this.wikiEnabled = wikiEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder jobsEnabled(final Boolean jobsEnabled) {
        this.jobsEnabled = jobsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder snippetsEnabled(final Boolean snippetsEnabled) {
        this.snippetsEnabled = snippetsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder issuesAccessLevel(final GitLabProjectCreateIssuesAccessLevel issuesAccessLevel) {
        this.issuesAccessLevel = issuesAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder repositoryAccessLevel(final GitLabProjectCreateRepositoryAccessLevel repositoryAccessLevel) {
        this.repositoryAccessLevel = repositoryAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mergeRequestsAccessLevel(final GitLabProjectCreateMergeRequestsAccessLevel mergeRequestsAccessLevel) {
        this.mergeRequestsAccessLevel = mergeRequestsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder forkingAccessLevel(final GitLabProjectCreateForkingAccessLevel forkingAccessLevel) {
        this.forkingAccessLevel = forkingAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder wikiAccessLevel(final GitLabProjectCreateWikiAccessLevel wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder buildsAccessLevel(final GitLabProjectCreateBuildsAccessLevel buildsAccessLevel) {
        this.buildsAccessLevel = buildsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder snippetsAccessLevel(final GitLabProjectCreateSnippetsAccessLevel snippetsAccessLevel) {
        this.snippetsAccessLevel = snippetsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder packageRegistryAccessLevel(final GitLabProjectCreatePackageRegistryAccessLevel packageRegistryAccessLevel) {
        this.packageRegistryAccessLevel = packageRegistryAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder pagesAccessLevel(final GitLabProjectCreatePagesAccessLevel pagesAccessLevel) {
        this.pagesAccessLevel = pagesAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder analyticsAccessLevel(final GitLabProjectCreateAnalyticsAccessLevel analyticsAccessLevel) {
        this.analyticsAccessLevel = analyticsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder containerRegistryAccessLevel(final GitLabProjectCreateContainerRegistryAccessLevel containerRegistryAccessLevel) {
        this.containerRegistryAccessLevel = containerRegistryAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder securityAndComplianceAccessLevel(final GitLabProjectCreateSecurityAndComplianceAccessLevel securityAndComplianceAccessLevel) {
        this.securityAndComplianceAccessLevel = securityAndComplianceAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder releasesAccessLevel(final GitLabProjectCreateReleasesAccessLevel releasesAccessLevel) {
        this.releasesAccessLevel = releasesAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder environmentsAccessLevel(final GitLabProjectCreateEnvironmentsAccessLevel environmentsAccessLevel) {
        this.environmentsAccessLevel = environmentsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder featureFlagsAccessLevel(final GitLabProjectCreateFeatureFlagsAccessLevel featureFlagsAccessLevel) {
        this.featureFlagsAccessLevel = featureFlagsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder infrastructureAccessLevel(final GitLabProjectCreateInfrastructureAccessLevel infrastructureAccessLevel) {
        this.infrastructureAccessLevel = infrastructureAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder monitorAccessLevel(final GitLabProjectCreateMonitorAccessLevel monitorAccessLevel) {
        this.monitorAccessLevel = monitorAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder modelExperimentsAccessLevel(final GitLabProjectCreateModelExperimentsAccessLevel modelExperimentsAccessLevel) {
        this.modelExperimentsAccessLevel = modelExperimentsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder modelRegistryAccessLevel(final GitLabProjectCreateModelRegistryAccessLevel modelRegistryAccessLevel) {
        this.modelRegistryAccessLevel = modelRegistryAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder showDefaultAwardEmojis(final Boolean showDefaultAwardEmojis) {
        this.showDefaultAwardEmojis = showDefaultAwardEmojis;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder warnAboutPotentiallyUnwantedCharacters(final Boolean warnAboutPotentiallyUnwantedCharacters) {
        this.warnAboutPotentiallyUnwantedCharacters = warnAboutPotentiallyUnwantedCharacters;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder enforceAuthChecksOnUploads(final Boolean enforceAuthChecksOnUploads) {
        this.enforceAuthChecksOnUploads = enforceAuthChecksOnUploads;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder sharedRunnersEnabled(final Boolean sharedRunnersEnabled) {
        this.sharedRunnersEnabled = sharedRunnersEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder groupRunnersEnabled(final Boolean groupRunnersEnabled) {
        this.groupRunnersEnabled = groupRunnersEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder resourceGroupDefaultProcessMode(final GitLabProjectCreateResourceGroupDefaultProcessMode resourceGroupDefaultProcessMode) {
        this.resourceGroupDefaultProcessMode = resourceGroupDefaultProcessMode;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder resolveOutdatedDiffDiscussions(final Boolean resolveOutdatedDiffDiscussions) {
        this.resolveOutdatedDiffDiscussions = resolveOutdatedDiffDiscussions;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder removeSourceBranchAfterMerge(final Boolean removeSourceBranchAfterMerge) {
        this.removeSourceBranchAfterMerge = removeSourceBranchAfterMerge;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder packagesEnabled(final Boolean packagesEnabled) {
        this.packagesEnabled = packagesEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder containerRegistryEnabled(final Boolean containerRegistryEnabled) {
        this.containerRegistryEnabled = containerRegistryEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder containerExpirationPolicyAttributes(final GitLabProjectCreateContainerExpirationPolicyAttributes containerExpirationPolicyAttributes) {
        this.containerExpirationPolicyAttributes = containerExpirationPolicyAttributes;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder visibility(final GitLabProjectCreateVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder publicBuilds(final Boolean publicBuilds) {
        this.publicBuilds = publicBuilds;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder publicJobs(final Boolean publicJobs) {
        this.publicJobs = publicJobs;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder onlyAllowMergeIfPipelineSucceeds(final Boolean onlyAllowMergeIfPipelineSucceeds) {
        this.onlyAllowMergeIfPipelineSucceeds = onlyAllowMergeIfPipelineSucceeds;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder allowMergeOnSkippedPipeline(final Boolean allowMergeOnSkippedPipeline) {
        this.allowMergeOnSkippedPipeline = allowMergeOnSkippedPipeline;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder onlyAllowMergeIfAllDiscussionsAreResolved(final Boolean onlyAllowMergeIfAllDiscussionsAreResolved) {
        this.onlyAllowMergeIfAllDiscussionsAreResolved = onlyAllowMergeIfAllDiscussionsAreResolved;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder printingMergeRequestLinkEnabled(final Boolean printingMergeRequestLinkEnabled) {
        this.printingMergeRequestLinkEnabled = printingMergeRequestLinkEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mergeMethod(final GitLabProjectCreateMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder suggestionCommitMessage(final String suggestionCommitMessage) {
        this.suggestionCommitMessage = suggestionCommitMessage;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mergeCommitTemplate(final String mergeCommitTemplate) {
        this.mergeCommitTemplate = mergeCommitTemplate;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder squashCommitTemplate(final String squashCommitTemplate) {
        this.squashCommitTemplate = squashCommitTemplate;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder issueBranchTemplate(final String issueBranchTemplate) {
        this.issueBranchTemplate = issueBranchTemplate;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder autoDevopsDeployStrategy(final GitLabProjectCreateAutoDevopsDeployStrategy autoDevopsDeployStrategy) {
        this.autoDevopsDeployStrategy = autoDevopsDeployStrategy;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder autocloseReferencedIssues(final Boolean autocloseReferencedIssues) {
        this.autocloseReferencedIssues = autocloseReferencedIssues;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder squashOption(final GitLabProjectCreateSquashOption squashOption) {
        this.squashOption = squashOption;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mrDefaultTargetSelf(final Boolean mrDefaultTargetSelf) {
        this.mrDefaultTargetSelf = mrDefaultTargetSelf;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mrDefaultTitleTemplate(final String mrDefaultTitleTemplate) {
        this.mrDefaultTitleTemplate = mrDefaultTitleTemplate;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder cicdCatalogEnabled(final Boolean cicdCatalogEnabled) {
        this.cicdCatalogEnabled = cicdCatalogEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder onlyAllowMergeIfAllStatusChecksPassed(final Boolean onlyAllowMergeIfAllStatusChecksPassed) {
        this.onlyAllowMergeIfAllStatusChecksPassed = onlyAllowMergeIfAllStatusChecksPassed;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mirror(final Boolean mirror) {
        this.mirror = mirror;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mirrorTriggerBuilds(final Boolean mirrorTriggerBuilds) {
        this.mirrorTriggerBuilds = mirrorTriggerBuilds;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder externalAuthorizationClassificationLabel(final String externalAuthorizationClassificationLabel) {
        this.externalAuthorizationClassificationLabel = externalAuthorizationClassificationLabel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder requirementsAccessLevel(final GitLabProjectCreateRequirementsAccessLevel requirementsAccessLevel) {
        this.requirementsAccessLevel = requirementsAccessLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder preventMergeWithoutJiraIssue(final Boolean preventMergeWithoutJiraIssue) {
        this.preventMergeWithoutJiraIssue = preventMergeWithoutJiraIssue;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoCodeReviewDefaultLevel(final GitLabProjectCreateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoRemoteFlowsEnabled(final Boolean duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoSastFpDetectionEnabled(final Boolean duoSastFpDetectionEnabled) {
        this.duoSastFpDetectionEnabled = duoSastFpDetectionEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoSecretDetectionFpEnabled(final Boolean duoSecretDetectionFpEnabled) {
        this.duoSecretDetectionFpEnabled = duoSecretDetectionFpEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoDependencyBumpBreakingChangesEnabled(final Boolean duoDependencyBumpBreakingChangesEnabled) {
        this.duoDependencyBumpBreakingChangesEnabled = duoDependencyBumpBreakingChangesEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder duoSastVrWorkflowEnabled(final Boolean duoSastVrWorkflowEnabled) {
        this.duoSastVrWorkflowEnabled = duoSastVrWorkflowEnabled;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder sppRepositoryPipelineAccess(final Boolean sppRepositoryPipelineAccess) {
        this.sppRepositoryPipelineAccess = sppRepositoryPipelineAccess;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mergeRequestTitleRegex(final String mergeRequestTitleRegex) {
        this.mergeRequestTitleRegex = mergeRequestTitleRegex;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder mergeRequestTitleRegexDescription(final String mergeRequestTitleRegexDescription) {
        this.mergeRequestTitleRegexDescription = mergeRequestTitleRegexDescription;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder repositoryObjectFormat(final GitLabProjectCreateRepositoryObjectFormat repositoryObjectFormat) {
        this.repositoryObjectFormat = repositoryObjectFormat;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder initializeWithReadme(final Boolean initializeWithReadme) {
        this.initializeWithReadme = initializeWithReadme;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder useCustomTemplate(final Boolean useCustomTemplate) {
        this.useCustomTemplate = useCustomTemplate;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder groupWithProjectTemplatesId(final Long groupWithProjectTemplatesId) {
        this.groupWithProjectTemplatesId = groupWithProjectTemplatesId;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder importUrl(final String importUrl) {
        this.importUrl = importUrl;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder templateName(final String templateName) {
        this.templateName = templateName;
        return this;
    }

    public GitLabProjectCreatePayloadBuilder templateProjectId(final Long templateProjectId) {
        this.templateProjectId = templateProjectId;
        return this;
    }

    public GitLabProjectCreatePayload build() {
        return new GitLabProjectCreatePayload(name, path, defaultBranch, description, buildGitStrategy, buildTimeout, autoCancelPendingPipelines, ciConfigPath, serviceDeskEnabled, issuesEnabled, mergeRequestsEnabled, wikiEnabled, jobsEnabled, snippetsEnabled, issuesAccessLevel, repositoryAccessLevel, mergeRequestsAccessLevel, forkingAccessLevel, wikiAccessLevel, buildsAccessLevel, snippetsAccessLevel, packageRegistryAccessLevel, pagesAccessLevel, analyticsAccessLevel, containerRegistryAccessLevel, securityAndComplianceAccessLevel, releasesAccessLevel, environmentsAccessLevel, featureFlagsAccessLevel, infrastructureAccessLevel, monitorAccessLevel, modelExperimentsAccessLevel, modelRegistryAccessLevel, emailsDisabled, emailsEnabled, showDefaultAwardEmojis, showDiffPreviewInEmail, warnAboutPotentiallyUnwantedCharacters, enforceAuthChecksOnUploads, sharedRunnersEnabled, groupRunnersEnabled, resourceGroupDefaultProcessMode, resolveOutdatedDiffDiscussions, removeSourceBranchAfterMerge, packagesEnabled, containerRegistryEnabled, containerExpirationPolicyAttributes, lfsEnabled, visibility, publicBuilds, publicJobs, requestAccessEnabled, onlyAllowMergeIfPipelineSucceeds, allowMergeOnSkippedPipeline, onlyAllowMergeIfAllDiscussionsAreResolved, tagList, topics, printingMergeRequestLinkEnabled, mergeMethod, suggestionCommitMessage, mergeCommitTemplate, squashCommitTemplate, issueBranchTemplate, autoDevopsEnabled, autoDevopsDeployStrategy, autocloseReferencedIssues, repositoryStorage, squashOption, mrDefaultTargetSelf, mrDefaultTitleTemplate, cicdCatalogEnabled, onlyAllowMergeIfAllStatusChecksPassed, approvalsBeforeMerge, mirror, mirrorTriggerBuilds, externalAuthorizationClassificationLabel, requirementsAccessLevel, preventMergeWithoutJiraIssue, autoDuoCodeReviewEnabled, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, duoRemoteFlowsEnabled, duoSastFpDetectionEnabled, duoSecretDetectionFpEnabled, duoDependencyBumpBreakingChangesEnabled, duoSastVrWorkflowEnabled, sppRepositoryPipelineAccess, mergeRequestTitleRegex, mergeRequestTitleRegexDescription, repositoryObjectFormat, initializeWithReadme, useCustomTemplate, groupWithProjectTemplatesId, namespaceId, importUrl, templateName, templateProjectId);
    }
}
