package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class ProjectsCatalogFixtures {

    private ProjectsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAiExternalAgentsIdentity aiExternalAgentsIdentity() {
        return GitLabAiExternalAgentsIdentityBuilder.builder()
                .id(3_000_000_000L)
                .agentType("claude-code")
                .revokedAt("revoked_at")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabAiExternalAgentsSession aiExternalAgentsSession() {
        return GitLabAiExternalAgentsSessionBuilder.builder()
                .id(3_000_000_000L)
                .agentType("claude-code")
                .userId(3_000_000_000L)
                .status("running")
                .flowType("external_agent")
                .glabVersion("glab 1.121.0 (abc1234)")
                .agentVersion("2.1.295")
                .syncType("hook")
                .externalXid("uuid")
                .parentExternalXid("agent-session-1")
                .sessionStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .sessionFinishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabAnalyticsDeploymentFrequency analyticsDeploymentFrequency() {
        return GitLabAnalyticsDeploymentFrequencyBuilder.builder()
                .value(1)
                .from(LocalDate.parse("2026-01-01"))
                .to(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabCiCatalogResourcesVersion ciCatalogResourcesVersion() {
        return GitLabCiCatalogResourcesVersionBuilder.builder()
                .catalogUrl("https://gitlab.example.com/explore/catalog/my-namespace/my-component-project")
                .build();
    }

    public static GitLabGroupAccess groupAccess() {
        return GitLabGroupAccessBuilder.builder()
                .accessLevel(1)
                .notificationLevel(1)
                .build();
    }

    public static GitLabManagedLicense managedLicense() {
        return GitLabManagedLicenseBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .approvalStatus("approval_status")
                .build();
    }

    public static GitLabMlMlflowArtifactsArtifact mlMlflowArtifactsArtifact() {
        return GitLabMlMlflowArtifactsArtifactBuilder.builder()
                .path("path")
                .fileSize(3_000_000_000L)
                .isDir(true)
                .build();
    }

    public static GitLabMlMlflowArtifactsArtifactsList mlMlflowArtifactsArtifactsList() {
        return GitLabMlMlflowArtifactsArtifactsListBuilder.builder()
                .files(List.of(mlMlflowArtifactsArtifact()))
                .build();
    }

    public static GitLabMlMlflowExperiment mlMlflowExperiment() {
        return GitLabMlMlflowExperimentBuilder.builder()
                .experimentId("1")
                .name("my_experiment")
                .lifecycleStage("active")
                .artifactLocation("artifact_location")
                .tags(List.of(mlMlflowKeyValue()))
                .build();
    }

    public static GitLabMlMlflowGetDownload mlMlflowGetDownload() {
        return GitLabMlMlflowGetDownloadBuilder.builder()
                .artifactUri("artifact_uri")
                .build();
    }

    public static GitLabMlMlflowGetExperiment mlMlflowGetExperiment() {
        return GitLabMlMlflowGetExperimentBuilder.builder()
                .experiment(mlMlflowExperiment())
                .build();
    }

    public static GitLabMlMlflowGetLatestVersions mlMlflowGetLatestVersions() {
        return GitLabMlMlflowGetLatestVersionsBuilder.builder()
                .modelVersions(List.of(mlMlflowModelVersion()))
                .build();
    }

    public static GitLabMlMlflowGetMetricHistory mlMlflowGetMetricHistory() {
        return GitLabMlMlflowGetMetricHistoryBuilder.builder()
                .metrics(List.of(mlMlflowMetric()))
                .nextPageToken("next_page_token")
                .build();
    }

    public static GitLabMlMlflowGetModelVersion mlMlflowGetModelVersion() {
        return GitLabMlMlflowGetModelVersionBuilder.builder()
                .modelVersion(mlMlflowModelVersion())
                .build();
    }

    public static GitLabMlMlflowGetRegisteredModel mlMlflowGetRegisteredModel() {
        return GitLabMlMlflowGetRegisteredModelBuilder.builder()
                .registeredModel(mlMlflowRegisteredModel())
                .build();
    }

    public static GitLabMlMlflowGetRun mlMlflowGetRun() {
        return GitLabMlMlflowGetRunBuilder.builder().run(mlMlflowRun()).build();
    }

    public static GitLabMlMlflowKeyValue mlMlflowKeyValue() {
        return GitLabMlMlflowKeyValueBuilder.builder().key("key").value("value").build();
    }

    public static GitLabMlMlflowListExperiment mlMlflowListExperiment() {
        return GitLabMlMlflowListExperimentBuilder.builder()
                .experiments(List.of(mlMlflowExperiment()))
                .nextPageToken("next_page_token")
                .build();
    }

    public static GitLabMlMlflowListRegisteredModels mlMlflowListRegisteredModels() {
        return GitLabMlMlflowListRegisteredModelsBuilder.builder()
                .registeredModels(List.of(mlMlflowRegisteredModel()))
                .nextPageToken("next_page_token")
                .build();
    }

    public static GitLabMlMlflowMetric mlMlflowMetric() {
        return GitLabMlMlflowMetricBuilder.builder()
                .key("key")
                .value(1.5)
                .timestamp(Instant.ofEpochMilli(1767225600000L))
                .step(1)
                .build();
    }

    public static GitLabMlMlflowModelVersion mlMlflowModelVersion() {
        return GitLabMlMlflowModelVersionBuilder.builder()
                .name("name")
                .version("version")
                .creationTimestamp(3_000_000_000L)
                .lastUpdatedTimestamp(3_000_000_000L)
                .userId("user_id")
                .currentStage("development")
                .description("description")
                .source("source")
                .runId("run_id")
                .status("READY")
                .statusMessage("status_message")
                .tags(List.of(mlMlflowKeyValue()))
                .runLink("run_link")
                .aliases(List.of("alias"))
                .build();
    }

    public static GitLabMlMlflowNewExperiment mlMlflowNewExperiment() {
        return GitLabMlMlflowNewExperimentBuilder.builder().experimentId("1").build();
    }

    public static GitLabMlMlflowRegisteredModel mlMlflowRegisteredModel() {
        return GitLabMlMlflowRegisteredModelBuilder.builder()
                .name("name")
                .creationTimestamp(3_000_000_000L)
                .lastUpdatedTimestamp(3_000_000_000L)
                .description("description")
                .userId("user_id")
                .tags(List.of(mlMlflowKeyValue()))
                .latestVersions(List.of(mlMlflowModelVersion()))
                .build();
    }

    public static GitLabMlMlflowRun mlMlflowRun() {
        return GitLabMlMlflowRunBuilder.builder()
                .info(mlMlflowRunInfo())
                .data(mlMlflowRunData())
                .build();
    }

    public static GitLabMlMlflowRunData mlMlflowRunData() {
        return GitLabMlMlflowRunDataBuilder.builder()
                .metrics(List.of(mlMlflowMetric()))
                .params(List.of(mlMlflowKeyValue()))
                .tags(List.of(mlMlflowKeyValue()))
                .build();
    }

    public static GitLabMlMlflowRunInfo mlMlflowRunInfo() {
        return GitLabMlMlflowRunInfoBuilder.builder()
                .runId("run_id")
                .runUuid("run_uuid")
                .experimentId("experiment_id")
                .startTime(Instant.ofEpochMilli(1767225600000L))
                .endTime(Instant.ofEpochMilli(1767225600000L))
                .runName("run_name")
                .status("FINISHED")
                .artifactUri("artifact_uri")
                .lifecycleStage("active")
                .userId("user_id")
                .build();
    }

    public static GitLabMlMlflowSearchExperiments mlMlflowSearchExperiments() {
        return GitLabMlMlflowSearchExperimentsBuilder.builder()
                .experiments(List.of(mlMlflowExperiment()))
                .nextPageToken("next_page_token")
                .build();
    }

    public static GitLabMlMlflowSearchRuns mlMlflowSearchRuns() {
        return GitLabMlMlflowSearchRunsBuilder.builder()
                .runs(List.of(mlMlflowRun()))
                .nextPageToken("next_page_token")
                .build();
    }

    public static GitLabMlMlflowUpdateRun mlMlflowUpdateRun() {
        return GitLabMlMlflowUpdateRunBuilder.builder()
                .runInfo(mlMlflowRunInfo())
                .build();
    }

    public static GitLabProjectAccess projectAccess() {
        return GitLabProjectAccessBuilder.builder()
                .accessLevel(1)
                .notificationLevel(1)
                .build();
    }

    public static GitLabProjectApprovalRule projectApprovalRule() {
        return GitLabProjectApprovalRuleBuilder.builder()
                .id(3_000_000_000L)
                .name("QA")
                .ruleType("regular")
                .eligibleApprovers(List.of(CommonCatalogFixtures.userBasic()))
                .approvalsRequired(1)
                .users(List.of(CommonCatalogFixtures.userBasic()))
                .groups(List.of(CommonCatalogFixtures.group()))
                .containsHiddenGroups(true)
                .reportType("report_type")
                .protectedBranches(List.of(CommonCatalogFixtures.protectedBranch()))
                .appliesToAllProtectedBranches(true)
                .coverageMinimumThreshold(1.5)
                .build();
    }

    public static GitLabProjectApprovalSettingRule projectApprovalSettingRule() {
        return GitLabProjectApprovalSettingRuleBuilder.builder()
                .id(3_000_000_000L)
                .name("QA")
                .ruleType("regular")
                .approvalsRequired(1)
                .users(List.of(CommonCatalogFixtures.userBasic()))
                .groups(List.of(CommonCatalogFixtures.group()))
                .containsHiddenGroups(true)
                .reportType("report_type")
                .protectedBranches(List.of(CommonCatalogFixtures.protectedBranch()))
                .appliesToAllProtectedBranches(true)
                .coverageMinimumThreshold(1.5)
                .approvers(List.of(CommonCatalogFixtures.userBasic()))
                .scanners(List.of("scanner"))
                .vulnerabilitiesAllowed(1)
                .severityLevels(List.of("severity_level"))
                .vulnerabilityStates(List.of("vulnerability_state"))
                .build();
    }

    public static GitLabProjectApprovalSettings projectApprovalSettings() {
        return GitLabProjectApprovalSettingsBuilder.builder()
                .rules(List.of(projectApprovalSettingRule()))
                .fallbackApprovalsRequired(1)
                .build();
    }

    public static GitLabProjectCreateAiAgentAuditEvent projectCreateAiAgentAuditEvent() {
        return GitLabProjectCreateAiAgentAuditEventBuilder.builder()
                .eventName("event_name")
                .cloudEventId("123e4567-e89b-12d3-a456-426614174000")
                .occurredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .details(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectCreateAiAgentAuditEventPayload projectCreateAiAgentAuditEventPayload() {
        return GitLabProjectCreateAiAgentAuditEventPayloadBuilder.builder()
                .sessionId(3_000_000_000L)
                .events(List.of(projectCreateAiAgentAuditEvent()))
                .build();
    }

    public static GitLabProjectCreateAiAgentIdentityPayload projectCreateAiAgentIdentityPayload() {
        return GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder()
                .agentType(GitLabProjectCreateAiAgentIdentityAgentType.CLAUDE_CODE)
                .machineFingerprint("machine_fingerprint")
                .build();
    }

    public static GitLabProjectCreateAiAgentSessionPayload projectCreateAiAgentSessionPayload() {
        return GitLabProjectCreateAiAgentSessionPayloadBuilder.builder()
                .agentType(GitLabProjectCreateAiAgentSessionAgentType.CLAUDE_CODE)
                .agentIdentityId(3_000_000_000L)
                .syncType(GitLabProjectCreateAiAgentSessionSyncType.HOOK)
                .goal("goal")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .idempotencyKey("idempotency_key")
                .workflowDefinition("workflow_definition")
                .glabVersion("glab_version")
                .agentVersion("agent_version")
                .parentIdempotencyKey("parent_idempotency_key")
                .build();
    }

    public static GitLabProjectCreateApprovalRulePayload projectCreateApprovalRulePayload() {
        return GitLabProjectCreateApprovalRulePayloadBuilder.builder()
                .name("name")
                .approvalsRequired(1)
                .ruleType("regular")
                .users(List.of(3_000_000_000L))
                .userIds(List.of(3_000_000_000L))
                .groups(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .usernames(List.of("username"))
                .protectedBranchIds(List.of(3_000_000_000L))
                .appliesToAllProtectedBranches(true)
                .reportType(GitLabProjectCreateApprovalRuleReportType.CODE_COVERAGE)
                .coverageMinimumThreshold(1.5)
                .vulnerabilitiesAllowed(1)
                .scanners(List.of("scanner"))
                .severityLevels(List.of("severity_level"))
                .vulnerabilityStates(List.of("vulnerability_state"))
                .build();
    }

    public static GitLabProjectCreateApprovalSettingsRulePayload projectCreateApprovalSettingsRulePayload() {
        return GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder()
                .name("name")
                .approvalsRequired(1)
                .ruleType("regular")
                .users(List.of(3_000_000_000L))
                .userIds(List.of(3_000_000_000L))
                .groups(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .usernames(List.of("username"))
                .protectedBranchIds(List.of(3_000_000_000L))
                .appliesToAllProtectedBranches(true)
                .reportType(GitLabProjectCreateApprovalSettingsRuleReportType.CODE_COVERAGE)
                .coverageMinimumThreshold(1.5)
                .vulnerabilitiesAllowed(1)
                .scanners(List.of("scanner"))
                .severityLevels(List.of("severity_level"))
                .vulnerabilityStates(List.of("vulnerability_state"))
                .build();
    }

    public static GitLabProjectCreateContainerExpirationPolicyAttributes
            projectCreateContainerExpirationPolicyAttributes() {
        return GitLabProjectCreateContainerExpirationPolicyAttributesBuilder.builder()
                .cadence("cadence")
                .keepN(1)
                .olderThan("older_than")
                .nameRegex("name_regex")
                .nameRegexKeep("name_regex_keep")
                .enabled(true)
                .build();
    }

    public static GitLabProjectCreateDependencyListExportPayload projectCreateDependencyListExportPayload() {
        return GitLabProjectCreateDependencyListExportPayloadBuilder.builder()
                .sendEmail(true)
                .exportType(GitLabProjectCreateDependencyListExportType.DEPENDENCY_LIST)
                .separateComponentGroupAndName(true)
                .build();
    }

    public static GitLabProjectCreateManagedLicensePayload projectCreateManagedLicensePayload() {
        return GitLabProjectCreateManagedLicensePayloadBuilder.builder()
                .name("MIT")
                .approvalStatus(GitLabProjectCreateManagedLicenseApprovalStatus.ALLOWED)
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowExperimentPayload
            projectCreateMlMlflowApiMlflowExperimentPayload() {
        return GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder.builder()
                .name("name")
                .tags(List.of(projectCreateMlMlflowApiMlflowExperimentTag()))
                .artifactLocation("artifact_location")
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowExperimentTag projectCreateMlMlflowApiMlflowExperimentTag() {
        return GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload
            projectCreateMlMlflowApiMlflowModelVersionPayload() {
        return GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder.builder()
                .name("name")
                .description("description")
                .tags(List.of(projectCreateMlMlflowApiMlflowModelVersionTag()))
                .runId("run_id")
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowModelVersionTag projectCreateMlMlflowApiMlflowModelVersionTag() {
        return GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload
            projectCreateMlMlflowApiMlflowRegisteredModelPayload() {
        return GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder.builder()
                .name("name")
                .description("description")
                .tags(List.of(projectCreateMlMlflowApiMlflowRegisteredModelTag()))
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag
            projectCreateMlMlflowApiMlflowRegisteredModelTag() {
        return GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRunPayload projectCreateMlMlflowApiMlflowRunPayload() {
        return GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder.builder()
                .experimentId(3_000_000_000L)
                .startTime(Instant.ofEpochMilli(1767225600000L))
                .userId("user_id")
                .tags(List.of(projectCreateMlMlflowApiMlflowRunTag()))
                .runName("run_name")
                .build();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRunTag projectCreateMlMlflowApiMlflowRunTag() {
        return GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectCreatePayload projectCreatePayload() {
        return GitLabProjectCreatePayloadBuilder.builder()
                .name("New Project")
                .defaultBranch("main")
                .description("description")
                .buildGitStrategy(GitLabProjectCreateBuildGitStrategy.FETCH)
                .buildTimeout(1)
                .autoCancelPendingPipelines(GitLabProjectCreateAutoCancelPendingPipelines.DISABLED)
                .ciConfigPath("ci_config_path")
                .serviceDeskEnabled(true)
                .issuesEnabled(true)
                .mergeRequestsEnabled(true)
                .wikiEnabled(true)
                .jobsEnabled(true)
                .snippetsEnabled(true)
                .issuesAccessLevel(GitLabProjectCreateIssuesAccessLevel.DISABLED)
                .repositoryAccessLevel(GitLabProjectCreateRepositoryAccessLevel.DISABLED)
                .mergeRequestsAccessLevel(GitLabProjectCreateMergeRequestsAccessLevel.DISABLED)
                .forkingAccessLevel(GitLabProjectCreateForkingAccessLevel.DISABLED)
                .wikiAccessLevel(GitLabProjectCreateWikiAccessLevel.DISABLED)
                .buildsAccessLevel(GitLabProjectCreateBuildsAccessLevel.DISABLED)
                .snippetsAccessLevel(GitLabProjectCreateSnippetsAccessLevel.DISABLED)
                .packageRegistryAccessLevel(GitLabProjectCreatePackageRegistryAccessLevel.DISABLED)
                .pagesAccessLevel(GitLabProjectCreatePagesAccessLevel.DISABLED)
                .analyticsAccessLevel(GitLabProjectCreateAnalyticsAccessLevel.DISABLED)
                .containerRegistryAccessLevel(GitLabProjectCreateContainerRegistryAccessLevel.DISABLED)
                .securityAndComplianceAccessLevel(GitLabProjectCreateSecurityAndComplianceAccessLevel.DISABLED)
                .releasesAccessLevel(GitLabProjectCreateReleasesAccessLevel.DISABLED)
                .environmentsAccessLevel(GitLabProjectCreateEnvironmentsAccessLevel.DISABLED)
                .featureFlagsAccessLevel(GitLabProjectCreateFeatureFlagsAccessLevel.DISABLED)
                .infrastructureAccessLevel(GitLabProjectCreateInfrastructureAccessLevel.DISABLED)
                .monitorAccessLevel(GitLabProjectCreateMonitorAccessLevel.DISABLED)
                .modelExperimentsAccessLevel(GitLabProjectCreateModelExperimentsAccessLevel.DISABLED)
                .modelRegistryAccessLevel(GitLabProjectCreateModelRegistryAccessLevel.DISABLED)
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDefaultAwardEmojis(true)
                .showDiffPreviewInEmail(true)
                .warnAboutPotentiallyUnwantedCharacters(true)
                .enforceAuthChecksOnUploads(true)
                .sharedRunnersEnabled(true)
                .groupRunnersEnabled(true)
                .resourceGroupDefaultProcessMode(GitLabProjectCreateResourceGroupDefaultProcessMode.UNORDERED)
                .resolveOutdatedDiffDiscussions(true)
                .removeSourceBranchAfterMerge(true)
                .packagesEnabled(true)
                .containerRegistryEnabled(true)
                .containerExpirationPolicyAttributes(projectCreateContainerExpirationPolicyAttributes())
                .lfsEnabled(true)
                .visibility(GitLabProjectCreateVisibility.PRIVATE)
                .publicBuilds(true)
                .publicJobs(true)
                .requestAccessEnabled(true)
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .tagList(List.of("tag_list"))
                .topics(List.of("topic"))
                .printingMergeRequestLinkEnabled(true)
                .mergeMethod(GitLabProjectCreateMergeMethod.FF)
                .suggestionCommitMessage("suggestion_commit_message")
                .mergeCommitTemplate("merge_commit_template")
                .squashCommitTemplate("squash_commit_template")
                .issueBranchTemplate("issue_branch_template")
                .autoDevopsEnabled(true)
                .autoDevopsDeployStrategy(GitLabProjectCreateAutoDevopsDeployStrategy.CONTINUOUS)
                .autocloseReferencedIssues(true)
                .repositoryStorage("repository_storage")
                .squashOption(GitLabProjectCreateSquashOption.NEVER)
                .mrDefaultTargetSelf(true)
                .mrDefaultTitleTemplate("mr_default_title_template")
                .cicdCatalogEnabled(true)
                .onlyAllowMergeIfAllStatusChecksPassed(true)
                .approvalsBeforeMerge(1)
                .mirror(true)
                .mirrorTriggerBuilds(true)
                .externalAuthorizationClassificationLabel("external_authorization_classification_label")
                .requirementsAccessLevel(GitLabProjectCreateRequirementsAccessLevel.DISABLED)
                .preventMergeWithoutJiraIssue(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewDecisionsEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel(GitLabProjectCreateDuoCodeReviewDefaultLevel.LITE)
                .duoRemoteFlowsEnabled(true)
                .duoSastFpDetectionEnabled(true)
                .duoSecretDetectionFpEnabled(true)
                .duoDependencyBumpBreakingChangesEnabled(true)
                .duoSastVrWorkflowEnabled(true)
                .sppRepositoryPipelineAccess(true)
                .mergeRequestTitleRegex("merge_request_title_regex")
                .mergeRequestTitleRegexDescription("merge_request_title_regex_description")
                .repositoryObjectFormat(GitLabProjectCreateRepositoryObjectFormat.SHA1)
                .initializeWithReadme(true)
                .useCustomTemplate(true)
                .groupWithProjectTemplatesId(3_000_000_000L)
                .namespaceId(3_000_000_000L)
                .importUrl("import_url")
                .build();
    }

    public static GitLabProjectCreateRepositoryStorageMovePayload projectCreateRepositoryStorageMovePayload() {
        return GitLabProjectCreateRepositoryStorageMovePayloadBuilder.builder()
                .destinationStorageName("destination_storage_name")
                .build();
    }

    public static GitLabProjectCreateSecurityScansSastPayload projectCreateSecurityScansSastPayload() {
        return GitLabProjectCreateSecurityScansSastPayloadBuilder.builder()
                .filePath("file_path")
                .content("content")
                .build();
    }

    public static GitLabProjectCreateUserContainerExpirationPolicyAttributes
            projectCreateUserContainerExpirationPolicyAttributes() {
        return GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder.builder()
                .cadence("cadence")
                .keepN(1)
                .olderThan("older_than")
                .nameRegex("name_regex")
                .nameRegexKeep("name_regex_keep")
                .enabled(true)
                .build();
    }

    public static GitLabProjectCreateUserPayload projectCreateUserPayload() {
        return GitLabProjectCreateUserPayloadBuilder.builder()
                .name("New Project")
                .path("new_project")
                .defaultBranch("main")
                .description("description")
                .buildGitStrategy(GitLabProjectCreateUserBuildGitStrategy.FETCH)
                .buildTimeout(1)
                .autoCancelPendingPipelines(GitLabProjectCreateUserAutoCancelPendingPipelines.DISABLED)
                .ciConfigPath("ci_config_path")
                .serviceDeskEnabled(true)
                .issuesEnabled(true)
                .mergeRequestsEnabled(true)
                .wikiEnabled(true)
                .jobsEnabled(true)
                .snippetsEnabled(true)
                .issuesAccessLevel(GitLabProjectCreateUserIssuesAccessLevel.DISABLED)
                .repositoryAccessLevel(GitLabProjectCreateUserRepositoryAccessLevel.DISABLED)
                .mergeRequestsAccessLevel(GitLabProjectCreateUserMergeRequestsAccessLevel.DISABLED)
                .forkingAccessLevel(GitLabProjectCreateUserForkingAccessLevel.DISABLED)
                .wikiAccessLevel(GitLabProjectCreateUserWikiAccessLevel.DISABLED)
                .buildsAccessLevel(GitLabProjectCreateUserBuildsAccessLevel.DISABLED)
                .snippetsAccessLevel(GitLabProjectCreateUserSnippetsAccessLevel.DISABLED)
                .packageRegistryAccessLevel(GitLabProjectCreateUserPackageRegistryAccessLevel.DISABLED)
                .pagesAccessLevel(GitLabProjectCreateUserPagesAccessLevel.DISABLED)
                .analyticsAccessLevel(GitLabProjectCreateUserAnalyticsAccessLevel.DISABLED)
                .containerRegistryAccessLevel(GitLabProjectCreateUserContainerRegistryAccessLevel.DISABLED)
                .securityAndComplianceAccessLevel(GitLabProjectCreateUserSecurityAndComplianceAccessLevel.DISABLED)
                .releasesAccessLevel(GitLabProjectCreateUserReleasesAccessLevel.DISABLED)
                .environmentsAccessLevel(GitLabProjectCreateUserEnvironmentsAccessLevel.DISABLED)
                .featureFlagsAccessLevel(GitLabProjectCreateUserFeatureFlagsAccessLevel.DISABLED)
                .infrastructureAccessLevel(GitLabProjectCreateUserInfrastructureAccessLevel.DISABLED)
                .monitorAccessLevel(GitLabProjectCreateUserMonitorAccessLevel.DISABLED)
                .modelExperimentsAccessLevel(GitLabProjectCreateUserModelExperimentsAccessLevel.DISABLED)
                .modelRegistryAccessLevel(GitLabProjectCreateUserModelRegistryAccessLevel.DISABLED)
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDefaultAwardEmojis(true)
                .showDiffPreviewInEmail(true)
                .warnAboutPotentiallyUnwantedCharacters(true)
                .enforceAuthChecksOnUploads(true)
                .sharedRunnersEnabled(true)
                .groupRunnersEnabled(true)
                .resourceGroupDefaultProcessMode(GitLabProjectCreateUserResourceGroupDefaultProcessMode.UNORDERED)
                .resolveOutdatedDiffDiscussions(true)
                .removeSourceBranchAfterMerge(true)
                .packagesEnabled(true)
                .containerRegistryEnabled(true)
                .containerExpirationPolicyAttributes(projectCreateUserContainerExpirationPolicyAttributes())
                .lfsEnabled(true)
                .visibility(GitLabProjectCreateUserVisibility.PRIVATE)
                .publicBuilds(true)
                .publicJobs(true)
                .requestAccessEnabled(true)
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .tagList(List.of("tag_list"))
                .topics(List.of("topic"))
                .printingMergeRequestLinkEnabled(true)
                .mergeMethod(GitLabProjectCreateUserMergeMethod.FF)
                .suggestionCommitMessage("suggestion_commit_message")
                .mergeCommitTemplate("merge_commit_template")
                .squashCommitTemplate("squash_commit_template")
                .issueBranchTemplate("issue_branch_template")
                .autoDevopsEnabled(true)
                .autoDevopsDeployStrategy(GitLabProjectCreateUserAutoDevopsDeployStrategy.CONTINUOUS)
                .autocloseReferencedIssues(true)
                .repositoryStorage("repository_storage")
                .squashOption(GitLabProjectCreateUserSquashOption.NEVER)
                .mrDefaultTargetSelf(true)
                .mrDefaultTitleTemplate("mr_default_title_template")
                .cicdCatalogEnabled(true)
                .onlyAllowMergeIfAllStatusChecksPassed(true)
                .approvalsBeforeMerge(1)
                .mirror(true)
                .mirrorTriggerBuilds(true)
                .externalAuthorizationClassificationLabel("external_authorization_classification_label")
                .requirementsAccessLevel(GitLabProjectCreateUserRequirementsAccessLevel.DISABLED)
                .preventMergeWithoutJiraIssue(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewDecisionsEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel(GitLabProjectCreateUserDuoCodeReviewDefaultLevel.LITE)
                .duoRemoteFlowsEnabled(true)
                .duoSastFpDetectionEnabled(true)
                .duoSecretDetectionFpEnabled(true)
                .duoDependencyBumpBreakingChangesEnabled(true)
                .duoSastVrWorkflowEnabled(true)
                .sppRepositoryPipelineAccess(true)
                .mergeRequestTitleRegex("merge_request_title_regex")
                .mergeRequestTitleRegexDescription("merge_request_title_regex_description")
                .repositoryObjectFormat(GitLabProjectCreateUserRepositoryObjectFormat.SHA1)
                .initializeWithReadme(true)
                .useCustomTemplate(true)
                .groupWithProjectTemplatesId(3_000_000_000L)
                .namespaceId(3_000_000_000L)
                .importUrl("import_url")
                .build();
    }

    public static GitLabProjectDeleteMlMlflowApiMlflowExperimentPayload
            projectDeleteMlMlflowApiMlflowExperimentPayload() {
        return GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder.builder()
                .experimentId("experiment_id")
                .build();
    }

    public static GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter
            projectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter() {
        return GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder.builder()
                .name("name")
                .build();
    }

    public static GitLabProjectDeleteMlMlflowApiMlflowRunPayload projectDeleteMlMlflowApiMlflowRunPayload() {
        return GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder.builder()
                .runId("run_id")
                .build();
    }

    public static GitLabProjectGetApprovalSettingsFilter projectGetApprovalSettingsFilter() {
        return GitLabProjectGetApprovalSettingsFilterBuilder.builder()
                .targetBranch("target_branch")
                .build();
    }

    public static GitLabProjectGetFilter projectGetFilter() {
        return GitLabProjectGetFilterBuilder.builder()
                .statistics(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .license(true)
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilter
            projectGetMlMlflowApiMlflowArtifactsArtifactsFilter() {
        return GitLabProjectGetMlMlflowApiMlflowArtifactsArtifactsFilterBuilder.builder()
                .path("path")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilter
            projectGetMlMlflowApiMlflowExperimentsGetByNameFilter() {
        return GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder.builder()
                .experimentName("experiment_name")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter
            projectGetMlMlflowApiMlflowExperimentsGetFilter() {
        return GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder.builder()
                .experimentId("experiment_id")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter
            projectGetMlMlflowApiMlflowExperimentsListFilter() {
        return GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder.builder()
                .maxResults(1)
                .pageToken("page_token")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter
            projectGetMlMlflowApiMlflowMetricsGetHistoryFilter() {
        return GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                .runId("run_id")
                .metricKey("metric_key")
                .maxResults(1)
                .pageToken("page_token")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter
            projectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter() {
        return GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder()
                .name("name")
                .version(1)
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter
            projectGetMlMlflowApiMlflowModelVersionsGetFilter() {
        return GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder()
                .name("name")
                .version("version")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter
            projectGetMlMlflowApiMlflowRegisteredModelsAliasFilter() {
        return GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder.builder()
                .name("name")
                .alias("alias")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilter
            projectGetMlMlflowApiMlflowRegisteredModelsGetFilter() {
        return GitLabProjectGetMlMlflowApiMlflowRegisteredModelsGetFilterBuilder.builder()
                .name("name")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter
            projectGetMlMlflowApiMlflowRegisteredModelsSearchFilter() {
        return GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder()
                .filter("filter")
                .maxResults(1)
                .orderBy(List.of("text"))
                .pageToken("page_token")
                .build();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRunsGetFilter projectGetMlMlflowApiMlflowRunsGetFilter() {
        return GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder()
                .runId("run_id")
                .runUuid("run_uuid")
                .build();
    }

    public static GitLabProjectGetSnapshotFilter projectGetSnapshotFilter() {
        return GitLabProjectGetSnapshotFilterBuilder.builder().wiki(true).build();
    }

    public static GitLabProjectGroupLink projectGroupLink() {
        return GitLabProjectGroupLinkBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupAccess(GitLabAccessLevel.MINIMAL_ACCESS)
                .expiresAt(LocalDate.parse("2026-01-01"))
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectHousekeepingPayload projectHousekeepingPayload() {
        return GitLabProjectHousekeepingPayloadBuilder.builder()
                .task(GitLabProjectHousekeepingTask.EAGER)
                .build();
    }

    public static GitLabProjectListAiAgentIdentitiesFilter projectListAiAgentIdentitiesFilter() {
        return GitLabProjectListAiAgentIdentitiesFilterBuilder.builder()
                .status(GitLabProjectListAiAgentIdentitiesStatus.ACTIVE)
                .build();
    }

    public static GitLabProjectListAiAgentSessionsFilter projectListAiAgentSessionsFilter() {
        return GitLabProjectListAiAgentSessionsFilterBuilder.builder()
                .agentType(GitLabProjectListAiAgentSessionsAgentType.CLAUDE_CODE)
                .status(GitLabProjectListAiAgentSessionsStatus.CREATED)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectListAnalyticsDeploymentFrequencyFilter projectListAnalyticsDeploymentFrequencyFilter() {
        return GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder()
                .environment("environment")
                .from(Instant.parse("2026-01-01T00:00:00Z"))
                .to(Instant.parse("2026-01-01T00:00:00Z"))
                .interval(GitLabProjectListAnalyticsDeploymentFrequencyInterval.ALL)
                .build();
    }

    public static GitLabProjectListAuditEventsFilter projectListAuditEventsFilter() {
        return GitLabProjectListAuditEventsFilterBuilder.builder()
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectListFilter projectListFilter() {
        return GitLabProjectListFilterBuilder.builder()
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .searchNamespaces(true)
                .owned(true)
                .starred(true)
                .imported(true)
                .membership(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .withProgrammingLanguage("with_programming_language")
                .minAccessLevel(GitLabProjectListMinAccessLevel.GUEST)
                .idAfter(1)
                .idBefore(1)
                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .repositoryStorage("repository_storage")
                .topic(List.of("topic"))
                .topicId(3_000_000_000L)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .includePendingDelete(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .wikiChecksumFailed(true)
                .repositoryChecksumFailed(true)
                .includeHidden(true)
                .simple(true)
                .statistics(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectListGroupsFilter projectListGroupsFilter() {
        return GitLabProjectListGroupsFilterBuilder.builder()
                .search("search")
                .skipGroups(List.of(1))
                .withShared(true)
                .sharedVisibleOnly(true)
                .sharedMinAccessLevel(GitLabProjectListGroupsSharedMinAccessLevel.GUEST)
                .build();
    }

    public static GitLabProjectListInvitedGroupsFilter projectListInvitedGroupsFilter() {
        return GitLabProjectListInvitedGroupsFilterBuilder.builder()
                .relation(List.of(GitLabProjectListInvitedGroupsRelation.DIRECT))
                .search("search")
                .minAccessLevel(GitLabProjectListInvitedGroupsMinAccessLevel.GUEST)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectListShareLocationsFilter projectListShareLocationsFilter() {
        return GitLabProjectListShareLocationsFilterBuilder.builder()
                .search("search")
                .build();
    }

    public static GitLabProjectListTransferLocationsFilter projectListTransferLocationsFilter() {
        return GitLabProjectListTransferLocationsFilterBuilder.builder()
                .search("search")
                .build();
    }

    public static GitLabProjectListUsersFilter projectListUsersFilter() {
        return GitLabProjectListUsersFilterBuilder.builder()
                .search("search")
                .skipUsers(List.of(1))
                .build();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunMetric projectLogBatchMlMlflowApiMlflowRunMetric() {
        return GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder.builder()
                .key("key")
                .value(1.5)
                .timestamp(Instant.ofEpochMilli(1767225600000L))
                .step(1)
                .build();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunParam projectLogBatchMlMlflowApiMlflowRunParam() {
        return GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunPayload projectLogBatchMlMlflowApiMlflowRunPayload() {
        return GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder.builder()
                .runId("run_id")
                .metrics(List.of(projectLogBatchMlMlflowApiMlflowRunMetric()))
                .params(List.of(projectLogBatchMlMlflowApiMlflowRunParam()))
                .tags(List.of(projectLogBatchMlMlflowApiMlflowRunTag()))
                .build();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunTag projectLogBatchMlMlflowApiMlflowRunTag() {
        return GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectLogMetricMlMlflowApiMlflowRunPayload projectLogMetricMlMlflowApiMlflowRunPayload() {
        return GitLabProjectLogMetricMlMlflowApiMlflowRunPayloadBuilder.builder()
                .runId("run_id")
                .key("key")
                .value(1.5)
                .timestamp(Instant.ofEpochMilli(1767225600000L))
                .step(1)
                .build();
    }

    public static GitLabProjectLogParameterMlMlflowApiMlflowRunPayload
            projectLogParameterMlMlflowApiMlflowRunPayload() {
        return GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder.builder()
                .runId("run_id")
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectMlflowRegisteredModelLatestVersionsPayload
            projectMlflowRegisteredModelLatestVersionsPayload() {
        return GitLabProjectMlflowRegisteredModelLatestVersionsPayloadBuilder.builder()
                .name("name")
                .build();
    }

    public static GitLabProjectPipelineRefTriggerPayload projectPipelineRefTriggerPayload() {
        return GitLabProjectPipelineRefTriggerPayloadBuilder.builder()
                .token("6d056f63e50fe6f8c5f8f4aa10edb7")
                .variables(Map.of("key", "value"))
                .inputs(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectPipelineTriggerPayload projectPipelineTriggerPayload() {
        return GitLabProjectPipelineTriggerPayloadBuilder.builder()
                .token("6d056f63e50fe6f8c5f8f4aa10edb7")
                .variables(Map.of("key", "value"))
                .inputs(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectPublishCatalogPayload projectPublishCatalogPayload() {
        return GitLabProjectPublishCatalogPayloadBuilder.builder()
                .version("version")
                .metadata(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectRepositoryStorage projectRepositoryStorage() {
        return GitLabProjectRepositoryStorageBuilder.builder()
                .diskPath("@hashed/6b/86/6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b")
                .projectId(3_000_000_000L)
                .repositoryStorage("default")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectSearchMlMlflowApiMlflowExperimentPayload
            projectSearchMlMlflowApiMlflowExperimentPayload() {
        return GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder.builder()
                .maxResults(1)
                .orderBy(GitLabProjectSearchMlMlflowApiMlflowExperimentOrderBy.of("text"))
                .pageToken("page_token")
                .filter("filter")
                .build();
    }

    public static GitLabProjectSearchMlMlflowApiMlflowRunPayload projectSearchMlMlflowApiMlflowRunPayload() {
        return GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder.builder()
                .experimentIds(List.of("experiment_id"))
                .maxResults(1)
                .orderBy(GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.of("text"))
                .pageToken("page_token")
                .build();
    }

    public static GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload
            projectSetExperimentTagMlMlflowApiMlflowExperimentPayload() {
        return GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayloadBuilder.builder()
                .experimentId("experiment_id")
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectSetTagMlMlflowApiMlflowRunPayload projectSetTagMlMlflowApiMlflowRunPayload() {
        return GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder.builder()
                .runId("run_id")
                .key("key")
                .value("value")
                .build();
    }

    public static GitLabProjectSharePayload projectSharePayload() {
        return GitLabProjectSharePayloadBuilder.builder()
                .groupId(3_000_000_000L)
                .groupAccess(GitLabAccessLevel.GUEST)
                .expiresAt(LocalDate.parse("2026-01-01"))
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectStatusComplianceExternalControlPayload projectStatusComplianceExternalControlPayload() {
        return GitLabProjectStatusComplianceExternalControlPayloadBuilder.builder()
                .status(GitLabProjectStatusComplianceExternalControlStatus.PASS)
                .build();
    }

    public static GitLabProjectTransferPayload projectTransferPayload() {
        return GitLabProjectTransferPayloadBuilder.builder().namespace("gitlab").build();
    }

    public static GitLabProjectUpdateAiAgentSessionPayload projectUpdateAiAgentSessionPayload() {
        return GitLabProjectUpdateAiAgentSessionPayloadBuilder.builder()
                .status(GitLabProjectUpdateAiAgentSessionStatus.COMPLETED)
                .jsonlSha256("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa")
                .build();
    }

    public static GitLabProjectUpdateApprovalRulePayload projectUpdateApprovalRulePayload() {
        return GitLabProjectUpdateApprovalRulePayloadBuilder.builder()
                .name("name")
                .approvalsRequired(1)
                .users(List.of(3_000_000_000L))
                .userIds(List.of(3_000_000_000L))
                .groups(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .usernames(List.of("username"))
                .protectedBranchIds(List.of(3_000_000_000L))
                .appliesToAllProtectedBranches(true)
                .removeHiddenGroups(true)
                .coverageMinimumThreshold(1.5)
                .vulnerabilitiesAllowed(1)
                .scanners(List.of("scanner"))
                .severityLevels(List.of("severity_level"))
                .vulnerabilityStates(List.of("vulnerability_state"))
                .build();
    }

    public static GitLabProjectUpdateApprovalSettingsRulePayload projectUpdateApprovalSettingsRulePayload() {
        return GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder()
                .name("name")
                .approvalsRequired(1)
                .users(List.of(3_000_000_000L))
                .userIds(List.of(3_000_000_000L))
                .groups(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .usernames(List.of("username"))
                .protectedBranchIds(List.of(3_000_000_000L))
                .appliesToAllProtectedBranches(true)
                .removeHiddenGroups(true)
                .coverageMinimumThreshold(1.5)
                .vulnerabilitiesAllowed(1)
                .scanners(List.of("scanner"))
                .severityLevels(List.of("severity_level"))
                .vulnerabilityStates(List.of("vulnerability_state"))
                .build();
    }

    public static GitLabProjectUpdateContainerExpirationPolicyAttributes
            projectUpdateContainerExpirationPolicyAttributes() {
        return GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder.builder()
                .cadence("cadence")
                .keepN(1)
                .olderThan("older_than")
                .nameRegex("name_regex")
                .nameRegexKeep("name_regex_keep")
                .enabled(true)
                .build();
    }

    public static GitLabProjectUpdateManagedLicensePayload projectUpdateManagedLicensePayload() {
        return GitLabProjectUpdateManagedLicensePayloadBuilder.builder()
                .name("MIT")
                .approvalStatus(GitLabProjectUpdateManagedLicenseApprovalStatus.ALLOWED)
                .build();
    }

    public static GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayload
            projectUpdateMlMlflowApiMlflowModelVersionPayload() {
        return GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayloadBuilder.builder()
                .name("name")
                .version("version")
                .description("description")
                .build();
    }

    public static GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayload
            projectUpdateMlMlflowApiMlflowRegisteredModelPayload() {
        return GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayloadBuilder.builder()
                .name("name")
                .description("description")
                .build();
    }

    public static GitLabProjectUpdateMlMlflowApiMlflowRunPayload projectUpdateMlMlflowApiMlflowRunPayload() {
        return GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder.builder()
                .runId("run_id")
                .status(GitLabProjectUpdateMlMlflowApiMlflowRunStatus.RUNNING)
                .endTime(Instant.ofEpochMilli(1767225600000L))
                .build();
    }

    public static GitLabProjectUpdatePayload projectUpdatePayload() {
        return GitLabProjectUpdatePayloadBuilder.builder()
                .name("project")
                .defaultBranch("main")
                .path("group/project")
                .description("description")
                .buildGitStrategy(GitLabProjectUpdateBuildGitStrategy.FETCH)
                .buildTimeout(1)
                .autoCancelPendingPipelines(GitLabProjectUpdateAutoCancelPendingPipelines.DISABLED)
                .ciConfigPath("ci_config_path")
                .serviceDeskEnabled(true)
                .issuesEnabled(true)
                .mergeRequestsEnabled(true)
                .wikiEnabled(true)
                .jobsEnabled(true)
                .snippetsEnabled(true)
                .issuesAccessLevel(GitLabProjectUpdateIssuesAccessLevel.DISABLED)
                .repositoryAccessLevel(GitLabProjectUpdateRepositoryAccessLevel.DISABLED)
                .mergeRequestsAccessLevel(GitLabProjectUpdateMergeRequestsAccessLevel.DISABLED)
                .forkingAccessLevel(GitLabProjectUpdateForkingAccessLevel.DISABLED)
                .wikiAccessLevel(GitLabProjectUpdateWikiAccessLevel.DISABLED)
                .buildsAccessLevel(GitLabProjectUpdateBuildsAccessLevel.DISABLED)
                .snippetsAccessLevel(GitLabProjectUpdateSnippetsAccessLevel.DISABLED)
                .packageRegistryAccessLevel(GitLabProjectUpdatePackageRegistryAccessLevel.DISABLED)
                .pagesAccessLevel(GitLabProjectUpdatePagesAccessLevel.DISABLED)
                .analyticsAccessLevel(GitLabProjectUpdateAnalyticsAccessLevel.DISABLED)
                .containerRegistryAccessLevel(GitLabProjectUpdateContainerRegistryAccessLevel.DISABLED)
                .securityAndComplianceAccessLevel(GitLabProjectUpdateSecurityAndComplianceAccessLevel.DISABLED)
                .releasesAccessLevel(GitLabProjectUpdateReleasesAccessLevel.DISABLED)
                .environmentsAccessLevel(GitLabProjectUpdateEnvironmentsAccessLevel.DISABLED)
                .featureFlagsAccessLevel(GitLabProjectUpdateFeatureFlagsAccessLevel.DISABLED)
                .infrastructureAccessLevel(GitLabProjectUpdateInfrastructureAccessLevel.DISABLED)
                .monitorAccessLevel(GitLabProjectUpdateMonitorAccessLevel.DISABLED)
                .modelExperimentsAccessLevel(GitLabProjectUpdateModelExperimentsAccessLevel.DISABLED)
                .modelRegistryAccessLevel(GitLabProjectUpdateModelRegistryAccessLevel.DISABLED)
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDefaultAwardEmojis(true)
                .showDiffPreviewInEmail(true)
                .warnAboutPotentiallyUnwantedCharacters(true)
                .enforceAuthChecksOnUploads(true)
                .sharedRunnersEnabled(true)
                .groupRunnersEnabled(true)
                .resourceGroupDefaultProcessMode(GitLabProjectUpdateResourceGroupDefaultProcessMode.UNORDERED)
                .resolveOutdatedDiffDiscussions(true)
                .removeSourceBranchAfterMerge(true)
                .packagesEnabled(true)
                .containerRegistryEnabled(true)
                .containerExpirationPolicyAttributes(projectUpdateContainerExpirationPolicyAttributes())
                .lfsEnabled(true)
                .visibility(GitLabProjectUpdateVisibility.PRIVATE)
                .publicBuilds(true)
                .publicJobs(true)
                .requestAccessEnabled(true)
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .tagList(List.of("tag_list"))
                .topics(List.of("topic"))
                .printingMergeRequestLinkEnabled(true)
                .mergeMethod(GitLabProjectUpdateMergeMethod.FF)
                .suggestionCommitMessage("suggestion_commit_message")
                .mergeCommitTemplate("merge_commit_template")
                .squashCommitTemplate("squash_commit_template")
                .issueBranchTemplate("issue_branch_template")
                .autoDevopsEnabled(true)
                .autoDevopsDeployStrategy(GitLabProjectUpdateAutoDevopsDeployStrategy.CONTINUOUS)
                .autocloseReferencedIssues(true)
                .repositoryStorage("repository_storage")
                .squashOption(GitLabProjectUpdateSquashOption.NEVER)
                .mrDefaultTargetSelf(true)
                .mrDefaultTitleTemplate("mr_default_title_template")
                .cicdCatalogEnabled(true)
                .onlyAllowMergeIfAllStatusChecksPassed(true)
                .approvalsBeforeMerge(1)
                .mirror(true)
                .mirrorTriggerBuilds(true)
                .externalAuthorizationClassificationLabel("external_authorization_classification_label")
                .requirementsAccessLevel(GitLabProjectUpdateRequirementsAccessLevel.DISABLED)
                .preventMergeWithoutJiraIssue(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewDecisionsEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel(GitLabProjectUpdateDuoCodeReviewDefaultLevel.LITE)
                .duoRemoteFlowsEnabled(true)
                .duoSastFpDetectionEnabled(true)
                .duoSecretDetectionFpEnabled(true)
                .duoDependencyBumpBreakingChangesEnabled(true)
                .duoSastVrWorkflowEnabled(true)
                .sppRepositoryPipelineAccess(true)
                .mergeRequestTitleRegex("merge_request_title_regex")
                .mergeRequestTitleRegexDescription("merge_request_title_regex_description")
                .ciDefaultGitDepth(1)
                .keepLatestArtifact(true)
                .ciForwardDeploymentEnabled(true)
                .ciForwardDeploymentRollbackAllowed(true)
                .ciAllowForkPipelinesToRunInParentProject(true)
                .ciSeparatedCaches(true)
                .restrictUserDefinedVariables(true)
                .ciPipelineVariablesMinimumOverrideRole(
                        GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole.NO_ONE_ALLOWED)
                .ciPushRepositoryForJobTokenAllowed(true)
                .ciIdTokenSubClaimComponents(List.of("ci_id_token_sub_claim_component"))
                .ciDeletePipelinesInSeconds(1)
                .maxArtifactsSize(3_000_000_000L)
                .protectMergeRequestPipelines(true)
                .ciDisplayPipelineVariables(true)
                .ciSkipBranchPipelinesForMrs(true)
                .automaticRebaseEnabled(true)
                .featureFlagsMinimumRole(GitLabProjectUpdateFeatureFlagsMinimumRole.NO_ONE_ALLOWED)
                .allowPipelineTriggerApproveDeployment(true)
                .mirrorUserId(3_000_000_000L)
                .onlyMirrorProtectedBranches(true)
                .mirrorOverwritesDivergedBranches(true)
                .importUrl("import_url")
                .fallbackApprovalsRequired(1)
                .issuesTemplate("issues_template")
                .mergeRequestsTemplate("merge_requests_template")
                .mergePipelinesEnabled(true)
                .mergeTrainsEnabled(true)
                .mergeTrainsSkipTrainAllowed(true)
                .mergeTrainEnforcement(GitLabProjectUpdateMergeTrainEnforcement.ALLOW_BYPASS)
                .maxPipelinesPerMergeTrain(1)
                .ciRestrictPipelineCancellationRole("ci_restrict_pipeline_cancellation_role")
                .webBasedCommitSigningEnabled(true)
                .securityPolicyPipelineMustSucceed(true)
                .reviewerAssignmentStrategy(GitLabProjectUpdateReviewerAssignmentStrategy.DISABLED)
                .build();
    }

    public static GitLabProjectWithAccess projectWithAccess() {
        return GitLabProjectWithAccessBuilder.builder()
                .id(3_000_000_000L)
                .description("desc")
                .name("project1")
                .nameWithNamespace("John Doe / project1")
                .path("project1")
                .pathWithNamespace("namespace1/project1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .defaultBranch("main")
                .tagList(List.of("tag"))
                .topics(List.of("topic"))
                .sshUrlToRepo("git@gitlab.example.com:gitlab/gitlab.git")
                .httpUrlToRepo("https://gitlab.example.com/gitlab/gitlab.git")
                .webUrl("https://gitlab.example.com/gitlab/gitlab")
                .readmeUrl("https://gitlab.example.com/gitlab/gitlab/blob/master/README.md")
                .forksCount(1)
                .licenseUrl("https://gitlab.example.com/gitlab/gitlab/blob/master/LICENCE")
                .license(CommonCatalogFixtures.licenseBasic())
                .avatarUrl("http://example.com/uploads/project/avatar/3/uploads/avatar.png")
                .starCount(1)
                .lastActivityAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitLabVisibility.PRIVATE)
                .namespace(CommonCatalogFixtures.namespaceBasic())
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .repositoryStorage("default")
                .forkedFromProject(CommonCatalogFixtures.basicProjectDetails())
                .containerRegistryImagePrefix("registry.gitlab.example.com/gitlab/gitlab-client")
                .links(projectWithAccessLinks())
                .markedForDeletionAt(LocalDate.parse("2026-01-01"))
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .packagesEnabled(true)
                .emptyRepo(true)
                .archived(true)
                .owner(CommonCatalogFixtures.userBasic())
                .resolveOutdatedDiffDiscussions(true)
                .containerExpirationPolicy(CommonCatalogFixtures.containerExpirationPolicy())
                .repositoryObjectFormat("sha1")
                .issuesEnabled(true)
                .mergeRequestsEnabled(true)
                .wikiEnabled(true)
                .jobsEnabled(true)
                .snippetsEnabled(true)
                .containerRegistryEnabled(true)
                .serviceDeskEnabled(true)
                .serviceDeskAddress("address@example.com")
                .canCreateMergeRequestIn(true)
                .issuesAccessLevel("enabled")
                .repositoryAccessLevel("enabled")
                .mergeRequestsAccessLevel("enabled")
                .forkingAccessLevel("enabled")
                .wikiAccessLevel("enabled")
                .buildsAccessLevel("enabled")
                .snippetsAccessLevel("enabled")
                .pagesAccessLevel("enabled")
                .analyticsAccessLevel("enabled")
                .containerRegistryAccessLevel("enabled")
                .securityAndComplianceAccessLevel("enabled")
                .releasesAccessLevel("enabled")
                .environmentsAccessLevel("enabled")
                .featureFlagsAccessLevel("enabled")
                .infrastructureAccessLevel("enabled")
                .monitorAccessLevel("enabled")
                .modelExperimentsAccessLevel("enabled")
                .modelRegistryAccessLevel("enabled")
                .packageRegistryAccessLevel("enabled")
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDiffPreviewInEmail(true)
                .sharedRunnersEnabled(true)
                .lfsEnabled(true)
                .creatorId(3_000_000_000L)
                .mrDefaultTargetSelf(true)
                .importUrl("https://gitlab.com/gitlab/gitlab.git")
                .importType("git")
                .importStatus("none")
                .importError("Import error")
                .openIssuesCount(1)
                .descriptionHtml("description_html")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .ciDefaultGitDepth(1)
                .ciDeletePipelinesInSeconds(1)
                .ciForwardDeploymentEnabled(true)
                .ciForwardDeploymentRollbackAllowed(true)
                .ciJobTokenScopeEnabled(true)
                .ciSeparatedCaches(true)
                .ciAllowForkPipelinesToRunInParentProject(true)
                .ciIdTokenSubClaimComponents(List.of("ci_id_token_sub_claim_component"))
                .buildGitStrategy("fetch")
                .keepLatestArtifact(true)
                .restrictUserDefinedVariables(true)
                .ciPipelineVariablesMinimumOverrideRole("ci_pipeline_variables_minimum_override_role")
                .runnerTokenExpirationInterval(1)
                .groupRunnersEnabled(true)
                .resourceGroupDefaultProcessMode("unordered")
                .autoCancelPendingPipelines("enabled")
                .buildTimeout(1)
                .autoDevopsEnabled(true)
                .autoDevopsDeployStrategy("continuous")
                .ciPushRepositoryForJobTokenAllowed(true)
                .protectMergeRequestPipelines(true)
                .ciDisplayPipelineVariables(true)
                .ciSkipBranchPipelinesForMrs(true)
                .runnersToken("b8547b1dc37721d05889db52fa2f02")
                .ciConfigPath("")
                .publicJobs(true)
                .sharedWithGroups(List.of(Map.of("key", "value")))
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .requestAccessEnabled(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .removeSourceBranchAfterMerge(true)
                .printingMergeRequestLinkEnabled(true)
                .mergeMethod("merge")
                .squashOption("default_off")
                .automaticRebaseEnabled(true)
                .enforceAuthChecksOnUploads(true)
                .suggestionCommitMessage("Suggestion message")
                .mergeCommitTemplate("%(title)")
                .squashCommitTemplate("%(source_branch)")
                .mrDefaultTitleTemplate("%(source_branch)")
                .issueBranchTemplate("%(title)")
                .statistics(CommonCatalogFixtures.projectStatistics())
                .warnAboutPotentiallyUnwantedCharacters(true)
                .autocloseReferencedIssues(true)
                .maxArtifactsSize(3_000_000_000L)
                .approvalsBeforeMerge(1)
                .mirror(true)
                .mirrorUserId(3_000_000_000L)
                .mirrorTriggerBuilds(true)
                .onlyMirrorProtectedBranches(true)
                .mirrorOverwritesDivergedBranches(true)
                .externalAuthorizationClassificationLabel("external_authorization_classification_label")
                .requirementsEnabled(true)
                .requirementsAccessLevel("requirements_access_level")
                .securityAndComplianceEnabled(true)
                .secretPushProtectionEnabled(true)
                .preReceiveSecretDetectionEnabled(true)
                .complianceFrameworks(List.of("compliance_framework"))
                .issuesTemplate("issues_template")
                .mergeRequestsTemplate("merge_requests_template")
                .ciRestrictPipelineCancellationRole("ci_restrict_pipeline_cancellation_role")
                .mergePipelinesEnabled(true)
                .mergeTrainsEnabled(true)
                .mergeTrainsSkipTrainAllowed(true)
                .mergeTrainEnforcement("merge_train_enforcement")
                .maxPipelinesPerMergeTrain(1)
                .onlyAllowMergeIfAllStatusChecksPassed(true)
                .allowPipelineTriggerApproveDeployment(true)
                .preventMergeWithoutJiraIssue(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewDecisionsEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel("lite")
                .reviewerAssignmentStrategy("code_owners")
                .duoRemoteFlowsEnabled(true)
                .duoFoundationalFlowsEnabled(true)
                .duoScheduledAutomationsEnabled(true)
                .duoSastFpDetectionEnabled(true)
                .duoSecretDetectionFpEnabled(true)
                .duoDependencyBumpBreakingChangesEnabled(true)
                .duoSastVrWorkflowEnabled(true)
                .webBasedCommitSigningEnabled(true)
                .sppRepositoryPipelineAccess(true)
                .securityPolicyPipelineMustSucceed(true)
                .mergeRequestTitleRegex("/Title of merge request/")
                .mergeRequestTitleRegexDescription("This requires the title to include a Jira label")
                .permissions(projectWithAccessPermissions())
                .build();
    }

    public static GitLabProjectWithAccessAndCatalog projectWithAccessAndCatalog() {
        return GitLabProjectWithAccessAndCatalogBuilder.builder()
                .id(3_000_000_000L)
                .description("desc")
                .name("project1")
                .nameWithNamespace("John Doe / project1")
                .path("project1")
                .pathWithNamespace("namespace1/project1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .defaultBranch("main")
                .tagList(List.of("tag"))
                .topics(List.of("topic"))
                .sshUrlToRepo("git@gitlab.example.com:gitlab/gitlab.git")
                .httpUrlToRepo("https://gitlab.example.com/gitlab/gitlab.git")
                .webUrl("https://gitlab.example.com/gitlab/gitlab")
                .readmeUrl("https://gitlab.example.com/gitlab/gitlab/blob/master/README.md")
                .forksCount(1)
                .licenseUrl("https://gitlab.example.com/gitlab/gitlab/blob/master/LICENCE")
                .license(CommonCatalogFixtures.licenseBasic())
                .avatarUrl("http://example.com/uploads/project/avatar/3/uploads/avatar.png")
                .starCount(1)
                .lastActivityAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitLabVisibility.PRIVATE)
                .namespace(CommonCatalogFixtures.namespaceBasic())
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .repositoryStorage("default")
                .forkedFromProject(CommonCatalogFixtures.basicProjectDetails())
                .containerRegistryImagePrefix("registry.gitlab.example.com/gitlab/gitlab-client")
                .links(projectWithAccessAndCatalogLinks())
                .markedForDeletionAt(LocalDate.parse("2026-01-01"))
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .packagesEnabled(true)
                .emptyRepo(true)
                .archived(true)
                .owner(CommonCatalogFixtures.userBasic())
                .resolveOutdatedDiffDiscussions(true)
                .containerExpirationPolicy(CommonCatalogFixtures.containerExpirationPolicy())
                .repositoryObjectFormat("sha1")
                .issuesEnabled(true)
                .mergeRequestsEnabled(true)
                .wikiEnabled(true)
                .jobsEnabled(true)
                .snippetsEnabled(true)
                .containerRegistryEnabled(true)
                .serviceDeskEnabled(true)
                .serviceDeskAddress("address@example.com")
                .canCreateMergeRequestIn(true)
                .issuesAccessLevel("enabled")
                .repositoryAccessLevel("enabled")
                .mergeRequestsAccessLevel("enabled")
                .forkingAccessLevel("enabled")
                .wikiAccessLevel("enabled")
                .buildsAccessLevel("enabled")
                .snippetsAccessLevel("enabled")
                .pagesAccessLevel("enabled")
                .analyticsAccessLevel("enabled")
                .containerRegistryAccessLevel("enabled")
                .securityAndComplianceAccessLevel("enabled")
                .releasesAccessLevel("enabled")
                .environmentsAccessLevel("enabled")
                .featureFlagsAccessLevel("enabled")
                .infrastructureAccessLevel("enabled")
                .monitorAccessLevel("enabled")
                .modelExperimentsAccessLevel("enabled")
                .modelRegistryAccessLevel("enabled")
                .packageRegistryAccessLevel("enabled")
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDiffPreviewInEmail(true)
                .sharedRunnersEnabled(true)
                .lfsEnabled(true)
                .creatorId(3_000_000_000L)
                .mrDefaultTargetSelf(true)
                .importUrl("https://gitlab.com/gitlab/gitlab.git")
                .importType("git")
                .importStatus("none")
                .importError("Import error")
                .openIssuesCount(1)
                .descriptionHtml("description_html")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .ciDefaultGitDepth(1)
                .ciDeletePipelinesInSeconds(1)
                .ciForwardDeploymentEnabled(true)
                .ciForwardDeploymentRollbackAllowed(true)
                .ciJobTokenScopeEnabled(true)
                .ciSeparatedCaches(true)
                .ciAllowForkPipelinesToRunInParentProject(true)
                .ciIdTokenSubClaimComponents(List.of("ci_id_token_sub_claim_component"))
                .buildGitStrategy("fetch")
                .keepLatestArtifact(true)
                .restrictUserDefinedVariables(true)
                .ciPipelineVariablesMinimumOverrideRole("ci_pipeline_variables_minimum_override_role")
                .runnerTokenExpirationInterval(1)
                .groupRunnersEnabled(true)
                .resourceGroupDefaultProcessMode("unordered")
                .autoCancelPendingPipelines("enabled")
                .buildTimeout(1)
                .autoDevopsEnabled(true)
                .autoDevopsDeployStrategy("continuous")
                .ciPushRepositoryForJobTokenAllowed(true)
                .protectMergeRequestPipelines(true)
                .ciDisplayPipelineVariables(true)
                .ciSkipBranchPipelinesForMrs(true)
                .runnersToken("b8547b1dc37721d05889db52fa2f02")
                .ciConfigPath("")
                .publicJobs(true)
                .sharedWithGroups(List.of(Map.of("key", "value")))
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .requestAccessEnabled(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .removeSourceBranchAfterMerge(true)
                .printingMergeRequestLinkEnabled(true)
                .mergeMethod("merge")
                .squashOption("default_off")
                .automaticRebaseEnabled(true)
                .enforceAuthChecksOnUploads(true)
                .suggestionCommitMessage("Suggestion message")
                .mergeCommitTemplate("%(title)")
                .squashCommitTemplate("%(source_branch)")
                .mrDefaultTitleTemplate("%(source_branch)")
                .issueBranchTemplate("%(title)")
                .statistics(CommonCatalogFixtures.projectStatistics())
                .warnAboutPotentiallyUnwantedCharacters(true)
                .autocloseReferencedIssues(true)
                .maxArtifactsSize(3_000_000_000L)
                .approvalsBeforeMerge(1)
                .mirror(true)
                .mirrorUserId(3_000_000_000L)
                .mirrorTriggerBuilds(true)
                .onlyMirrorProtectedBranches(true)
                .mirrorOverwritesDivergedBranches(true)
                .externalAuthorizationClassificationLabel("external_authorization_classification_label")
                .requirementsEnabled(true)
                .requirementsAccessLevel("requirements_access_level")
                .securityAndComplianceEnabled(true)
                .secretPushProtectionEnabled(true)
                .preReceiveSecretDetectionEnabled(true)
                .complianceFrameworks(List.of("compliance_framework"))
                .issuesTemplate("issues_template")
                .mergeRequestsTemplate("merge_requests_template")
                .ciRestrictPipelineCancellationRole("ci_restrict_pipeline_cancellation_role")
                .mergePipelinesEnabled(true)
                .mergeTrainsEnabled(true)
                .mergeTrainsSkipTrainAllowed(true)
                .mergeTrainEnforcement("merge_train_enforcement")
                .maxPipelinesPerMergeTrain(1)
                .onlyAllowMergeIfAllStatusChecksPassed(true)
                .allowPipelineTriggerApproveDeployment(true)
                .preventMergeWithoutJiraIssue(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewDecisionsEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel("lite")
                .reviewerAssignmentStrategy("code_owners")
                .duoRemoteFlowsEnabled(true)
                .duoFoundationalFlowsEnabled(true)
                .duoScheduledAutomationsEnabled(true)
                .duoSastFpDetectionEnabled(true)
                .duoSecretDetectionFpEnabled(true)
                .duoDependencyBumpBreakingChangesEnabled(true)
                .duoSastVrWorkflowEnabled(true)
                .webBasedCommitSigningEnabled(true)
                .sppRepositoryPipelineAccess(true)
                .securityPolicyPipelineMustSucceed(true)
                .mergeRequestTitleRegex("/Title of merge request/")
                .mergeRequestTitleRegexDescription("This requires the title to include a Jira label")
                .permissions(projectWithAccessAndCatalogPermissions())
                .cicdCatalogEnabled(true)
                .aiGovernanceEnabled(true)
                .aiGovernanceExternalAgentsEnabled(true)
                .build();
    }

    public static GitLabProjectWithAccessAndCatalogLinks projectWithAccessAndCatalogLinks() {
        return GitLabProjectWithAccessAndCatalogLinksBuilder.builder()
                .self("https://gitlab.example.com/api/v4/projects/4")
                .issues("https://gitlab.example.com/api/v4/projects/4/issues")
                .mergeRequests("https://gitlab.example.com/api/v4/projects/4/merge_requests")
                .repoBranches("https://gitlab.example.com/api/v4/projects/4/repository/branches")
                .labels("https://gitlab.example.com/api/v4/projects/4/labels")
                .events("https://gitlab.example.com/api/v4/projects/4/events")
                .members("https://gitlab.example.com/api/v4/projects/4/members")
                .clusterAgents("https://gitlab.example.com/api/v4/projects/4/cluster_agents")
                .build();
    }

    public static GitLabProjectWithAccessAndCatalogPermissions projectWithAccessAndCatalogPermissions() {
        return GitLabProjectWithAccessAndCatalogPermissionsBuilder.builder()
                .projectAccess(projectAccess())
                .groupAccess(groupAccess())
                .build();
    }

    public static GitLabProjectWithAccessLinks projectWithAccessLinks() {
        return GitLabProjectWithAccessLinksBuilder.builder()
                .self("https://gitlab.example.com/api/v4/projects/4")
                .issues("https://gitlab.example.com/api/v4/projects/4/issues")
                .mergeRequests("https://gitlab.example.com/api/v4/projects/4/merge_requests")
                .repoBranches("https://gitlab.example.com/api/v4/projects/4/repository/branches")
                .labels("https://gitlab.example.com/api/v4/projects/4/labels")
                .events("https://gitlab.example.com/api/v4/projects/4/events")
                .members("https://gitlab.example.com/api/v4/projects/4/members")
                .clusterAgents("https://gitlab.example.com/api/v4/projects/4/cluster_agents")
                .build();
    }

    public static GitLabProjectWithAccessPermissions projectWithAccessPermissions() {
        return GitLabProjectWithAccessPermissionsBuilder.builder()
                .projectAccess(projectAccess())
                .groupAccess(groupAccess())
                .build();
    }

    public static GitLabProjectWithCatalog projectWithCatalog() {
        return GitLabProjectWithCatalogBuilder.builder()
                .id(3_000_000_000L)
                .description("desc")
                .name("project1")
                .nameWithNamespace("John Doe / project1")
                .path("project1")
                .pathWithNamespace("namespace1/project1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .defaultBranch("main")
                .tagList(List.of("tag"))
                .topics(List.of("topic"))
                .sshUrlToRepo("git@gitlab.example.com:gitlab/gitlab.git")
                .httpUrlToRepo("https://gitlab.example.com/gitlab/gitlab.git")
                .webUrl("https://gitlab.example.com/gitlab/gitlab")
                .readmeUrl("https://gitlab.example.com/gitlab/gitlab/blob/master/README.md")
                .forksCount(1)
                .licenseUrl("https://gitlab.example.com/gitlab/gitlab/blob/master/LICENCE")
                .license(CommonCatalogFixtures.licenseBasic())
                .avatarUrl("http://example.com/uploads/project/avatar/3/uploads/avatar.png")
                .starCount(1)
                .lastActivityAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitLabVisibility.PRIVATE)
                .namespace(CommonCatalogFixtures.namespaceBasic())
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .repositoryStorage("default")
                .forkedFromProject(CommonCatalogFixtures.basicProjectDetails())
                .containerRegistryImagePrefix("registry.gitlab.example.com/gitlab/gitlab-client")
                .links(projectWithCatalogLinks())
                .markedForDeletionAt(LocalDate.parse("2026-01-01"))
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .packagesEnabled(true)
                .emptyRepo(true)
                .archived(true)
                .owner(CommonCatalogFixtures.userBasic())
                .resolveOutdatedDiffDiscussions(true)
                .containerExpirationPolicy(CommonCatalogFixtures.containerExpirationPolicy())
                .repositoryObjectFormat("sha1")
                .issuesEnabled(true)
                .mergeRequestsEnabled(true)
                .wikiEnabled(true)
                .jobsEnabled(true)
                .snippetsEnabled(true)
                .containerRegistryEnabled(true)
                .serviceDeskEnabled(true)
                .serviceDeskAddress("address@example.com")
                .canCreateMergeRequestIn(true)
                .issuesAccessLevel("enabled")
                .repositoryAccessLevel("enabled")
                .mergeRequestsAccessLevel("enabled")
                .forkingAccessLevel("enabled")
                .wikiAccessLevel("enabled")
                .buildsAccessLevel("enabled")
                .snippetsAccessLevel("enabled")
                .pagesAccessLevel("enabled")
                .analyticsAccessLevel("enabled")
                .containerRegistryAccessLevel("enabled")
                .securityAndComplianceAccessLevel("enabled")
                .releasesAccessLevel("enabled")
                .environmentsAccessLevel("enabled")
                .featureFlagsAccessLevel("enabled")
                .infrastructureAccessLevel("enabled")
                .monitorAccessLevel("enabled")
                .modelExperimentsAccessLevel("enabled")
                .modelRegistryAccessLevel("enabled")
                .packageRegistryAccessLevel("enabled")
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDiffPreviewInEmail(true)
                .sharedRunnersEnabled(true)
                .lfsEnabled(true)
                .creatorId(3_000_000_000L)
                .mrDefaultTargetSelf(true)
                .importUrl("https://gitlab.com/gitlab/gitlab.git")
                .importType("git")
                .importStatus("none")
                .importError("Import error")
                .openIssuesCount(1)
                .descriptionHtml("description_html")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .ciDefaultGitDepth(1)
                .ciDeletePipelinesInSeconds(1)
                .ciForwardDeploymentEnabled(true)
                .ciForwardDeploymentRollbackAllowed(true)
                .ciJobTokenScopeEnabled(true)
                .ciSeparatedCaches(true)
                .ciAllowForkPipelinesToRunInParentProject(true)
                .ciIdTokenSubClaimComponents(List.of("ci_id_token_sub_claim_component"))
                .buildGitStrategy("fetch")
                .keepLatestArtifact(true)
                .restrictUserDefinedVariables(true)
                .ciPipelineVariablesMinimumOverrideRole("ci_pipeline_variables_minimum_override_role")
                .runnerTokenExpirationInterval(1)
                .groupRunnersEnabled(true)
                .resourceGroupDefaultProcessMode("unordered")
                .autoCancelPendingPipelines("enabled")
                .buildTimeout(1)
                .autoDevopsEnabled(true)
                .autoDevopsDeployStrategy("continuous")
                .ciPushRepositoryForJobTokenAllowed(true)
                .protectMergeRequestPipelines(true)
                .ciDisplayPipelineVariables(true)
                .ciSkipBranchPipelinesForMrs(true)
                .runnersToken("b8547b1dc37721d05889db52fa2f02")
                .ciConfigPath("")
                .publicJobs(true)
                .sharedWithGroups(List.of(Map.of("key", "value")))
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .requestAccessEnabled(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .removeSourceBranchAfterMerge(true)
                .printingMergeRequestLinkEnabled(true)
                .mergeMethod("merge")
                .squashOption("default_off")
                .automaticRebaseEnabled(true)
                .enforceAuthChecksOnUploads(true)
                .suggestionCommitMessage("Suggestion message")
                .mergeCommitTemplate("%(title)")
                .squashCommitTemplate("%(source_branch)")
                .mrDefaultTitleTemplate("%(source_branch)")
                .issueBranchTemplate("%(title)")
                .statistics(CommonCatalogFixtures.projectStatistics())
                .warnAboutPotentiallyUnwantedCharacters(true)
                .autocloseReferencedIssues(true)
                .maxArtifactsSize(3_000_000_000L)
                .approvalsBeforeMerge(1)
                .mirror(true)
                .mirrorUserId(3_000_000_000L)
                .mirrorTriggerBuilds(true)
                .onlyMirrorProtectedBranches(true)
                .mirrorOverwritesDivergedBranches(true)
                .externalAuthorizationClassificationLabel("external_authorization_classification_label")
                .requirementsEnabled(true)
                .requirementsAccessLevel("requirements_access_level")
                .securityAndComplianceEnabled(true)
                .secretPushProtectionEnabled(true)
                .preReceiveSecretDetectionEnabled(true)
                .complianceFrameworks(List.of("compliance_framework"))
                .issuesTemplate("issues_template")
                .mergeRequestsTemplate("merge_requests_template")
                .ciRestrictPipelineCancellationRole("ci_restrict_pipeline_cancellation_role")
                .mergePipelinesEnabled(true)
                .mergeTrainsEnabled(true)
                .mergeTrainsSkipTrainAllowed(true)
                .mergeTrainEnforcement("merge_train_enforcement")
                .maxPipelinesPerMergeTrain(1)
                .onlyAllowMergeIfAllStatusChecksPassed(true)
                .allowPipelineTriggerApproveDeployment(true)
                .preventMergeWithoutJiraIssue(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewDecisionsEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel("lite")
                .reviewerAssignmentStrategy("code_owners")
                .duoRemoteFlowsEnabled(true)
                .duoFoundationalFlowsEnabled(true)
                .duoScheduledAutomationsEnabled(true)
                .duoSastFpDetectionEnabled(true)
                .duoSecretDetectionFpEnabled(true)
                .duoDependencyBumpBreakingChangesEnabled(true)
                .duoSastVrWorkflowEnabled(true)
                .webBasedCommitSigningEnabled(true)
                .sppRepositoryPipelineAccess(true)
                .securityPolicyPipelineMustSucceed(true)
                .mergeRequestTitleRegex("/Title of merge request/")
                .mergeRequestTitleRegexDescription("This requires the title to include a Jira label")
                .cicdCatalogEnabled(true)
                .build();
    }

    public static GitLabProjectWithCatalogLinks projectWithCatalogLinks() {
        return GitLabProjectWithCatalogLinksBuilder.builder()
                .self("https://gitlab.example.com/api/v4/projects/4")
                .issues("https://gitlab.example.com/api/v4/projects/4/issues")
                .mergeRequests("https://gitlab.example.com/api/v4/projects/4/merge_requests")
                .repoBranches("https://gitlab.example.com/api/v4/projects/4/repository/branches")
                .labels("https://gitlab.example.com/api/v4/projects/4/labels")
                .events("https://gitlab.example.com/api/v4/projects/4/events")
                .members("https://gitlab.example.com/api/v4/projects/4/members")
                .clusterAgents("https://gitlab.example.com/api/v4/projects/4/cluster_agents")
                .build();
    }

    public static GitLabPublicGroupDetails publicGroupDetails() {
        return GitLabPublicGroupDetailsBuilder.builder()
                .id(3_000_000_000L)
                .webUrl("http://gitlab.example.com/groups/diaspora")
                .name("Diaspora")
                .avatarUrl("http://gitlab.example.com/uploads/group/avatar/1/avatar.png")
                .fullName("Foobar Group")
                .fullPath("foo-bar")
                .build();
    }

    public static GitLabRelationImportTracker relationImportTracker() {
        return GitLabRelationImportTrackerBuilder.builder()
                .id(3_000_000_000L)
                .projectPath("namespace1/project1")
                .relation("issues")
                .status("pending")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUserContributedProjectsListFilter userContributedProjectsListFilter() {
        return GitLabUserContributedProjectsListFilterBuilder.builder()
                .orderBy(GitLabUserContributedProjectsListOrderBy.ID)
                .sort(GitLabUserContributedProjectsListSort.ASC)
                .simple(true)
                .build();
    }

    public static GitLabUserProjectsListFilter userProjectsListFilter() {
        return GitLabUserProjectsListFilterBuilder.builder()
                .orderBy(GitLabUserProjectsListOrderBy.ID)
                .sort(GitLabUserProjectsListSort.ASC)
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .searchNamespaces(true)
                .owned(true)
                .starred(true)
                .imported(true)
                .membership(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .withProgrammingLanguage("with_programming_language")
                .minAccessLevel(GitLabUserProjectsListMinAccessLevel.GUEST)
                .idAfter(1)
                .idBefore(1)
                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .repositoryStorage("repository_storage")
                .topic(List.of("topic"))
                .topicId(3_000_000_000L)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .includePendingDelete(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .wikiChecksumFailed(true)
                .repositoryChecksumFailed(true)
                .includeHidden(true)
                .simple(true)
                .statistics(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabUserStarredProjectsListFilter userStarredProjectsListFilter() {
        return GitLabUserStarredProjectsListFilterBuilder.builder()
                .orderBy(GitLabUserStarredProjectsListOrderBy.ID)
                .sort(GitLabUserStarredProjectsListSort.ASC)
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .searchNamespaces(true)
                .owned(true)
                .starred(true)
                .imported(true)
                .membership(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .withProgrammingLanguage("with_programming_language")
                .minAccessLevel(GitLabUserStarredProjectsListMinAccessLevel.GUEST)
                .idAfter(1)
                .idBefore(1)
                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .repositoryStorage("repository_storage")
                .topic(List.of("topic"))
                .topicId(3_000_000_000L)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .includePendingDelete(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .wikiChecksumFailed(true)
                .repositoryChecksumFailed(true)
                .includeHidden(true)
                .simple(true)
                .statistics(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }
}
