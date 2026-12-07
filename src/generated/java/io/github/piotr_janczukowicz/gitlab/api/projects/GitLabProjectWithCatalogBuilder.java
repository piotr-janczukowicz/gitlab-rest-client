package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabContainerExpirationPolicy;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLicenseBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectStatistics;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectWithCatalogBuilder {

    private Long id;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String path;
    private String pathWithNamespace;
    private Instant createdAt;
    private String defaultBranch;
    private List<String> tagList;
    private List<String> topics;
    private String sshUrlToRepo;
    private String httpUrlToRepo;
    private String webUrl;
    private String readmeUrl;
    private Integer forksCount;
    private String licenseUrl;
    private GitLabLicenseBasic license;
    private String avatarUrl;
    private Integer starCount;
    private Instant lastActivityAt;
    private GitLabVisibility visibility;
    private GitLabNamespaceBasic namespace;
    private List<GitLabCustomAttribute> customAttributes;
    private String repositoryStorage;
    private GitLabBasicProjectDetails forkedFromProject;
    private String containerRegistryImagePrefix;
    private GitLabProjectWithCatalogLinks links;
    private LocalDate markedForDeletionAt;
    private LocalDate markedForDeletionOn;
    private Boolean packagesEnabled;
    private Boolean emptyRepo;
    private Boolean archived;
    private GitLabUserBasic owner;
    private Boolean resolveOutdatedDiffDiscussions;
    private GitLabContainerExpirationPolicy containerExpirationPolicy;
    private String repositoryObjectFormat;
    private Boolean issuesEnabled;
    private Boolean mergeRequestsEnabled;
    private Boolean wikiEnabled;
    private Boolean jobsEnabled;
    private Boolean snippetsEnabled;
    private Boolean containerRegistryEnabled;
    private Boolean serviceDeskEnabled;
    private String serviceDeskAddress;
    private Boolean canCreateMergeRequestIn;
    private String issuesAccessLevel;
    private String repositoryAccessLevel;
    private String mergeRequestsAccessLevel;
    private String forkingAccessLevel;
    private String wikiAccessLevel;
    private String buildsAccessLevel;
    private String snippetsAccessLevel;
    private String pagesAccessLevel;
    private String analyticsAccessLevel;
    private String containerRegistryAccessLevel;
    private String securityAndComplianceAccessLevel;
    private String releasesAccessLevel;
    private String environmentsAccessLevel;
    private String featureFlagsAccessLevel;
    private String infrastructureAccessLevel;
    private String monitorAccessLevel;
    private String modelExperimentsAccessLevel;
    private String modelRegistryAccessLevel;
    private String packageRegistryAccessLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDiffPreviewInEmail;
    private Boolean sharedRunnersEnabled;
    private Boolean lfsEnabled;
    private Long creatorId;
    private Boolean mrDefaultTargetSelf;
    private String importUrl;
    private String importType;
    private String importStatus;
    private String importError;
    private Integer openIssuesCount;
    private String descriptionHtml;
    private Instant updatedAt;
    private Integer ciDefaultGitDepth;
    private Integer ciDeletePipelinesInSeconds;
    private Boolean ciForwardDeploymentEnabled;
    private Boolean ciForwardDeploymentRollbackAllowed;
    private Boolean ciJobTokenScopeEnabled;
    private Boolean ciSeparatedCaches;
    private Boolean ciAllowForkPipelinesToRunInParentProject;
    private List<String> ciIdTokenSubClaimComponents;
    private String buildGitStrategy;
    private Boolean keepLatestArtifact;
    private Boolean restrictUserDefinedVariables;
    private String ciPipelineVariablesMinimumOverrideRole;
    private Integer runnerTokenExpirationInterval;
    private Boolean groupRunnersEnabled;
    private String resourceGroupDefaultProcessMode;
    private String autoCancelPendingPipelines;
    private Integer buildTimeout;
    private Boolean autoDevopsEnabled;
    private String autoDevopsDeployStrategy;
    private Boolean ciPushRepositoryForJobTokenAllowed;
    private Boolean protectMergeRequestPipelines;
    private Boolean ciDisplayPipelineVariables;
    private Boolean ciSkipBranchPipelinesForMrs;
    private String runnersToken;
    private String ciConfigPath;
    private Boolean publicJobs;
    private List<Map<String, Object>> sharedWithGroups;
    private Boolean onlyAllowMergeIfPipelineSucceeds;
    private Boolean allowMergeOnSkippedPipeline;
    private Boolean requestAccessEnabled;
    private Boolean onlyAllowMergeIfAllDiscussionsAreResolved;
    private Boolean removeSourceBranchAfterMerge;
    private Boolean printingMergeRequestLinkEnabled;
    private String mergeMethod;
    private String squashOption;
    private Boolean automaticRebaseEnabled;
    private Boolean enforceAuthChecksOnUploads;
    private String suggestionCommitMessage;
    private String mergeCommitTemplate;
    private String squashCommitTemplate;
    private String mrDefaultTitleTemplate;
    private String issueBranchTemplate;
    private GitLabProjectStatistics statistics;
    private Boolean warnAboutPotentiallyUnwantedCharacters;
    private Boolean autocloseReferencedIssues;
    private Long maxArtifactsSize;
    private Integer approvalsBeforeMerge;
    private Boolean mirror;
    private Long mirrorUserId;
    private Boolean mirrorTriggerBuilds;
    private Boolean onlyMirrorProtectedBranches;
    private Boolean mirrorOverwritesDivergedBranches;
    private String externalAuthorizationClassificationLabel;
    private Boolean requirementsEnabled;
    private String requirementsAccessLevel;
    private Boolean securityAndComplianceEnabled;
    private Boolean secretPushProtectionEnabled;
    private Boolean preReceiveSecretDetectionEnabled;
    private List<String> complianceFrameworks;
    private String issuesTemplate;
    private String mergeRequestsTemplate;
    private String ciRestrictPipelineCancellationRole;
    private Boolean mergePipelinesEnabled;
    private Boolean mergeTrainsEnabled;
    private Boolean mergeTrainsSkipTrainAllowed;
    private String mergeTrainEnforcement;
    private Integer maxPipelinesPerMergeTrain;
    private Boolean onlyAllowMergeIfAllStatusChecksPassed;
    private Boolean allowPipelineTriggerApproveDeployment;
    private Boolean preventMergeWithoutJiraIssue;
    private Boolean autoDuoCodeReviewEnabled;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private String duoCodeReviewDefaultLevel;
    private String reviewerAssignmentStrategy;
    private Boolean duoRemoteFlowsEnabled;
    private Boolean duoFoundationalFlowsEnabled;
    private Boolean duoScheduledAutomationsEnabled;
    private Boolean duoSastFpDetectionEnabled;
    private Boolean duoSecretDetectionFpEnabled;
    private Boolean duoDependencyBumpBreakingChangesEnabled;
    private Boolean duoSastVrWorkflowEnabled;
    private Boolean webBasedCommitSigningEnabled;
    private Boolean sppRepositoryPipelineAccess;
    private Boolean securityPolicyPipelineMustSucceed;
    private String mergeRequestTitleRegex;
    private String mergeRequestTitleRegexDescription;
    private Boolean cicdCatalogEnabled;

    private GitLabProjectWithCatalogBuilder() {}

    public static GitLabProjectWithCatalogBuilder builder() {
        return new GitLabProjectWithCatalogBuilder();
    }

    public static GitLabProjectWithCatalogBuilder builder(final GitLabProjectWithCatalog from) {
        return new GitLabProjectWithCatalogBuilder()
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .createdAt(from.createdAt())
                .defaultBranch(from.defaultBranch())
                .tagList(from.tagList())
                .topics(from.topics())
                .sshUrlToRepo(from.sshUrlToRepo())
                .httpUrlToRepo(from.httpUrlToRepo())
                .webUrl(from.webUrl())
                .readmeUrl(from.readmeUrl())
                .forksCount(from.forksCount())
                .licenseUrl(from.licenseUrl())
                .license(from.license())
                .avatarUrl(from.avatarUrl())
                .starCount(from.starCount())
                .lastActivityAt(from.lastActivityAt())
                .visibility(from.visibility())
                .namespace(from.namespace())
                .customAttributes(from.customAttributes())
                .repositoryStorage(from.repositoryStorage())
                .forkedFromProject(from.forkedFromProject())
                .containerRegistryImagePrefix(from.containerRegistryImagePrefix())
                .links(from.links())
                .markedForDeletionAt(from.markedForDeletionAt())
                .markedForDeletionOn(from.markedForDeletionOn())
                .packagesEnabled(from.packagesEnabled())
                .emptyRepo(from.emptyRepo())
                .archived(from.archived())
                .owner(from.owner())
                .resolveOutdatedDiffDiscussions(from.resolveOutdatedDiffDiscussions())
                .containerExpirationPolicy(from.containerExpirationPolicy())
                .repositoryObjectFormat(from.repositoryObjectFormat())
                .issuesEnabled(from.issuesEnabled())
                .mergeRequestsEnabled(from.mergeRequestsEnabled())
                .wikiEnabled(from.wikiEnabled())
                .jobsEnabled(from.jobsEnabled())
                .snippetsEnabled(from.snippetsEnabled())
                .containerRegistryEnabled(from.containerRegistryEnabled())
                .serviceDeskEnabled(from.serviceDeskEnabled())
                .serviceDeskAddress(from.serviceDeskAddress())
                .canCreateMergeRequestIn(from.canCreateMergeRequestIn())
                .issuesAccessLevel(from.issuesAccessLevel())
                .repositoryAccessLevel(from.repositoryAccessLevel())
                .mergeRequestsAccessLevel(from.mergeRequestsAccessLevel())
                .forkingAccessLevel(from.forkingAccessLevel())
                .wikiAccessLevel(from.wikiAccessLevel())
                .buildsAccessLevel(from.buildsAccessLevel())
                .snippetsAccessLevel(from.snippetsAccessLevel())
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
                .packageRegistryAccessLevel(from.packageRegistryAccessLevel())
                .emailsDisabled(from.emailsDisabled())
                .emailsEnabled(from.emailsEnabled())
                .showDiffPreviewInEmail(from.showDiffPreviewInEmail())
                .sharedRunnersEnabled(from.sharedRunnersEnabled())
                .lfsEnabled(from.lfsEnabled())
                .creatorId(from.creatorId())
                .mrDefaultTargetSelf(from.mrDefaultTargetSelf())
                .importUrl(from.importUrl())
                .importType(from.importType())
                .importStatus(from.importStatus())
                .importError(from.importError())
                .openIssuesCount(from.openIssuesCount())
                .descriptionHtml(from.descriptionHtml())
                .updatedAt(from.updatedAt())
                .ciDefaultGitDepth(from.ciDefaultGitDepth())
                .ciDeletePipelinesInSeconds(from.ciDeletePipelinesInSeconds())
                .ciForwardDeploymentEnabled(from.ciForwardDeploymentEnabled())
                .ciForwardDeploymentRollbackAllowed(from.ciForwardDeploymentRollbackAllowed())
                .ciJobTokenScopeEnabled(from.ciJobTokenScopeEnabled())
                .ciSeparatedCaches(from.ciSeparatedCaches())
                .ciAllowForkPipelinesToRunInParentProject(from.ciAllowForkPipelinesToRunInParentProject())
                .ciIdTokenSubClaimComponents(from.ciIdTokenSubClaimComponents())
                .buildGitStrategy(from.buildGitStrategy())
                .keepLatestArtifact(from.keepLatestArtifact())
                .restrictUserDefinedVariables(from.restrictUserDefinedVariables())
                .ciPipelineVariablesMinimumOverrideRole(from.ciPipelineVariablesMinimumOverrideRole())
                .runnerTokenExpirationInterval(from.runnerTokenExpirationInterval())
                .groupRunnersEnabled(from.groupRunnersEnabled())
                .resourceGroupDefaultProcessMode(from.resourceGroupDefaultProcessMode())
                .autoCancelPendingPipelines(from.autoCancelPendingPipelines())
                .buildTimeout(from.buildTimeout())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .autoDevopsDeployStrategy(from.autoDevopsDeployStrategy())
                .ciPushRepositoryForJobTokenAllowed(from.ciPushRepositoryForJobTokenAllowed())
                .protectMergeRequestPipelines(from.protectMergeRequestPipelines())
                .ciDisplayPipelineVariables(from.ciDisplayPipelineVariables())
                .ciSkipBranchPipelinesForMrs(from.ciSkipBranchPipelinesForMrs())
                .runnersToken(from.runnersToken())
                .ciConfigPath(from.ciConfigPath())
                .publicJobs(from.publicJobs())
                .sharedWithGroups(from.sharedWithGroups())
                .onlyAllowMergeIfPipelineSucceeds(from.onlyAllowMergeIfPipelineSucceeds())
                .allowMergeOnSkippedPipeline(from.allowMergeOnSkippedPipeline())
                .requestAccessEnabled(from.requestAccessEnabled())
                .onlyAllowMergeIfAllDiscussionsAreResolved(from.onlyAllowMergeIfAllDiscussionsAreResolved())
                .removeSourceBranchAfterMerge(from.removeSourceBranchAfterMerge())
                .printingMergeRequestLinkEnabled(from.printingMergeRequestLinkEnabled())
                .mergeMethod(from.mergeMethod())
                .squashOption(from.squashOption())
                .automaticRebaseEnabled(from.automaticRebaseEnabled())
                .enforceAuthChecksOnUploads(from.enforceAuthChecksOnUploads())
                .suggestionCommitMessage(from.suggestionCommitMessage())
                .mergeCommitTemplate(from.mergeCommitTemplate())
                .squashCommitTemplate(from.squashCommitTemplate())
                .mrDefaultTitleTemplate(from.mrDefaultTitleTemplate())
                .issueBranchTemplate(from.issueBranchTemplate())
                .statistics(from.statistics())
                .warnAboutPotentiallyUnwantedCharacters(from.warnAboutPotentiallyUnwantedCharacters())
                .autocloseReferencedIssues(from.autocloseReferencedIssues())
                .maxArtifactsSize(from.maxArtifactsSize())
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .mirror(from.mirror())
                .mirrorUserId(from.mirrorUserId())
                .mirrorTriggerBuilds(from.mirrorTriggerBuilds())
                .onlyMirrorProtectedBranches(from.onlyMirrorProtectedBranches())
                .mirrorOverwritesDivergedBranches(from.mirrorOverwritesDivergedBranches())
                .externalAuthorizationClassificationLabel(from.externalAuthorizationClassificationLabel())
                .requirementsEnabled(from.requirementsEnabled())
                .requirementsAccessLevel(from.requirementsAccessLevel())
                .securityAndComplianceEnabled(from.securityAndComplianceEnabled())
                .secretPushProtectionEnabled(from.secretPushProtectionEnabled())
                .preReceiveSecretDetectionEnabled(from.preReceiveSecretDetectionEnabled())
                .complianceFrameworks(from.complianceFrameworks())
                .issuesTemplate(from.issuesTemplate())
                .mergeRequestsTemplate(from.mergeRequestsTemplate())
                .ciRestrictPipelineCancellationRole(from.ciRestrictPipelineCancellationRole())
                .mergePipelinesEnabled(from.mergePipelinesEnabled())
                .mergeTrainsEnabled(from.mergeTrainsEnabled())
                .mergeTrainsSkipTrainAllowed(from.mergeTrainsSkipTrainAllowed())
                .mergeTrainEnforcement(from.mergeTrainEnforcement())
                .maxPipelinesPerMergeTrain(from.maxPipelinesPerMergeTrain())
                .onlyAllowMergeIfAllStatusChecksPassed(from.onlyAllowMergeIfAllStatusChecksPassed())
                .allowPipelineTriggerApproveDeployment(from.allowPipelineTriggerApproveDeployment())
                .preventMergeWithoutJiraIssue(from.preventMergeWithoutJiraIssue())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .reviewerAssignmentStrategy(from.reviewerAssignmentStrategy())
                .duoRemoteFlowsEnabled(from.duoRemoteFlowsEnabled())
                .duoFoundationalFlowsEnabled(from.duoFoundationalFlowsEnabled())
                .duoScheduledAutomationsEnabled(from.duoScheduledAutomationsEnabled())
                .duoSastFpDetectionEnabled(from.duoSastFpDetectionEnabled())
                .duoSecretDetectionFpEnabled(from.duoSecretDetectionFpEnabled())
                .duoDependencyBumpBreakingChangesEnabled(from.duoDependencyBumpBreakingChangesEnabled())
                .duoSastVrWorkflowEnabled(from.duoSastVrWorkflowEnabled())
                .webBasedCommitSigningEnabled(from.webBasedCommitSigningEnabled())
                .sppRepositoryPipelineAccess(from.sppRepositoryPipelineAccess())
                .securityPolicyPipelineMustSucceed(from.securityPolicyPipelineMustSucceed())
                .mergeRequestTitleRegex(from.mergeRequestTitleRegex())
                .mergeRequestTitleRegexDescription(from.mergeRequestTitleRegexDescription())
                .cicdCatalogEnabled(from.cicdCatalogEnabled());
    }

    public GitLabProjectWithCatalogBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectWithCatalogBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWithCatalogBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWithCatalogBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabProjectWithCatalogBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectWithCatalogBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabProjectWithCatalogBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectWithCatalogBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabProjectWithCatalogBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabProjectWithCatalogBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabProjectWithCatalogBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabProjectWithCatalogBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabProjectWithCatalogBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabProjectWithCatalogBuilder readmeUrl(final String readmeUrl) {
        this.readmeUrl = readmeUrl;
        return this;
    }

    public GitLabProjectWithCatalogBuilder forksCount(final Integer forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitLabProjectWithCatalogBuilder licenseUrl(final String licenseUrl) {
        this.licenseUrl = licenseUrl;
        return this;
    }

    public GitLabProjectWithCatalogBuilder license(final GitLabLicenseBasic license) {
        this.license = license;
        return this;
    }

    public GitLabProjectWithCatalogBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabProjectWithCatalogBuilder starCount(final Integer starCount) {
        this.starCount = starCount;
        return this;
    }

    public GitLabProjectWithCatalogBuilder lastActivityAt(final Instant lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
        return this;
    }

    public GitLabProjectWithCatalogBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectWithCatalogBuilder namespace(final GitLabNamespaceBasic namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabProjectWithCatalogBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabProjectWithCatalogBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectWithCatalogBuilder forkedFromProject(final GitLabBasicProjectDetails forkedFromProject) {
        this.forkedFromProject = forkedFromProject;
        return this;
    }

    public GitLabProjectWithCatalogBuilder containerRegistryImagePrefix(final String containerRegistryImagePrefix) {
        this.containerRegistryImagePrefix = containerRegistryImagePrefix;
        return this;
    }

    public GitLabProjectWithCatalogBuilder links(final GitLabProjectWithCatalogLinks links) {
        this.links = links;
        return this;
    }

    public GitLabProjectWithCatalogBuilder markedForDeletionAt(final LocalDate markedForDeletionAt) {
        this.markedForDeletionAt = markedForDeletionAt;
        return this;
    }

    public GitLabProjectWithCatalogBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabProjectWithCatalogBuilder packagesEnabled(final Boolean packagesEnabled) {
        this.packagesEnabled = packagesEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder emptyRepo(final Boolean emptyRepo) {
        this.emptyRepo = emptyRepo;
        return this;
    }

    public GitLabProjectWithCatalogBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectWithCatalogBuilder owner(final GitLabUserBasic owner) {
        this.owner = owner;
        return this;
    }

    public GitLabProjectWithCatalogBuilder resolveOutdatedDiffDiscussions(final Boolean resolveOutdatedDiffDiscussions) {
        this.resolveOutdatedDiffDiscussions = resolveOutdatedDiffDiscussions;
        return this;
    }

    public GitLabProjectWithCatalogBuilder containerExpirationPolicy(final GitLabContainerExpirationPolicy containerExpirationPolicy) {
        this.containerExpirationPolicy = containerExpirationPolicy;
        return this;
    }

    public GitLabProjectWithCatalogBuilder repositoryObjectFormat(final String repositoryObjectFormat) {
        this.repositoryObjectFormat = repositoryObjectFormat;
        return this;
    }

    public GitLabProjectWithCatalogBuilder issuesEnabled(final Boolean issuesEnabled) {
        this.issuesEnabled = issuesEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeRequestsEnabled(final Boolean mergeRequestsEnabled) {
        this.mergeRequestsEnabled = mergeRequestsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder wikiEnabled(final Boolean wikiEnabled) {
        this.wikiEnabled = wikiEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder jobsEnabled(final Boolean jobsEnabled) {
        this.jobsEnabled = jobsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder snippetsEnabled(final Boolean snippetsEnabled) {
        this.snippetsEnabled = snippetsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder containerRegistryEnabled(final Boolean containerRegistryEnabled) {
        this.containerRegistryEnabled = containerRegistryEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder serviceDeskEnabled(final Boolean serviceDeskEnabled) {
        this.serviceDeskEnabled = serviceDeskEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder serviceDeskAddress(final String serviceDeskAddress) {
        this.serviceDeskAddress = serviceDeskAddress;
        return this;
    }

    public GitLabProjectWithCatalogBuilder canCreateMergeRequestIn(final Boolean canCreateMergeRequestIn) {
        this.canCreateMergeRequestIn = canCreateMergeRequestIn;
        return this;
    }

    public GitLabProjectWithCatalogBuilder issuesAccessLevel(final String issuesAccessLevel) {
        this.issuesAccessLevel = issuesAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder repositoryAccessLevel(final String repositoryAccessLevel) {
        this.repositoryAccessLevel = repositoryAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeRequestsAccessLevel(final String mergeRequestsAccessLevel) {
        this.mergeRequestsAccessLevel = mergeRequestsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder forkingAccessLevel(final String forkingAccessLevel) {
        this.forkingAccessLevel = forkingAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder wikiAccessLevel(final String wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder buildsAccessLevel(final String buildsAccessLevel) {
        this.buildsAccessLevel = buildsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder snippetsAccessLevel(final String snippetsAccessLevel) {
        this.snippetsAccessLevel = snippetsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder pagesAccessLevel(final String pagesAccessLevel) {
        this.pagesAccessLevel = pagesAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder analyticsAccessLevel(final String analyticsAccessLevel) {
        this.analyticsAccessLevel = analyticsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder containerRegistryAccessLevel(final String containerRegistryAccessLevel) {
        this.containerRegistryAccessLevel = containerRegistryAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder securityAndComplianceAccessLevel(final String securityAndComplianceAccessLevel) {
        this.securityAndComplianceAccessLevel = securityAndComplianceAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder releasesAccessLevel(final String releasesAccessLevel) {
        this.releasesAccessLevel = releasesAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder environmentsAccessLevel(final String environmentsAccessLevel) {
        this.environmentsAccessLevel = environmentsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder featureFlagsAccessLevel(final String featureFlagsAccessLevel) {
        this.featureFlagsAccessLevel = featureFlagsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder infrastructureAccessLevel(final String infrastructureAccessLevel) {
        this.infrastructureAccessLevel = infrastructureAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder monitorAccessLevel(final String monitorAccessLevel) {
        this.monitorAccessLevel = monitorAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder modelExperimentsAccessLevel(final String modelExperimentsAccessLevel) {
        this.modelExperimentsAccessLevel = modelExperimentsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder modelRegistryAccessLevel(final String modelRegistryAccessLevel) {
        this.modelRegistryAccessLevel = modelRegistryAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder packageRegistryAccessLevel(final String packageRegistryAccessLevel) {
        this.packageRegistryAccessLevel = packageRegistryAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabProjectWithCatalogBuilder sharedRunnersEnabled(final Boolean sharedRunnersEnabled) {
        this.sharedRunnersEnabled = sharedRunnersEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder creatorId(final Long creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mrDefaultTargetSelf(final Boolean mrDefaultTargetSelf) {
        this.mrDefaultTargetSelf = mrDefaultTargetSelf;
        return this;
    }

    public GitLabProjectWithCatalogBuilder importUrl(final String importUrl) {
        this.importUrl = importUrl;
        return this;
    }

    public GitLabProjectWithCatalogBuilder importType(final String importType) {
        this.importType = importType;
        return this;
    }

    public GitLabProjectWithCatalogBuilder importStatus(final String importStatus) {
        this.importStatus = importStatus;
        return this;
    }

    public GitLabProjectWithCatalogBuilder importError(final String importError) {
        this.importError = importError;
        return this;
    }

    public GitLabProjectWithCatalogBuilder openIssuesCount(final Integer openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitLabProjectWithCatalogBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabProjectWithCatalogBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciDefaultGitDepth(final Integer ciDefaultGitDepth) {
        this.ciDefaultGitDepth = ciDefaultGitDepth;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciDeletePipelinesInSeconds(final Integer ciDeletePipelinesInSeconds) {
        this.ciDeletePipelinesInSeconds = ciDeletePipelinesInSeconds;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciForwardDeploymentEnabled(final Boolean ciForwardDeploymentEnabled) {
        this.ciForwardDeploymentEnabled = ciForwardDeploymentEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciForwardDeploymentRollbackAllowed(final Boolean ciForwardDeploymentRollbackAllowed) {
        this.ciForwardDeploymentRollbackAllowed = ciForwardDeploymentRollbackAllowed;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciJobTokenScopeEnabled(final Boolean ciJobTokenScopeEnabled) {
        this.ciJobTokenScopeEnabled = ciJobTokenScopeEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciSeparatedCaches(final Boolean ciSeparatedCaches) {
        this.ciSeparatedCaches = ciSeparatedCaches;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciAllowForkPipelinesToRunInParentProject(final Boolean ciAllowForkPipelinesToRunInParentProject) {
        this.ciAllowForkPipelinesToRunInParentProject = ciAllowForkPipelinesToRunInParentProject;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciIdTokenSubClaimComponents(final List<String> ciIdTokenSubClaimComponents) {
        this.ciIdTokenSubClaimComponents = ciIdTokenSubClaimComponents;
        return this;
    }

    public GitLabProjectWithCatalogBuilder buildGitStrategy(final String buildGitStrategy) {
        this.buildGitStrategy = buildGitStrategy;
        return this;
    }

    public GitLabProjectWithCatalogBuilder keepLatestArtifact(final Boolean keepLatestArtifact) {
        this.keepLatestArtifact = keepLatestArtifact;
        return this;
    }

    public GitLabProjectWithCatalogBuilder restrictUserDefinedVariables(final Boolean restrictUserDefinedVariables) {
        this.restrictUserDefinedVariables = restrictUserDefinedVariables;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciPipelineVariablesMinimumOverrideRole(final String ciPipelineVariablesMinimumOverrideRole) {
        this.ciPipelineVariablesMinimumOverrideRole = ciPipelineVariablesMinimumOverrideRole;
        return this;
    }

    public GitLabProjectWithCatalogBuilder runnerTokenExpirationInterval(final Integer runnerTokenExpirationInterval) {
        this.runnerTokenExpirationInterval = runnerTokenExpirationInterval;
        return this;
    }

    public GitLabProjectWithCatalogBuilder groupRunnersEnabled(final Boolean groupRunnersEnabled) {
        this.groupRunnersEnabled = groupRunnersEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder resourceGroupDefaultProcessMode(final String resourceGroupDefaultProcessMode) {
        this.resourceGroupDefaultProcessMode = resourceGroupDefaultProcessMode;
        return this;
    }

    public GitLabProjectWithCatalogBuilder autoCancelPendingPipelines(final String autoCancelPendingPipelines) {
        this.autoCancelPendingPipelines = autoCancelPendingPipelines;
        return this;
    }

    public GitLabProjectWithCatalogBuilder buildTimeout(final Integer buildTimeout) {
        this.buildTimeout = buildTimeout;
        return this;
    }

    public GitLabProjectWithCatalogBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder autoDevopsDeployStrategy(final String autoDevopsDeployStrategy) {
        this.autoDevopsDeployStrategy = autoDevopsDeployStrategy;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciPushRepositoryForJobTokenAllowed(final Boolean ciPushRepositoryForJobTokenAllowed) {
        this.ciPushRepositoryForJobTokenAllowed = ciPushRepositoryForJobTokenAllowed;
        return this;
    }

    public GitLabProjectWithCatalogBuilder protectMergeRequestPipelines(final Boolean protectMergeRequestPipelines) {
        this.protectMergeRequestPipelines = protectMergeRequestPipelines;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciDisplayPipelineVariables(final Boolean ciDisplayPipelineVariables) {
        this.ciDisplayPipelineVariables = ciDisplayPipelineVariables;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciSkipBranchPipelinesForMrs(final Boolean ciSkipBranchPipelinesForMrs) {
        this.ciSkipBranchPipelinesForMrs = ciSkipBranchPipelinesForMrs;
        return this;
    }

    public GitLabProjectWithCatalogBuilder runnersToken(final String runnersToken) {
        this.runnersToken = runnersToken;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciConfigPath(final String ciConfigPath) {
        this.ciConfigPath = ciConfigPath;
        return this;
    }

    public GitLabProjectWithCatalogBuilder publicJobs(final Boolean publicJobs) {
        this.publicJobs = publicJobs;
        return this;
    }

    public GitLabProjectWithCatalogBuilder sharedWithGroups(final List<Map<String, Object>> sharedWithGroups) {
        this.sharedWithGroups = sharedWithGroups;
        return this;
    }

    public GitLabProjectWithCatalogBuilder onlyAllowMergeIfPipelineSucceeds(final Boolean onlyAllowMergeIfPipelineSucceeds) {
        this.onlyAllowMergeIfPipelineSucceeds = onlyAllowMergeIfPipelineSucceeds;
        return this;
    }

    public GitLabProjectWithCatalogBuilder allowMergeOnSkippedPipeline(final Boolean allowMergeOnSkippedPipeline) {
        this.allowMergeOnSkippedPipeline = allowMergeOnSkippedPipeline;
        return this;
    }

    public GitLabProjectWithCatalogBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder onlyAllowMergeIfAllDiscussionsAreResolved(final Boolean onlyAllowMergeIfAllDiscussionsAreResolved) {
        this.onlyAllowMergeIfAllDiscussionsAreResolved = onlyAllowMergeIfAllDiscussionsAreResolved;
        return this;
    }

    public GitLabProjectWithCatalogBuilder removeSourceBranchAfterMerge(final Boolean removeSourceBranchAfterMerge) {
        this.removeSourceBranchAfterMerge = removeSourceBranchAfterMerge;
        return this;
    }

    public GitLabProjectWithCatalogBuilder printingMergeRequestLinkEnabled(final Boolean printingMergeRequestLinkEnabled) {
        this.printingMergeRequestLinkEnabled = printingMergeRequestLinkEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeMethod(final String mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitLabProjectWithCatalogBuilder squashOption(final String squashOption) {
        this.squashOption = squashOption;
        return this;
    }

    public GitLabProjectWithCatalogBuilder automaticRebaseEnabled(final Boolean automaticRebaseEnabled) {
        this.automaticRebaseEnabled = automaticRebaseEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder enforceAuthChecksOnUploads(final Boolean enforceAuthChecksOnUploads) {
        this.enforceAuthChecksOnUploads = enforceAuthChecksOnUploads;
        return this;
    }

    public GitLabProjectWithCatalogBuilder suggestionCommitMessage(final String suggestionCommitMessage) {
        this.suggestionCommitMessage = suggestionCommitMessage;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeCommitTemplate(final String mergeCommitTemplate) {
        this.mergeCommitTemplate = mergeCommitTemplate;
        return this;
    }

    public GitLabProjectWithCatalogBuilder squashCommitTemplate(final String squashCommitTemplate) {
        this.squashCommitTemplate = squashCommitTemplate;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mrDefaultTitleTemplate(final String mrDefaultTitleTemplate) {
        this.mrDefaultTitleTemplate = mrDefaultTitleTemplate;
        return this;
    }

    public GitLabProjectWithCatalogBuilder issueBranchTemplate(final String issueBranchTemplate) {
        this.issueBranchTemplate = issueBranchTemplate;
        return this;
    }

    public GitLabProjectWithCatalogBuilder statistics(final GitLabProjectStatistics statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabProjectWithCatalogBuilder warnAboutPotentiallyUnwantedCharacters(final Boolean warnAboutPotentiallyUnwantedCharacters) {
        this.warnAboutPotentiallyUnwantedCharacters = warnAboutPotentiallyUnwantedCharacters;
        return this;
    }

    public GitLabProjectWithCatalogBuilder autocloseReferencedIssues(final Boolean autocloseReferencedIssues) {
        this.autocloseReferencedIssues = autocloseReferencedIssues;
        return this;
    }

    public GitLabProjectWithCatalogBuilder maxArtifactsSize(final Long maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabProjectWithCatalogBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mirror(final Boolean mirror) {
        this.mirror = mirror;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mirrorUserId(final Long mirrorUserId) {
        this.mirrorUserId = mirrorUserId;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mirrorTriggerBuilds(final Boolean mirrorTriggerBuilds) {
        this.mirrorTriggerBuilds = mirrorTriggerBuilds;
        return this;
    }

    public GitLabProjectWithCatalogBuilder onlyMirrorProtectedBranches(final Boolean onlyMirrorProtectedBranches) {
        this.onlyMirrorProtectedBranches = onlyMirrorProtectedBranches;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mirrorOverwritesDivergedBranches(final Boolean mirrorOverwritesDivergedBranches) {
        this.mirrorOverwritesDivergedBranches = mirrorOverwritesDivergedBranches;
        return this;
    }

    public GitLabProjectWithCatalogBuilder externalAuthorizationClassificationLabel(final String externalAuthorizationClassificationLabel) {
        this.externalAuthorizationClassificationLabel = externalAuthorizationClassificationLabel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder requirementsEnabled(final Boolean requirementsEnabled) {
        this.requirementsEnabled = requirementsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder requirementsAccessLevel(final String requirementsAccessLevel) {
        this.requirementsAccessLevel = requirementsAccessLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder securityAndComplianceEnabled(final Boolean securityAndComplianceEnabled) {
        this.securityAndComplianceEnabled = securityAndComplianceEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder secretPushProtectionEnabled(final Boolean secretPushProtectionEnabled) {
        this.secretPushProtectionEnabled = secretPushProtectionEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder preReceiveSecretDetectionEnabled(final Boolean preReceiveSecretDetectionEnabled) {
        this.preReceiveSecretDetectionEnabled = preReceiveSecretDetectionEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder complianceFrameworks(final List<String> complianceFrameworks) {
        this.complianceFrameworks = complianceFrameworks;
        return this;
    }

    public GitLabProjectWithCatalogBuilder issuesTemplate(final String issuesTemplate) {
        this.issuesTemplate = issuesTemplate;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeRequestsTemplate(final String mergeRequestsTemplate) {
        this.mergeRequestsTemplate = mergeRequestsTemplate;
        return this;
    }

    public GitLabProjectWithCatalogBuilder ciRestrictPipelineCancellationRole(final String ciRestrictPipelineCancellationRole) {
        this.ciRestrictPipelineCancellationRole = ciRestrictPipelineCancellationRole;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergePipelinesEnabled(final Boolean mergePipelinesEnabled) {
        this.mergePipelinesEnabled = mergePipelinesEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeTrainsEnabled(final Boolean mergeTrainsEnabled) {
        this.mergeTrainsEnabled = mergeTrainsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeTrainsSkipTrainAllowed(final Boolean mergeTrainsSkipTrainAllowed) {
        this.mergeTrainsSkipTrainAllowed = mergeTrainsSkipTrainAllowed;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeTrainEnforcement(final String mergeTrainEnforcement) {
        this.mergeTrainEnforcement = mergeTrainEnforcement;
        return this;
    }

    public GitLabProjectWithCatalogBuilder maxPipelinesPerMergeTrain(final Integer maxPipelinesPerMergeTrain) {
        this.maxPipelinesPerMergeTrain = maxPipelinesPerMergeTrain;
        return this;
    }

    public GitLabProjectWithCatalogBuilder onlyAllowMergeIfAllStatusChecksPassed(final Boolean onlyAllowMergeIfAllStatusChecksPassed) {
        this.onlyAllowMergeIfAllStatusChecksPassed = onlyAllowMergeIfAllStatusChecksPassed;
        return this;
    }

    public GitLabProjectWithCatalogBuilder allowPipelineTriggerApproveDeployment(final Boolean allowPipelineTriggerApproveDeployment) {
        this.allowPipelineTriggerApproveDeployment = allowPipelineTriggerApproveDeployment;
        return this;
    }

    public GitLabProjectWithCatalogBuilder preventMergeWithoutJiraIssue(final Boolean preventMergeWithoutJiraIssue) {
        this.preventMergeWithoutJiraIssue = preventMergeWithoutJiraIssue;
        return this;
    }

    public GitLabProjectWithCatalogBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoCodeReviewDefaultLevel(final String duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabProjectWithCatalogBuilder reviewerAssignmentStrategy(final String reviewerAssignmentStrategy) {
        this.reviewerAssignmentStrategy = reviewerAssignmentStrategy;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoRemoteFlowsEnabled(final Boolean duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoFoundationalFlowsEnabled(final Boolean duoFoundationalFlowsEnabled) {
        this.duoFoundationalFlowsEnabled = duoFoundationalFlowsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoScheduledAutomationsEnabled(final Boolean duoScheduledAutomationsEnabled) {
        this.duoScheduledAutomationsEnabled = duoScheduledAutomationsEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoSastFpDetectionEnabled(final Boolean duoSastFpDetectionEnabled) {
        this.duoSastFpDetectionEnabled = duoSastFpDetectionEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoSecretDetectionFpEnabled(final Boolean duoSecretDetectionFpEnabled) {
        this.duoSecretDetectionFpEnabled = duoSecretDetectionFpEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoDependencyBumpBreakingChangesEnabled(final Boolean duoDependencyBumpBreakingChangesEnabled) {
        this.duoDependencyBumpBreakingChangesEnabled = duoDependencyBumpBreakingChangesEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder duoSastVrWorkflowEnabled(final Boolean duoSastVrWorkflowEnabled) {
        this.duoSastVrWorkflowEnabled = duoSastVrWorkflowEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabProjectWithCatalogBuilder sppRepositoryPipelineAccess(final Boolean sppRepositoryPipelineAccess) {
        this.sppRepositoryPipelineAccess = sppRepositoryPipelineAccess;
        return this;
    }

    public GitLabProjectWithCatalogBuilder securityPolicyPipelineMustSucceed(final Boolean securityPolicyPipelineMustSucceed) {
        this.securityPolicyPipelineMustSucceed = securityPolicyPipelineMustSucceed;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeRequestTitleRegex(final String mergeRequestTitleRegex) {
        this.mergeRequestTitleRegex = mergeRequestTitleRegex;
        return this;
    }

    public GitLabProjectWithCatalogBuilder mergeRequestTitleRegexDescription(final String mergeRequestTitleRegexDescription) {
        this.mergeRequestTitleRegexDescription = mergeRequestTitleRegexDescription;
        return this;
    }

    public GitLabProjectWithCatalogBuilder cicdCatalogEnabled(final Boolean cicdCatalogEnabled) {
        this.cicdCatalogEnabled = cicdCatalogEnabled;
        return this;
    }

    public GitLabProjectWithCatalog build() {
        return new GitLabProjectWithCatalog(id, description, name, nameWithNamespace, path, pathWithNamespace, createdAt, defaultBranch, tagList, topics, sshUrlToRepo, httpUrlToRepo, webUrl, readmeUrl, forksCount, licenseUrl, license, avatarUrl, starCount, lastActivityAt, visibility, namespace, customAttributes, repositoryStorage, forkedFromProject, containerRegistryImagePrefix, links, markedForDeletionAt, markedForDeletionOn, packagesEnabled, emptyRepo, archived, owner, resolveOutdatedDiffDiscussions, containerExpirationPolicy, repositoryObjectFormat, issuesEnabled, mergeRequestsEnabled, wikiEnabled, jobsEnabled, snippetsEnabled, containerRegistryEnabled, serviceDeskEnabled, serviceDeskAddress, canCreateMergeRequestIn, issuesAccessLevel, repositoryAccessLevel, mergeRequestsAccessLevel, forkingAccessLevel, wikiAccessLevel, buildsAccessLevel, snippetsAccessLevel, pagesAccessLevel, analyticsAccessLevel, containerRegistryAccessLevel, securityAndComplianceAccessLevel, releasesAccessLevel, environmentsAccessLevel, featureFlagsAccessLevel, infrastructureAccessLevel, monitorAccessLevel, modelExperimentsAccessLevel, modelRegistryAccessLevel, packageRegistryAccessLevel, emailsDisabled, emailsEnabled, showDiffPreviewInEmail, sharedRunnersEnabled, lfsEnabled, creatorId, mrDefaultTargetSelf, importUrl, importType, importStatus, importError, openIssuesCount, descriptionHtml, updatedAt, ciDefaultGitDepth, ciDeletePipelinesInSeconds, ciForwardDeploymentEnabled, ciForwardDeploymentRollbackAllowed, ciJobTokenScopeEnabled, ciSeparatedCaches, ciAllowForkPipelinesToRunInParentProject, ciIdTokenSubClaimComponents, buildGitStrategy, keepLatestArtifact, restrictUserDefinedVariables, ciPipelineVariablesMinimumOverrideRole, runnerTokenExpirationInterval, groupRunnersEnabled, resourceGroupDefaultProcessMode, autoCancelPendingPipelines, buildTimeout, autoDevopsEnabled, autoDevopsDeployStrategy, ciPushRepositoryForJobTokenAllowed, protectMergeRequestPipelines, ciDisplayPipelineVariables, ciSkipBranchPipelinesForMrs, runnersToken, ciConfigPath, publicJobs, sharedWithGroups, onlyAllowMergeIfPipelineSucceeds, allowMergeOnSkippedPipeline, requestAccessEnabled, onlyAllowMergeIfAllDiscussionsAreResolved, removeSourceBranchAfterMerge, printingMergeRequestLinkEnabled, mergeMethod, squashOption, automaticRebaseEnabled, enforceAuthChecksOnUploads, suggestionCommitMessage, mergeCommitTemplate, squashCommitTemplate, mrDefaultTitleTemplate, issueBranchTemplate, statistics, warnAboutPotentiallyUnwantedCharacters, autocloseReferencedIssues, maxArtifactsSize, approvalsBeforeMerge, mirror, mirrorUserId, mirrorTriggerBuilds, onlyMirrorProtectedBranches, mirrorOverwritesDivergedBranches, externalAuthorizationClassificationLabel, requirementsEnabled, requirementsAccessLevel, securityAndComplianceEnabled, secretPushProtectionEnabled, preReceiveSecretDetectionEnabled, complianceFrameworks, issuesTemplate, mergeRequestsTemplate, ciRestrictPipelineCancellationRole, mergePipelinesEnabled, mergeTrainsEnabled, mergeTrainsSkipTrainAllowed, mergeTrainEnforcement, maxPipelinesPerMergeTrain, onlyAllowMergeIfAllStatusChecksPassed, allowPipelineTriggerApproveDeployment, preventMergeWithoutJiraIssue, autoDuoCodeReviewEnabled, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, reviewerAssignmentStrategy, duoRemoteFlowsEnabled, duoFoundationalFlowsEnabled, duoScheduledAutomationsEnabled, duoSastFpDetectionEnabled, duoSecretDetectionFpEnabled, duoDependencyBumpBreakingChangesEnabled, duoSastVrWorkflowEnabled, webBasedCommitSigningEnabled, sppRepositoryPipelineAccess, securityPolicyPipelineMustSucceed, mergeRequestTitleRegex, mergeRequestTitleRegexDescription, cicdCatalogEnabled);
    }
}
