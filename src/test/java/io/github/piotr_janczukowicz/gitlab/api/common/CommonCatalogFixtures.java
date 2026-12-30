package io.github.piotr_janczukowicz.gitlab.api.common;

import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

public final class CommonCatalogFixtures {

    private CommonCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabApplication application() {
        return GitLabApplicationBuilder.builder()
                .id(3_000_000_000L)
                .applicationId("5832fc6e14300a0d962240a8144466eef4ee93ef0d218477e55f11cf12fc3737")
                .applicationName("MyApplication")
                .callbackUrl("https://redirect.uri")
                .confidential(true)
                .scopes(List.of("api"))
                .granularScopes(List.of(granularScope()))
                .warnings(List.of(
                        "Tokens cannot use the MCP server without a user-level scope granting execute_mcp_tool."))
                .build();
    }

    public static GitLabApplicationWithSecret applicationWithSecret() {
        return GitLabApplicationWithSecretBuilder.builder()
                .id(3_000_000_000L)
                .applicationId("5832fc6e14300a0d962240a8144466eef4ee93ef0d218477e55f11cf12fc3737")
                .applicationName("MyApplication")
                .callbackUrl("https://redirect.uri")
                .confidential(true)
                .scopes(List.of("api"))
                .granularScopes(List.of(granularScope()))
                .warnings(List.of(
                        "Tokens cannot use the MCP server without a user-level scope granting execute_mcp_tool."))
                .secret("ee1dd64b6adc89cf7e2c23099301ccc2c61b441064e9324d963c46902a85ec34")
                .build();
    }

    public static GitLabApprovalRuleShort approvalRuleShort() {
        return GitLabApprovalRuleShortBuilder.builder()
                .id(3_000_000_000L)
                .name("QA")
                .ruleType("regular")
                .build();
    }

    public static GitLabApprovals approvals() {
        return GitLabApprovalsBuilder.builder()
                .user(userBasic())
                .approvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabAuditEvent auditEvent() {
        return GitLabAuditEventBuilder.builder()
                .id(3_000_000_000L)
                .authorId(3_000_000_000L)
                .entityId(3_000_000_000L)
                .entityType("entity_type")
                .eventName("event_name")
                .details(Map.of("key", "value"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabAwardEmoji awardEmoji() {
        return GitLabAwardEmojiBuilder.builder()
                .id(3_000_000_000L)
                .name("lizard")
                .user(userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .awardableId(3_000_000_000L)
                .awardableType("Issue")
                .url("https://example.com/emojis/example.gif")
                .build();
    }

    public static GitLabBadge badge() {
        return GitLabBadgeBuilder.builder()
                .name("Pipeline Status")
                .linkUrl("https://example.gitlab.com")
                .imageUrl("https://example.gitlab.com")
                .renderedLinkUrl("https://example.gitlab.com")
                .renderedImageUrl("https://example.gitlab.com")
                .id(3_000_000_000L)
                .kind("project")
                .build();
    }

    public static GitLabBasicBadgeDetails basicBadgeDetails() {
        return GitLabBasicBadgeDetailsBuilder.builder()
                .name("Pipeline Status")
                .linkUrl("https://example.gitlab.com")
                .imageUrl("https://example.gitlab.com")
                .renderedLinkUrl("https://example.gitlab.com")
                .renderedImageUrl("https://example.gitlab.com")
                .build();
    }

    public static GitLabBasicGroupDetails basicGroupDetails() {
        return GitLabBasicGroupDetailsBuilder.builder()
                .id(3_000_000_000L)
                .webUrl("http://gitlab.example.com/groups/diaspora")
                .name("Diaspora")
                .build();
    }

    public static GitLabBasicProjectDetails basicProjectDetails() {
        return GitLabBasicProjectDetailsBuilder.builder()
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
                .license(licenseBasic())
                .avatarUrl("http://example.com/uploads/project/avatar/3/uploads/avatar.png")
                .starCount(1)
                .lastActivityAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitLabVisibility.PRIVATE)
                .namespace(namespaceBasic())
                .customAttributes(List.of(customAttribute()))
                .repositoryStorage("default")
                .build();
    }

    public static GitLabBasicSnippet basicSnippet() {
        return GitLabBasicSnippetBuilder.builder()
                .id(3_000_000_000L)
                .title("test")
                .description("Ruby test snippet")
                .visibility(GitLabVisibility.PRIVATE)
                .author(userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .webUrl("http://example.com/example/example/snippets/1")
                .rawUrl("http://example.com/example/example/snippets/1/raw")
                .sshUrlToRepo("ssh://user@gitlab.example.com/snippets/65.git")
                .httpUrlToRepo("https://gitlab.example.com/snippets/65.git")
                .build();
    }

    public static GitLabBasicSuccess basicSuccess() {
        return GitLabBasicSuccessBuilder.builder()
                .success(Map.of("key", "value"))
                .build();
    }

    public static GitLabBlob blob() {
        return GitLabBlobBuilder.builder()
                .basename("README")
                .data("---\ntitle: Page\n---")
                .path("README.md")
                .filename("README.md")
                .id("2695effb5807a22ff3d138d593fd856244e155e7")
                .ref("main")
                .startline(1)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitLabBoard board() {
        return GitLabBoardBuilder.builder()
                .id(3_000_000_000L)
                .name("Development")
                .hideBacklogList(true)
                .hideClosedList(true)
                .project(basicProjectDetails())
                .lists(List.of(list()))
                .group(basicGroupDetails())
                .milestone(Map.of("key", "value"))
                .assignee(userBasic())
                .labels(List.of(labelBasic()))
                .weight(1)
                .build();
    }

    public static GitLabBulkImport bulkImport() {
        return GitLabBulkImportBuilder.builder()
                .id(3_000_000_000L)
                .status(GitLabBulkImportStatus.CREATED)
                .sourceType("gitlab")
                .sourceUrl("https://source.gitlab.com/")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .hasFailures(true)
                .build();
    }

    public static GitLabBulkImportsExportBatchStatus bulkImportsExportBatchStatus() {
        return GitLabBulkImportsExportBatchStatusBuilder.builder()
                .status(GitLabBulkImportsExportBatchStatusStatus.STARTED)
                .batchNumber(1)
                .objectsCount(1)
                .error("Error message")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabBulkImportsExportStatus bulkImportsExportStatus() {
        return GitLabBulkImportsExportStatusBuilder.builder()
                .relation("issues")
                .status(GitLabBulkImportsExportStatusStatus.PENDING)
                .error("Error message")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .batched(true)
                .batchesCount(1)
                .totalObjectsCount(1)
                .batches(List.of(bulkImportsExportBatchStatus()))
                .build();
    }

    public static GitLabBurndownEvent burndownEvent() {
        return GitLabBurndownEventBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .weight(1)
                .action("created")
                .build();
    }

    public static GitLabCiBridge ciBridge() {
        return GitLabCiBridgeBuilder.builder()
                .id(3_000_000_000L)
                .status("waiting_for_resource")
                .stage("deploy")
                .name("deploy_to_production")
                .ref("main")
                .tag(true)
                .coverage(1.5)
                .allowFailure(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .erasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1.5)
                .queuedDuration(1.5)
                .user(user())
                .commit(commit())
                .pipeline(ciPipelineBasic())
                .failureReason("script_failure")
                .webUrl("https://example.com/foo/bar/-/jobs/1")
                .project(ciBridgeProject())
                .downstreamPipeline(ciPipelineBasic())
                .build();
    }

    public static GitLabCiBridgeProject ciBridgeProject() {
        return GitLabCiBridgeProjectBuilder.builder()
                .ciJobTokenScopeEnabled(true)
                .build();
    }

    public static GitLabCiJob ciJob() {
        return GitLabCiJobBuilder.builder()
                .id(3_000_000_000L)
                .status(GitLabJobStatus.CREATED)
                .stage("deploy")
                .name("deploy_to_production")
                .ref("main")
                .tag(true)
                .coverage(1.5)
                .allowFailure(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .erasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1.5)
                .queuedDuration(1.5)
                .user(user())
                .commit(commit())
                .pipeline(ciPipelineBasic())
                .failureReason("script_failure")
                .webUrl("https://example.com/foo/bar/-/jobs/1")
                .project(ciJobProject())
                .artifactsFile(ciJobArtifactFile())
                .artifacts(List.of(ciJobArtifact()))
                .runner(ciRunner())
                .runnerManager(ciRunnerManager())
                .artifactsExpireAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archived(true)
                .tagList(List.of("ubuntu18"))
                .build();
    }

    public static GitLabCiJobArtifact ciJobArtifact() {
        return GitLabCiJobArtifactBuilder.builder()
                .fileType(GitLabCiJobArtifactFileType.ARCHIVE)
                .size(3_000_000_000L)
                .filename("artifacts.zip")
                .fileFormat(GitLabCiJobArtifactFileFormat.RAW)
                .build();
    }

    public static GitLabCiJobArtifactFile ciJobArtifactFile() {
        return GitLabCiJobArtifactFileBuilder.builder()
                .filename("artifacts.zip")
                .size(3_000_000_000L)
                .build();
    }

    public static GitLabCiJobProject ciJobProject() {
        return GitLabCiJobProjectBuilder.builder().ciJobTokenScopeEnabled(true).build();
    }

    public static GitLabCiPipeline ciPipeline() {
        return GitLabCiPipelineBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .sha("0ec9e58fdfca6cdd6652c083c9edb53abc0bad52")
                .ref("feature-branch")
                .status(GitLabPipelineStatus.CREATED)
                .source("push")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("https://gitlab.example.com/gitlab-org/gitlab-foss/-/pipelines/61")
                .beforeSha("a91957a858320c0e17f3a0eca7cfacbff50ea29a")
                .tag(true)
                .yamlErrors("widgets:build: needs 'widgets:test'")
                .user(userBasic())
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .committedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1)
                .queuedDuration(1)
                .coverage(1.5)
                .detailedStatus(detailedStatusEntity())
                .archived(true)
                .build();
    }

    public static GitLabCiPipelineBasic ciPipelineBasic() {
        return GitLabCiPipelineBasicBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .sha("0ec9e58fdfca6cdd6652c083c9edb53abc0bad52")
                .ref("feature-branch")
                .status(GitLabPipelineStatus.CREATED)
                .source("push")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("https://gitlab.example.com/gitlab-org/gitlab-foss/-/pipelines/61")
                .build();
    }

    public static GitLabCiResetTokenResult ciResetTokenResult() {
        return GitLabCiResetTokenResultBuilder.builder()
                .token("your_runner_token")
                .tokenExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabCiRunner ciRunner() {
        return GitLabCiRunnerBuilder.builder()
                .id(3_000_000_000L)
                .description("test-1-20150125")
                .ipAddress("127.0.0.1")
                .active(true)
                .paused(true)
                .isShared(true)
                .runnerType(GitLabRunnerType.INSTANCE_TYPE)
                .name("test")
                .online(true)
                .createdBy(userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status("online")
                .jobExecutionStatus(GitLabCiRunnerJobExecutionStatus.ACTIVE)
                .build();
    }

    public static GitLabCiRunnerController ciRunnerController() {
        return GitLabCiRunnerControllerBuilder.builder()
                .id(3_000_000_000L)
                .description("Controller for managing runner")
                .state("enabled")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabCiRunnerManager ciRunnerManager() {
        return GitLabCiRunnerManagerBuilder.builder()
                .id(3_000_000_000L)
                .systemId("runner-1")
                .version("16.11.0")
                .revision("91a27b2a")
                .platform("linux")
                .architecture("amd64")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .contactedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .ipAddress("127.0.0.1")
                .status("online")
                .jobExecutionStatus(GitLabCiRunnerManagerJobExecutionStatus.ACTIVE)
                .build();
    }

    public static GitLabCiRunnerRegistrationDetails ciRunnerRegistrationDetails() {
        return GitLabCiRunnerRegistrationDetailsBuilder.builder()
                .id(3_000_000_000L)
                .token("glrt-abc123")
                .tokenExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabCiRunnerWithUuid ciRunnerWithUuid() {
        return GitLabCiRunnerWithUuidBuilder.builder()
                .id(3_000_000_000L)
                .description("test-1-20150125")
                .ipAddress("127.0.0.1")
                .active(true)
                .paused(true)
                .isShared(true)
                .runnerType(GitLabRunnerType.INSTANCE_TYPE)
                .name("test")
                .online(true)
                .createdBy(userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status("online")
                .jobExecutionStatus(GitLabCiRunnerWithUuidJobExecutionStatus.ACTIVE)
                .uuid("01966aa0-f383-7a6b-b694-cd4f2f96cca1")
                .build();
    }

    public static GitLabCiVariable ciVariable() {
        return GitLabCiVariableBuilder.builder()
                .variableType(GitLabVariableType.ENV_VAR)
                .key("TEST_VARIABLE_1")
                .value("TEST_1")
                .hidden(true)
                .isProtected(true)
                .masked(true)
                .raw(true)
                .environmentScope("*")
                .description("This variable is being used for ...")
                .build();
    }

    public static GitLabCluster cluster() {
        return GitLabClusterBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .domain("domain")
                .enabled(true)
                .managed(true)
                .providerType("provider_type")
                .platformType("platform_type")
                .environmentScope("environment_scope")
                .clusterType("cluster_type")
                .namespacePerEnvironment(true)
                .user(userBasic())
                .platformKubernetes(platformKubernetes())
                .providerGcp(providerGcp())
                .managementProject(projectIdentity())
                .build();
    }

    public static GitLabClusterAgent clusterAgent() {
        return GitLabClusterAgentBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .configProject(projectIdentity())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdByUserId(3_000_000_000L)
                .isReceptive(true)
                .build();
    }

    public static GitLabClusterProject clusterProject() {
        return GitLabClusterProjectBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .domain("domain")
                .enabled(true)
                .managed(true)
                .providerType("provider_type")
                .platformType("platform_type")
                .environmentScope("environment_scope")
                .clusterType("cluster_type")
                .namespacePerEnvironment(true)
                .user(userBasic())
                .platformKubernetes(platformKubernetes())
                .providerGcp(providerGcp())
                .managementProject(projectIdentity())
                .project(basicProjectDetails())
                .build();
    }

    public static GitLabCommit commit() {
        return GitLabCommitBuilder.builder()
                .id("2695effb5807a22ff3d138d593fd856244e155e7")
                .shortId("2695effb")
                .createdAt(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .parentIds(List.of("2a4b78934375d7f53875269ffd4f45fd83a84ebe"))
                .title("Initial commit")
                .message("Initial commit")
                .authorName("John Smith")
                .authorEmail("john@example.com")
                .authoredDate(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .committerName("Jack Smith")
                .committerEmail("jack@example.com")
                .committedDate(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .trailers(Map.of("key", "value"))
                .extendedTrailers(Map.of("key", "value"))
                .webUrl(
                        "https://gitlab.example.com/janedoe/gitlab-foss/-/commit/ed899a2f4b50b4370feeea94676502b42383c746")
                .build();
    }

    public static GitLabCommitDetail commitDetail() {
        return GitLabCommitDetailBuilder.builder()
                .id("2695effb5807a22ff3d138d593fd856244e155e7")
                .shortId("2695effb")
                .createdAt(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .parentIds(List.of("2a4b78934375d7f53875269ffd4f45fd83a84ebe"))
                .title("Initial commit")
                .message("Initial commit")
                .authorName("John Smith")
                .authorEmail("john@example.com")
                .authoredDate(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .committerName("Jack Smith")
                .committerEmail("jack@example.com")
                .committedDate(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .trailers(Map.of("key", "value"))
                .extendedTrailers(Map.of("key", "value"))
                .webUrl(
                        "https://gitlab.example.com/janedoe/gitlab-foss/-/commit/ed899a2f4b50b4370feeea94676502b42383c746")
                .stats(commitStats())
                .status("success")
                .projectId(3_000_000_000L)
                .lastPipeline(ciPipelineBasic())
                .build();
    }

    public static GitLabCommitStats commitStats() {
        return GitLabCommitStatsBuilder.builder()
                .additions(1)
                .deletions(1)
                .total(1)
                .build();
    }

    public static GitLabContainerExpirationPolicy containerExpirationPolicy() {
        return GitLabContainerExpirationPolicyBuilder.builder()
                .cadence("7d")
                .enabled(true)
                .keepN(1)
                .olderThan("90d")
                .nameRegex(".*")
                .nameRegexKeep("name_regex_keep")
                .nextRunAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabContainerRegistryRepository containerRegistryRepository() {
        return GitLabContainerRegistryRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("releases")
                .path("group/project/releases")
                .projectId(3_000_000_000L)
                .location("gitlab.example.com/group/project/releases")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .cleanupPolicyStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tagsCount(1)
                .tags(List.of(containerRegistryTag()))
                .deleteApiPath("delete/api/path")
                .size(3_000_000_000L)
                .status("delete_scheduled")
                .build();
    }

    public static GitLabContainerRegistryTag containerRegistryTag() {
        return GitLabContainerRegistryTagBuilder.builder()
                .name("latest")
                .path("namespace1/project1/test_image_1:latest")
                .location("registry.dev/namespace1/project1/test_image_1:latest")
                .build();
    }

    public static GitLabCustomAttribute customAttribute() {
        return GitLabCustomAttributeBuilder.builder().key("foo").value("bar").build();
    }

    public static GitLabDependencyListExport dependencyListExport() {
        return GitLabDependencyListExportBuilder.builder()
                .id(3_000_000_000L)
                .status("status")
                .hasFinished(true)
                .exportType("export_type")
                .sendEmail(true)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .self("self")
                .download("download")
                .build();
    }

    public static GitLabDeployKey deployKey() {
        return GitLabDeployKeyBuilder.builder()
                .id(3_000_000_000L)
                .title("Sample key 25")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .key(
                        "ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAAAgQDNJAkI3Wdf0r13c8a5pEExB2YowPWCSVzfZV22pNBc1CuEbyYLHpUyaD0GwpGvFdx2aP7lMEk35k6Rz3ccBF6jRaVJyhsn5VNnW92PMpBJ/P1UebhXwsFHdQf5rTt082cSxWuk61kGWRQtk4ozt/J2DF/dIUVaLvc+z4HomT41fQ==")
                .usageType("auth")
                .fingerprint("4a:9d:64:15:ed:3a:e6:07:6e:89:36:b3:3b:03:05:d9")
                .fingerprintSha256("Jrs3LD1Ji30xNLtTVf9NDCj7kkBgPBb2pjvTZ3HfIgU")
                .projectsWithWriteAccess(List.of(projectIdentity()))
                .projectsWithReadonlyAccess(List.of(projectIdentity()))
                .build();
    }

    public static GitLabDeployKeyWithUser deployKeyWithUser() {
        return GitLabDeployKeyWithUserBuilder.builder()
                .id(3_000_000_000L)
                .title("Sample key 25")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .key(
                        "ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAAAgQDNJAkI3Wdf0r13c8a5pEExB2YowPWCSVzfZV22pNBc1CuEbyYLHpUyaD0GwpGvFdx2aP7lMEk35k6Rz3ccBF6jRaVJyhsn5VNnW92PMpBJ/P1UebhXwsFHdQf5rTt082cSxWuk61kGWRQtk4ozt/J2DF/dIUVaLvc+z4HomT41fQ==")
                .usageType("auth")
                .fingerprint("4a:9d:64:15:ed:3a:e6:07:6e:89:36:b3:3b:03:05:d9")
                .fingerprintSha256("Jrs3LD1Ji30xNLtTVf9NDCj7kkBgPBb2pjvTZ3HfIgU")
                .projectsWithWriteAccess(List.of(projectIdentity()))
                .projectsWithReadonlyAccess(List.of(projectIdentity()))
                .user(userPublic())
                .deployKeysProjects(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitLabDeployment deployment() {
        return GitLabDeploymentBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .ref("main")
                .sha("99d03678b90d914dbb1b109132516d71a4a03ea8")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(userBasic())
                .environment(environmentBasic())
                .deployable(ciJob())
                .status(GitLabDeploymentStatus.CREATED)
                .build();
    }

    public static GitLabDetailedStatusEntity detailedStatusEntity() {
        return GitLabDetailedStatusEntityBuilder.builder()
                .icon("status_success")
                .text("passed")
                .label("passed")
                .group("success")
                .tooltip("passed")
                .hasDetails(true)
                .detailsPath("/test-group/test-project/-/pipelines/287")
                .illustration(Map.of("key", "value"))
                .favicon("/assets/ci_favicons/favicon_status_success.png")
                .action(detailedStatusEntityAction())
                .build();
    }

    public static GitLabDetailedStatusEntityAction detailedStatusEntityAction() {
        return GitLabDetailedStatusEntityActionBuilder.builder()
                .icon("cancel")
                .title("Cancel")
                .path("/namespace1/project1/-/jobs/2/cancel")
                .method("post")
                .buttonTitle("Cancel this job")
                .confirmationMessage("Are you sure?")
                .build();
    }

    public static GitLabDiff diff() {
        return GitLabDiffBuilder.builder()
                .diff("@@ -71,6 +71,8 @@\\n...")
                .collapsed(true)
                .tooLarge(true)
                .newPath("doc/update/5.4-to-6.0.md")
                .oldPath("doc/update/5.4-to-6.0.md")
                .aMode("100755")
                .bMode("100644")
                .newFile(true)
                .renamedFile(true)
                .deletedFile(true)
                .generatedFile(true)
                .build();
    }

    public static GitLabDiffRefs diffRefs() {
        return GitLabDiffRefsBuilder.builder()
                .baseSha("b83d6e391c22777fca1ed3012fce84f633d7fed0")
                .headSha("b83d6e391c22777fca1ed3012fce84f633d7fed0")
                .startSha("b83d6e391c22777fca1ed3012fce84f633d7fed0")
                .build();
    }

    public static GitLabDiscussion discussion() {
        return GitLabDiscussionBuilder.builder()
                .id("6a9c1750b37d513a43987b574953fceb50b03ce7")
                .individualNote(true)
                .resolvable(true)
                .resolved(true)
                .notes(List.of(note()))
                .build();
    }

    public static GitLabEmail email() {
        return GitLabEmailBuilder.builder()
                .id(3_000_000_000L)
                .email("user@example.com")
                .confirmedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabEnvironmentBasic environmentBasic() {
        return GitLabEnvironmentBasicBuilder.builder()
                .id(3_000_000_000L)
                .name("deploy")
                .slug("deploy")
                .externalUrl("https://deploy.gitlab.example.com")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabEpic epic() {
        return GitLabEpicBuilder.builder()
                .id(3_000_000_000L)
                .workItemId(3_000_000_000L)
                .iid(3_000_000_000L)
                .color("#1068bf")
                .textColor("#1068bf")
                .groupId(3_000_000_000L)
                .parentId(3_000_000_000L)
                .parentIid(3_000_000_000L)
                .imported(true)
                .importedFrom("github")
                .title("My Epic")
                .description("Epic description")
                .confidential(true)
                .author(userBasic())
                .startDate(LocalDate.parse("2026-01-01"))
                .startDateIsFixed(true)
                .startDateFixed(LocalDate.parse("2026-01-01"))
                .startDateFromInheritedSource(Instant.parse("2026-01-01T00:00:00Z"))
                .startDateFromMilestones(Instant.parse("2026-01-01T00:00:00Z"))
                .endDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .dueDateIsFixed(true)
                .dueDateFixed(LocalDate.parse("2026-01-01"))
                .dueDateFromInheritedSource(Instant.parse("2026-01-01T00:00:00Z"))
                .dueDateFromMilestones(Instant.parse("2026-01-01T00:00:00Z"))
                .state("opened")
                .webEditUrl("http://gitlab.example.com/groups/test/-/epics/4/edit")
                .webUrl("http://gitlab.example.com/groups/test/-/epics/4")
                .references(issuableReferences())
                .reference("&1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .labels(List.of("label"))
                .upvotes(1)
                .downvotes(1)
                .subscribed(true)
                .links(epicLinks())
                .build();
    }

    public static GitLabEpicBaseEntity epicBaseEntity() {
        return GitLabEpicBaseEntityBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .title("title")
                .url("url")
                .groupId(3_000_000_000L)
                .humanReadableEndDate("human_readable_end_date")
                .humanReadableTimestamp("human_readable_timestamp")
                .build();
    }

    public static GitLabEpicIssue epicIssue() {
        return GitLabEpicIssueBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state(GitLabIssueState.OPENED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(userBasic())
                .labels(List.of("bug"))
                .milestone(milestone())
                .assignees(List.of(userBasic()))
                .author(userBasic())
                .type(GitLabEpicIssueType.ISSUE)
                .assignee(userBasic())
                .userNotesCount(1)
                .mergeRequestsCount(1)
                .upvotes(1)
                .downvotes(1)
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .discussionLocked(true)
                .issueType("issue")
                .webUrl("http://example.com/example/example/issues/14")
                .timeStats(issuableTimeStats())
                .taskCompletionStatus(taskCompletionStatus())
                .weight(1)
                .blockingIssuesCount(1)
                .hasTasks(true)
                .taskStatus("2 of 4 tasks completed")
                .links(epicIssueLinks())
                .references(issuableReferences())
                .severity(GitLabEpicIssueSeverity.UNKNOWN)
                .subscribed(true)
                .movedToId(3_000_000_000L)
                .imported(true)
                .importedFrom("github")
                .serviceDeskReplyTo("user@example.com")
                .epicIid(3_000_000_000L)
                .epic(epicBaseEntity())
                .iteration(iteration())
                .healthStatus("health_status")
                .epicIssueId(3_000_000_000L)
                .relativePosition(1)
                .build();
    }

    public static GitLabEpicIssueLinks epicIssueLinks() {
        return GitLabEpicIssueLinksBuilder.builder()
                .self("http://example.com/api/v4/projects/1/issues/2")
                .notes("http://example.com/api/v4/projects/1/issues/2/notes")
                .awardEmoji("http://example.com/api/v4/projects/1/issues/2/award_emoji")
                .project("http://example.com/api/v4/projects/1")
                .closedAsDuplicateOf("http://example.com/api/v4/projects/1/issues/75")
                .build();
    }

    public static GitLabEpicLinks epicLinks() {
        return GitLabEpicLinksBuilder.builder()
                .self("http://gitlab.example.com/api/v4/groups/7/epics/5")
                .epicIssues("http://gitlab.example.com/api/v4/groups/7/epics/5/issues")
                .group("http://gitlab.example.com/api/v4/groups/7")
                .parent("http://gitlab.example.com/api/v4/groups/7/epics/4")
                .build();
    }

    public static GitLabExternalIssue externalIssue() {
        return GitLabExternalIssueBuilder.builder()
                .title("External Issue PROJ-123")
                .id("PROJ-123")
                .build();
    }

    public static GitLabFeatureDefinition featureDefinition() {
        return GitLabFeatureDefinitionBuilder.builder()
                .name("name")
                .featureIssueUrl("feature_issue_url")
                .introducedByUrl("introduced_by_url")
                .rolloutIssueUrl("rollout_issue_url")
                .milestone("milestone")
                .logStateChanges(true)
                .type("type")
                .group("group")
                .defaultEnabled(true)
                .intendedToRolloutBy("intended_to_rollout_by")
                .build();
    }

    public static GitLabFeatureGate featureGate() {
        return GitLabFeatureGateBuilder.builder()
                .key("percentage_of_actors")
                .value(1)
                .build();
    }

    public static GitLabGeoNodeStatus geoNodeStatus() {
        return GitLabGeoNodeStatusBuilder.builder()
                .container(geoNodeStatusContainer())
                .abuse(geoNodeStatusAbuse())
                .achievement(geoNodeStatusAchievement())
                .alert(geoNodeStatusAlert())
                .appearance(geoNodeStatusAppearance())
                .bulk(geoNodeStatusBulk())
                .ci(geoNodeStatusCi())
                .dependency(geoNodeStatusDependency())
                .design(geoNodeStatusDesign())
                .group(geoNodeStatusGroup())
                .importValue(geoNodeStatusImport())
                .issuable(geoNodeStatusIssuable())
                .job(geoNodeStatusJob())
                .lfs(geoNodeStatusLfs())
                .merge(geoNodeStatusMerge())
                .organization(geoNodeStatusOrganization())
                .packageValue(geoNodeStatusPackage())
                .packages(geoNodeStatusPackages())
                .pages(geoNodeStatusPages())
                .personal(geoNodeStatusPersonal())
                .pipeline(geoNodeStatusPipeline())
                .project(geoNodeStatusProject())
                .snippet(geoNodeStatusSnippet())
                .supply(geoNodeStatusSupply())
                .terraform(geoNodeStatusTerraform())
                .uploads(geoNodeStatusUploads())
                .user(geoNodeStatusUser())
                .vulnerability(geoNodeStatusVulnerability())
                .ai(geoNodeStatusAi())
                .duo(geoNodeStatusDuo())
                .other(geoNodeStatusOther())
                .build();
    }

    public static GitLabGeoNodeStatusAbuse geoNodeStatusAbuse() {
        return GitLabGeoNodeStatusAbuseBuilder.builder()
                .abuseReportUploadsCount(1)
                .abuseReportUploadsChecksumTotalCount(1)
                .abuseReportUploadsChecksummedCount(1)
                .abuseReportUploadsChecksumFailedCount(1)
                .abuseReportUploadsSyncedCount(1)
                .abuseReportUploadsFailedCount(1)
                .abuseReportUploadsRegistryCount(1)
                .abuseReportUploadsVerificationTotalCount(1)
                .abuseReportUploadsVerifiedCount(1)
                .abuseReportUploadsVerificationFailedCount(1)
                .abuseReportUploadsOldestUnsyncedTime(1)
                .abuseReportUploadsSyncedInPercentage("abuse_report_uploads_synced_in_percentage")
                .abuseReportUploadsVerifiedInPercentage("abuse_report_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusAchievement geoNodeStatusAchievement() {
        return GitLabGeoNodeStatusAchievementBuilder.builder()
                .achievementUploadsCount(1)
                .achievementUploadsChecksumTotalCount(1)
                .achievementUploadsChecksummedCount(1)
                .achievementUploadsChecksumFailedCount(1)
                .achievementUploadsSyncedCount(1)
                .achievementUploadsFailedCount(1)
                .achievementUploadsRegistryCount(1)
                .achievementUploadsVerificationTotalCount(1)
                .achievementUploadsVerifiedCount(1)
                .achievementUploadsVerificationFailedCount(1)
                .achievementUploadsOldestUnsyncedTime(1)
                .achievementUploadsSyncedInPercentage("achievement_uploads_synced_in_percentage")
                .achievementUploadsVerifiedInPercentage("achievement_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusAi geoNodeStatusAi() {
        return GitLabGeoNodeStatusAiBuilder.builder()
                .aiVectorizableFileUploadsCount(1)
                .aiVectorizableFileUploadsChecksumTotalCount(1)
                .aiVectorizableFileUploadsChecksummedCount(1)
                .aiVectorizableFileUploadsChecksumFailedCount(1)
                .aiVectorizableFileUploadsSyncedCount(1)
                .aiVectorizableFileUploadsFailedCount(1)
                .aiVectorizableFileUploadsRegistryCount(1)
                .aiVectorizableFileUploadsVerificationTotalCount(1)
                .aiVectorizableFileUploadsVerifiedCount(1)
                .aiVectorizableFileUploadsVerificationFailedCount(1)
                .aiVectorizableFileUploadsOldestUnsyncedTime(1)
                .aiVectorizableFileUploadsSyncedInPercentage("0.00%")
                .aiVectorizableFileUploadsVerifiedInPercentage("0.00%")
                .build();
    }

    public static GitLabGeoNodeStatusAlert geoNodeStatusAlert() {
        return GitLabGeoNodeStatusAlertBuilder.builder()
                .alertManagementMetricImageUploadsCount(1)
                .alertManagementMetricImageUploadsChecksumTotalCount(1)
                .alertManagementMetricImageUploadsChecksummedCount(1)
                .alertManagementMetricImageUploadsChecksumFailedCount(1)
                .alertManagementMetricImageUploadsSyncedCount(1)
                .alertManagementMetricImageUploadsFailedCount(1)
                .alertManagementMetricImageUploadsRegistryCount(1)
                .alertManagementMetricImageUploadsVerificationTotalCount(1)
                .alertManagementMetricImageUploadsVerifiedCount(1)
                .alertManagementMetricImageUploadsVerificationFailedCount(1)
                .alertManagementMetricImageUploadsOldestUnsyncedTime(1)
                .alertManagementMetricImageUploadsSyncedInPercentage(
                        "alert_management_metric_image_uploads_synced_in_percentage")
                .alertManagementMetricImageUploadsVerifiedInPercentage(
                        "alert_management_metric_image_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusAppearance geoNodeStatusAppearance() {
        return GitLabGeoNodeStatusAppearanceBuilder.builder()
                .appearanceUploadsCount(1)
                .appearanceUploadsChecksumTotalCount(1)
                .appearanceUploadsChecksummedCount(1)
                .appearanceUploadsChecksumFailedCount(1)
                .appearanceUploadsSyncedCount(1)
                .appearanceUploadsFailedCount(1)
                .appearanceUploadsRegistryCount(1)
                .appearanceUploadsVerificationTotalCount(1)
                .appearanceUploadsVerifiedCount(1)
                .appearanceUploadsVerificationFailedCount(1)
                .appearanceUploadsOldestUnsyncedTime(1)
                .appearanceUploadsSyncedInPercentage("appearance_uploads_synced_in_percentage")
                .appearanceUploadsVerifiedInPercentage("appearance_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusBulk geoNodeStatusBulk() {
        return GitLabGeoNodeStatusBulkBuilder.builder()
                .bulkImportExportUploadUploadsCount(1)
                .bulkImportExportUploadUploadsChecksumTotalCount(1)
                .bulkImportExportUploadUploadsChecksummedCount(1)
                .bulkImportExportUploadUploadsChecksumFailedCount(1)
                .bulkImportExportUploadUploadsSyncedCount(1)
                .bulkImportExportUploadUploadsFailedCount(1)
                .bulkImportExportUploadUploadsRegistryCount(1)
                .bulkImportExportUploadUploadsVerificationTotalCount(1)
                .bulkImportExportUploadUploadsVerifiedCount(1)
                .bulkImportExportUploadUploadsVerificationFailedCount(1)
                .bulkImportExportUploadUploadsOldestUnsyncedTime(1)
                .bulkImportExportUploadUploadsSyncedInPercentage(
                        "bulk_import_export_upload_uploads_synced_in_percentage")
                .bulkImportExportUploadUploadsVerifiedInPercentage(
                        "bulk_import_export_upload_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusCi geoNodeStatusCi() {
        return GitLabGeoNodeStatusCiBuilder.builder()
                .ciSecureFilesCount(1)
                .ciSecureFilesChecksumTotalCount(1)
                .ciSecureFilesChecksummedCount(1)
                .ciSecureFilesChecksumFailedCount(1)
                .ciSecureFilesSyncedCount(1)
                .ciSecureFilesFailedCount(1)
                .ciSecureFilesRegistryCount(1)
                .ciSecureFilesVerificationTotalCount(1)
                .ciSecureFilesVerifiedCount(1)
                .ciSecureFilesVerificationFailedCount(1)
                .ciSecureFilesOldestUnsyncedTime(1)
                .ciSecureFilesSyncedInPercentage("ci_secure_files_synced_in_percentage")
                .ciSecureFilesVerifiedInPercentage("ci_secure_files_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusContainer geoNodeStatusContainer() {
        return GitLabGeoNodeStatusContainerBuilder.builder()
                .containerRepositoriesReplicationEnabled(true)
                .containerRepositoriesCount(1)
                .containerRepositoriesChecksumTotalCount(1)
                .containerRepositoriesChecksummedCount(1)
                .containerRepositoriesChecksumFailedCount(1)
                .containerRepositoriesSyncedCount(1)
                .containerRepositoriesFailedCount(1)
                .containerRepositoriesRegistryCount(1)
                .containerRepositoriesVerificationTotalCount(1)
                .containerRepositoriesVerifiedCount(1)
                .containerRepositoriesVerificationFailedCount(1)
                .containerRepositoriesOldestUnsyncedTime(1)
                .containerRepositoriesSyncedInPercentage("container_repositories_synced_in_percentage")
                .containerRepositoriesVerifiedInPercentage("container_repositories_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusDependency geoNodeStatusDependency() {
        return GitLabGeoNodeStatusDependencyBuilder.builder()
                .dependencyListExportPartUploadsCount(1)
                .dependencyListExportPartUploadsChecksumTotalCount(1)
                .dependencyListExportPartUploadsChecksummedCount(1)
                .dependencyListExportPartUploadsChecksumFailedCount(1)
                .dependencyListExportPartUploadsSyncedCount(1)
                .dependencyListExportPartUploadsFailedCount(1)
                .dependencyListExportPartUploadsRegistryCount(1)
                .dependencyListExportPartUploadsVerificationTotalCount(1)
                .dependencyListExportPartUploadsVerifiedCount(1)
                .dependencyListExportPartUploadsVerificationFailedCount(1)
                .dependencyListExportPartUploadsOldestUnsyncedTime(1)
                .dependencyListExportUploadsCount(1)
                .dependencyListExportUploadsChecksumTotalCount(1)
                .dependencyListExportUploadsChecksummedCount(1)
                .dependencyListExportUploadsChecksumFailedCount(1)
                .dependencyListExportUploadsSyncedCount(1)
                .dependencyListExportUploadsFailedCount(1)
                .dependencyListExportUploadsRegistryCount(1)
                .dependencyListExportUploadsVerificationTotalCount(1)
                .dependencyListExportUploadsVerifiedCount(1)
                .dependencyListExportUploadsVerificationFailedCount(1)
                .dependencyListExportUploadsOldestUnsyncedTime(1)
                .dependencyProxyBlobsCount(1)
                .dependencyProxyBlobsChecksumTotalCount(1)
                .dependencyProxyBlobsChecksummedCount(1)
                .dependencyProxyBlobsChecksumFailedCount(1)
                .dependencyProxyBlobsSyncedCount(1)
                .dependencyProxyBlobsFailedCount(1)
                .dependencyProxyBlobsRegistryCount(1)
                .dependencyProxyBlobsVerificationTotalCount(1)
                .dependencyProxyBlobsVerifiedCount(1)
                .dependencyProxyBlobsVerificationFailedCount(1)
                .dependencyProxyBlobsOldestUnsyncedTime(1)
                .dependencyProxyManifestsCount(1)
                .dependencyProxyManifestsChecksumTotalCount(1)
                .dependencyProxyManifestsChecksummedCount(1)
                .dependencyProxyManifestsChecksumFailedCount(1)
                .dependencyProxyManifestsSyncedCount(1)
                .dependencyProxyManifestsFailedCount(1)
                .dependencyProxyManifestsRegistryCount(1)
                .dependencyProxyManifestsVerificationTotalCount(1)
                .dependencyProxyManifestsVerifiedCount(1)
                .dependencyProxyManifestsVerificationFailedCount(1)
                .dependencyProxyManifestsOldestUnsyncedTime(1)
                .dependencyListExportPartUploadsSyncedInPercentage(
                        "dependency_list_export_part_uploads_synced_in_percentage")
                .dependencyListExportPartUploadsVerifiedInPercentage(
                        "dependency_list_export_part_uploads_verified_in_percentage")
                .dependencyListExportUploadsSyncedInPercentage("dependency_list_export_uploads_synced_in_percentage")
                .dependencyListExportUploadsVerifiedInPercentage(
                        "dependency_list_export_uploads_verified_in_percentage")
                .dependencyProxyBlobsSyncedInPercentage("dependency_proxy_blobs_synced_in_percentage")
                .dependencyProxyBlobsVerifiedInPercentage("dependency_proxy_blobs_verified_in_percentage")
                .dependencyProxyManifestsSyncedInPercentage("dependency_proxy_manifests_synced_in_percentage")
                .dependencyProxyManifestsVerifiedInPercentage("dependency_proxy_manifests_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusDesign geoNodeStatusDesign() {
        return GitLabGeoNodeStatusDesignBuilder.builder()
                .designManagementActionUploadsCount(1)
                .designManagementActionUploadsChecksumTotalCount(1)
                .designManagementActionUploadsChecksummedCount(1)
                .designManagementActionUploadsChecksumFailedCount(1)
                .designManagementActionUploadsSyncedCount(1)
                .designManagementActionUploadsFailedCount(1)
                .designManagementActionUploadsRegistryCount(1)
                .designManagementActionUploadsVerificationTotalCount(1)
                .designManagementActionUploadsVerifiedCount(1)
                .designManagementActionUploadsVerificationFailedCount(1)
                .designManagementActionUploadsOldestUnsyncedTime(1)
                .designManagementRepositoriesCount(1)
                .designManagementRepositoriesChecksumTotalCount(1)
                .designManagementRepositoriesChecksummedCount(1)
                .designManagementRepositoriesChecksumFailedCount(1)
                .designManagementRepositoriesSyncedCount(1)
                .designManagementRepositoriesFailedCount(1)
                .designManagementRepositoriesRegistryCount(1)
                .designManagementRepositoriesVerificationTotalCount(1)
                .designManagementRepositoriesVerifiedCount(1)
                .designManagementRepositoriesVerificationFailedCount(1)
                .designManagementRepositoriesOldestUnsyncedTime(1)
                .designManagementActionUploadsSyncedInPercentage(
                        "design_management_action_uploads_synced_in_percentage")
                .designManagementActionUploadsVerifiedInPercentage(
                        "design_management_action_uploads_verified_in_percentage")
                .designManagementRepositoriesSyncedInPercentage("design_management_repositories_synced_in_percentage")
                .designManagementRepositoriesVerifiedInPercentage(
                        "design_management_repositories_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusDuo geoNodeStatusDuo() {
        return GitLabGeoNodeStatusDuoBuilder.builder()
                .duoWorkflowsSessionFilesCount(1)
                .duoWorkflowsSessionFilesChecksumTotalCount(1)
                .duoWorkflowsSessionFilesChecksummedCount(1)
                .duoWorkflowsSessionFilesChecksumFailedCount(1)
                .duoWorkflowsSessionFilesSyncedCount(1)
                .duoWorkflowsSessionFilesFailedCount(1)
                .duoWorkflowsSessionFilesRegistryCount(1)
                .duoWorkflowsSessionFilesVerificationTotalCount(1)
                .duoWorkflowsSessionFilesVerifiedCount(1)
                .duoWorkflowsSessionFilesVerificationFailedCount(1)
                .duoWorkflowsSessionFilesOldestUnsyncedTime(1)
                .duoWorkflowsSessionFilesSyncedInPercentage("duo_workflows_session_files_synced_in_percentage")
                .duoWorkflowsSessionFilesVerifiedInPercentage("duo_workflows_session_files_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusGroup geoNodeStatusGroup() {
        return GitLabGeoNodeStatusGroupBuilder.builder()
                .groupUploadsCount(1)
                .groupUploadsChecksumTotalCount(1)
                .groupUploadsChecksummedCount(1)
                .groupUploadsChecksumFailedCount(1)
                .groupUploadsSyncedCount(1)
                .groupUploadsFailedCount(1)
                .groupUploadsRegistryCount(1)
                .groupUploadsVerificationTotalCount(1)
                .groupUploadsVerifiedCount(1)
                .groupUploadsVerificationFailedCount(1)
                .groupUploadsOldestUnsyncedTime(1)
                .groupWikiRepositoriesCount(1)
                .groupWikiRepositoriesChecksumTotalCount(1)
                .groupWikiRepositoriesChecksummedCount(1)
                .groupWikiRepositoriesChecksumFailedCount(1)
                .groupWikiRepositoriesSyncedCount(1)
                .groupWikiRepositoriesFailedCount(1)
                .groupWikiRepositoriesRegistryCount(1)
                .groupWikiRepositoriesVerificationTotalCount(1)
                .groupWikiRepositoriesVerifiedCount(1)
                .groupWikiRepositoriesVerificationFailedCount(1)
                .groupWikiRepositoriesOldestUnsyncedTime(1)
                .groupUploadsSyncedInPercentage("group_uploads_synced_in_percentage")
                .groupUploadsVerifiedInPercentage("group_uploads_verified_in_percentage")
                .groupWikiRepositoriesSyncedInPercentage("group_wiki_repositories_synced_in_percentage")
                .groupWikiRepositoriesVerifiedInPercentage("group_wiki_repositories_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusImport geoNodeStatusImport() {
        return GitLabGeoNodeStatusImportBuilder.builder()
                .importExportUploadUploadsCount(1)
                .importExportUploadUploadsChecksumTotalCount(1)
                .importExportUploadUploadsChecksummedCount(1)
                .importExportUploadUploadsChecksumFailedCount(1)
                .importExportUploadUploadsSyncedCount(1)
                .importExportUploadUploadsFailedCount(1)
                .importExportUploadUploadsRegistryCount(1)
                .importExportUploadUploadsVerificationTotalCount(1)
                .importExportUploadUploadsVerifiedCount(1)
                .importExportUploadUploadsVerificationFailedCount(1)
                .importExportUploadUploadsOldestUnsyncedTime(1)
                .importExportUploadUploadsSyncedInPercentage("import_export_upload_uploads_synced_in_percentage")
                .importExportUploadUploadsVerifiedInPercentage("import_export_upload_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusIssuable geoNodeStatusIssuable() {
        return GitLabGeoNodeStatusIssuableBuilder.builder()
                .issuableMetricImageUploadsCount(1)
                .issuableMetricImageUploadsChecksumTotalCount(1)
                .issuableMetricImageUploadsChecksummedCount(1)
                .issuableMetricImageUploadsChecksumFailedCount(1)
                .issuableMetricImageUploadsSyncedCount(1)
                .issuableMetricImageUploadsFailedCount(1)
                .issuableMetricImageUploadsRegistryCount(1)
                .issuableMetricImageUploadsVerificationTotalCount(1)
                .issuableMetricImageUploadsVerifiedCount(1)
                .issuableMetricImageUploadsVerificationFailedCount(1)
                .issuableMetricImageUploadsOldestUnsyncedTime(1)
                .issuableMetricImageUploadsSyncedInPercentage("issuable_metric_image_uploads_synced_in_percentage")
                .issuableMetricImageUploadsVerifiedInPercentage("issuable_metric_image_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusJob geoNodeStatusJob() {
        return GitLabGeoNodeStatusJobBuilder.builder()
                .jobArtifactsCount(1)
                .jobArtifactsChecksumTotalCount(1)
                .jobArtifactsChecksummedCount(1)
                .jobArtifactsChecksumFailedCount(1)
                .jobArtifactsSyncedCount(1)
                .jobArtifactsFailedCount(1)
                .jobArtifactsRegistryCount(1)
                .jobArtifactsVerificationTotalCount(1)
                .jobArtifactsVerifiedCount(1)
                .jobArtifactsVerificationFailedCount(1)
                .jobArtifactsOldestUnsyncedTime(1)
                .jobArtifactsSyncedInPercentage("job_artifacts_synced_in_percentage")
                .jobArtifactsVerifiedInPercentage("job_artifacts_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusLfs geoNodeStatusLfs() {
        return GitLabGeoNodeStatusLfsBuilder.builder()
                .lfsObjectsCount(1)
                .lfsObjectsChecksumTotalCount(1)
                .lfsObjectsChecksummedCount(1)
                .lfsObjectsChecksumFailedCount(1)
                .lfsObjectsSyncedCount(1)
                .lfsObjectsFailedCount(1)
                .lfsObjectsRegistryCount(1)
                .lfsObjectsVerificationTotalCount(1)
                .lfsObjectsVerifiedCount(1)
                .lfsObjectsVerificationFailedCount(1)
                .lfsObjectsOldestUnsyncedTime(1)
                .lfsObjectsSyncedInPercentage("lfs_objects_synced_in_percentage")
                .lfsObjectsVerifiedInPercentage("lfs_objects_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusLinks geoNodeStatusLinks() {
        return GitLabGeoNodeStatusLinksBuilder.builder()
                .self("self")
                .node("node")
                .build();
    }

    public static GitLabGeoNodeStatusMerge geoNodeStatusMerge() {
        return GitLabGeoNodeStatusMergeBuilder.builder()
                .mergeRequestDiffsCount(1)
                .mergeRequestDiffsChecksumTotalCount(1)
                .mergeRequestDiffsChecksummedCount(1)
                .mergeRequestDiffsChecksumFailedCount(1)
                .mergeRequestDiffsSyncedCount(1)
                .mergeRequestDiffsFailedCount(1)
                .mergeRequestDiffsRegistryCount(1)
                .mergeRequestDiffsVerificationTotalCount(1)
                .mergeRequestDiffsVerifiedCount(1)
                .mergeRequestDiffsVerificationFailedCount(1)
                .mergeRequestDiffsOldestUnsyncedTime(1)
                .mergeRequestDiffsSyncedInPercentage("merge_request_diffs_synced_in_percentage")
                .mergeRequestDiffsVerifiedInPercentage("merge_request_diffs_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusOrganization geoNodeStatusOrganization() {
        return GitLabGeoNodeStatusOrganizationBuilder.builder()
                .organizationDetailUploadsCount(1)
                .organizationDetailUploadsChecksumTotalCount(1)
                .organizationDetailUploadsChecksummedCount(1)
                .organizationDetailUploadsChecksumFailedCount(1)
                .organizationDetailUploadsSyncedCount(1)
                .organizationDetailUploadsFailedCount(1)
                .organizationDetailUploadsRegistryCount(1)
                .organizationDetailUploadsVerificationTotalCount(1)
                .organizationDetailUploadsVerifiedCount(1)
                .organizationDetailUploadsVerificationFailedCount(1)
                .organizationDetailUploadsOldestUnsyncedTime(1)
                .organizationDetailUploadsSyncedInPercentage("organization_detail_uploads_synced_in_percentage")
                .organizationDetailUploadsVerifiedInPercentage("organization_detail_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusOther geoNodeStatusOther() {
        return GitLabGeoNodeStatusOtherBuilder.builder()
                .geoNodeId(3_000_000_000L)
                .projectsCount(1)
                .gitFetchEventCountWeekly(1)
                .gitPushEventCountWeekly(1)
                .proxyRemoteRequestsEventCountWeekly(1)
                .proxyLocalRequestsEventCountWeekly(1)
                .repositoriesCheckedInPercentage("repositories_checked_in_percentage")
                .repositoriesCount(1)
                .repositoriesCheckedCount(1)
                .repositoriesCheckedFailedCount(1)
                .replicationSlotsUsedInPercentage("replication_slots_used_in_percentage")
                .replicationSlotsCount(1)
                .replicationSlotsUsedCount(1)
                .replicationSlotsMaxRetainedWalBytes(3_000_000_000L)
                .healthy(true)
                .health("health")
                .healthStatus("health_status")
                .missingOauthApplication(true)
                .dbReplicationLagSeconds(1)
                .lastEventId(3_000_000_000L)
                .lastEventTimestamp(1)
                .lastSuccessfulStatusCheckTimestamp(1)
                .cursorLastEventId(3_000_000_000L)
                .cursorLastEventTimestamp(1)
                .version("version")
                .revision("revision")
                .selectiveSyncType("selective_sync_type")
                .namespaces(List.of(namespaceBasic()))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .storageShards(List.of(storageShardEntity()))
                .storageShardsMatch(true)
                .links(geoNodeStatusLinks())
                .build();
    }

    public static GitLabGeoNodeStatusPackage geoNodeStatusPackage() {
        return GitLabGeoNodeStatusPackageBuilder.builder()
                .packageFilesCount(1)
                .packageFilesChecksumTotalCount(1)
                .packageFilesChecksummedCount(1)
                .packageFilesChecksumFailedCount(1)
                .packageFilesSyncedCount(1)
                .packageFilesFailedCount(1)
                .packageFilesRegistryCount(1)
                .packageFilesVerificationTotalCount(1)
                .packageFilesVerifiedCount(1)
                .packageFilesVerificationFailedCount(1)
                .packageFilesOldestUnsyncedTime(1)
                .packageFilesSyncedInPercentage("package_files_synced_in_percentage")
                .packageFilesVerifiedInPercentage("package_files_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusPackages geoNodeStatusPackages() {
        return GitLabGeoNodeStatusPackagesBuilder.builder()
                .packagesDebianProjectComponentFilesCount(1)
                .packagesDebianProjectComponentFilesChecksumTotalCount(1)
                .packagesDebianProjectComponentFilesChecksummedCount(1)
                .packagesDebianProjectComponentFilesChecksumFailedCount(1)
                .packagesDebianProjectComponentFilesSyncedCount(1)
                .packagesDebianProjectComponentFilesFailedCount(1)
                .packagesDebianProjectComponentFilesRegistryCount(1)
                .packagesDebianProjectComponentFilesVerificationTotalCount(1)
                .packagesDebianProjectComponentFilesVerifiedCount(1)
                .packagesDebianProjectComponentFilesVerificationFailedCount(1)
                .packagesDebianProjectComponentFilesOldestUnsyncedTime(1)
                .packagesHelmMetadataCachesCount(1)
                .packagesHelmMetadataCachesChecksumTotalCount(1)
                .packagesHelmMetadataCachesChecksummedCount(1)
                .packagesHelmMetadataCachesChecksumFailedCount(1)
                .packagesHelmMetadataCachesSyncedCount(1)
                .packagesHelmMetadataCachesFailedCount(1)
                .packagesHelmMetadataCachesRegistryCount(1)
                .packagesHelmMetadataCachesVerificationTotalCount(1)
                .packagesHelmMetadataCachesVerifiedCount(1)
                .packagesHelmMetadataCachesVerificationFailedCount(1)
                .packagesHelmMetadataCachesOldestUnsyncedTime(1)
                .packagesNugetSymbolsCount(1)
                .packagesNugetSymbolsChecksumTotalCount(1)
                .packagesNugetSymbolsChecksummedCount(1)
                .packagesNugetSymbolsChecksumFailedCount(1)
                .packagesNugetSymbolsSyncedCount(1)
                .packagesNugetSymbolsFailedCount(1)
                .packagesNugetSymbolsRegistryCount(1)
                .packagesNugetSymbolsVerificationTotalCount(1)
                .packagesNugetSymbolsVerifiedCount(1)
                .packagesNugetSymbolsVerificationFailedCount(1)
                .packagesNugetSymbolsOldestUnsyncedTime(1)
                .packagesDebianProjectComponentFilesSyncedInPercentage(
                        "packages_debian_project_component_files_synced_in_percentage")
                .packagesDebianProjectComponentFilesVerifiedInPercentage(
                        "packages_debian_project_component_files_verified_in_percentage")
                .packagesHelmMetadataCachesSyncedInPercentage("packages_helm_metadata_caches_synced_in_percentage")
                .packagesHelmMetadataCachesVerifiedInPercentage("packages_helm_metadata_caches_verified_in_percentage")
                .packagesNugetSymbolsSyncedInPercentage("packages_nuget_symbols_synced_in_percentage")
                .packagesNugetSymbolsVerifiedInPercentage("packages_nuget_symbols_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusPages geoNodeStatusPages() {
        return GitLabGeoNodeStatusPagesBuilder.builder()
                .pagesDeploymentsCount(1)
                .pagesDeploymentsChecksumTotalCount(1)
                .pagesDeploymentsChecksummedCount(1)
                .pagesDeploymentsChecksumFailedCount(1)
                .pagesDeploymentsSyncedCount(1)
                .pagesDeploymentsFailedCount(1)
                .pagesDeploymentsRegistryCount(1)
                .pagesDeploymentsVerificationTotalCount(1)
                .pagesDeploymentsVerifiedCount(1)
                .pagesDeploymentsVerificationFailedCount(1)
                .pagesDeploymentsOldestUnsyncedTime(1)
                .pagesDeploymentsSyncedInPercentage("pages_deployments_synced_in_percentage")
                .pagesDeploymentsVerifiedInPercentage("pages_deployments_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusPersonal geoNodeStatusPersonal() {
        return GitLabGeoNodeStatusPersonalBuilder.builder()
                .personalSnippetUploadsCount(1)
                .personalSnippetUploadsChecksumTotalCount(1)
                .personalSnippetUploadsChecksummedCount(1)
                .personalSnippetUploadsChecksumFailedCount(1)
                .personalSnippetUploadsSyncedCount(1)
                .personalSnippetUploadsFailedCount(1)
                .personalSnippetUploadsRegistryCount(1)
                .personalSnippetUploadsVerificationTotalCount(1)
                .personalSnippetUploadsVerifiedCount(1)
                .personalSnippetUploadsVerificationFailedCount(1)
                .personalSnippetUploadsOldestUnsyncedTime(1)
                .personalSnippetUploadsSyncedInPercentage("personal_snippet_uploads_synced_in_percentage")
                .personalSnippetUploadsVerifiedInPercentage("personal_snippet_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusPipeline geoNodeStatusPipeline() {
        return GitLabGeoNodeStatusPipelineBuilder.builder()
                .pipelineArtifactsCount(1)
                .pipelineArtifactsChecksumTotalCount(1)
                .pipelineArtifactsChecksummedCount(1)
                .pipelineArtifactsChecksumFailedCount(1)
                .pipelineArtifactsSyncedCount(1)
                .pipelineArtifactsFailedCount(1)
                .pipelineArtifactsRegistryCount(1)
                .pipelineArtifactsVerificationTotalCount(1)
                .pipelineArtifactsVerifiedCount(1)
                .pipelineArtifactsVerificationFailedCount(1)
                .pipelineArtifactsOldestUnsyncedTime(1)
                .pipelineArtifactsSyncedInPercentage("pipeline_artifacts_synced_in_percentage")
                .pipelineArtifactsVerifiedInPercentage("pipeline_artifacts_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusProject geoNodeStatusProject() {
        return GitLabGeoNodeStatusProjectBuilder.builder()
                .projectImportExportRelationExportUploadUploadsCount(1)
                .projectImportExportRelationExportUploadUploadsChecksumTotalCount(1)
                .projectImportExportRelationExportUploadUploadsChecksummedCount(1)
                .projectImportExportRelationExportUploadUploadsChecksumFailedCount(1)
                .projectImportExportRelationExportUploadUploadsSyncedCount(1)
                .projectImportExportRelationExportUploadUploadsFailedCount(1)
                .projectImportExportRelationExportUploadUploadsRegistryCount(1)
                .projectImportExportRelationExportUploadUploadsVerificationTotalCount(1)
                .projectImportExportRelationExportUploadUploadsVerifiedCount(1)
                .projectImportExportRelationExportUploadUploadsVerificationFailedCount(1)
                .projectImportExportRelationExportUploadUploadsOldestUnsyncedTime(1)
                .projectRepositoriesCount(1)
                .projectRepositoriesChecksumTotalCount(1)
                .projectRepositoriesChecksummedCount(1)
                .projectRepositoriesChecksumFailedCount(1)
                .projectRepositoriesSyncedCount(1)
                .projectRepositoriesFailedCount(1)
                .projectRepositoriesRegistryCount(1)
                .projectRepositoriesVerificationTotalCount(1)
                .projectRepositoriesVerifiedCount(1)
                .projectRepositoriesVerificationFailedCount(1)
                .projectRepositoriesOldestUnsyncedTime(1)
                .projectTopicUploadsCount(1)
                .projectTopicUploadsChecksumTotalCount(1)
                .projectTopicUploadsChecksummedCount(1)
                .projectTopicUploadsChecksumFailedCount(1)
                .projectTopicUploadsSyncedCount(1)
                .projectTopicUploadsFailedCount(1)
                .projectTopicUploadsRegistryCount(1)
                .projectTopicUploadsVerificationTotalCount(1)
                .projectTopicUploadsVerifiedCount(1)
                .projectTopicUploadsVerificationFailedCount(1)
                .projectTopicUploadsOldestUnsyncedTime(1)
                .projectUploadsCount(1)
                .projectUploadsChecksumTotalCount(1)
                .projectUploadsChecksummedCount(1)
                .projectUploadsChecksumFailedCount(1)
                .projectUploadsSyncedCount(1)
                .projectUploadsFailedCount(1)
                .projectUploadsRegistryCount(1)
                .projectUploadsVerificationTotalCount(1)
                .projectUploadsVerifiedCount(1)
                .projectUploadsVerificationFailedCount(1)
                .projectUploadsOldestUnsyncedTime(1)
                .projectWikiRepositoriesCount(1)
                .projectWikiRepositoriesChecksumTotalCount(1)
                .projectWikiRepositoriesChecksummedCount(1)
                .projectWikiRepositoriesChecksumFailedCount(1)
                .projectWikiRepositoriesSyncedCount(1)
                .projectWikiRepositoriesFailedCount(1)
                .projectWikiRepositoriesRegistryCount(1)
                .projectWikiRepositoriesVerificationTotalCount(1)
                .projectWikiRepositoriesVerifiedCount(1)
                .projectWikiRepositoriesVerificationFailedCount(1)
                .projectWikiRepositoriesOldestUnsyncedTime(1)
                .projectImportExportRelationExportUploadUploadsSyncedInPercentage(
                        "project_import_export_relation_export_upload_uploads_synced_in_percentage")
                .projectImportExportRelationExportUploadUploadsVerifiedInPercentage(
                        "project_import_export_relation_export_upload_uploads_verified_in_percentage")
                .projectRepositoriesSyncedInPercentage("project_repositories_synced_in_percentage")
                .projectRepositoriesVerifiedInPercentage("project_repositories_verified_in_percentage")
                .projectTopicUploadsSyncedInPercentage("project_topic_uploads_synced_in_percentage")
                .projectTopicUploadsVerifiedInPercentage("project_topic_uploads_verified_in_percentage")
                .projectUploadsSyncedInPercentage("project_uploads_synced_in_percentage")
                .projectUploadsVerifiedInPercentage("project_uploads_verified_in_percentage")
                .projectWikiRepositoriesSyncedInPercentage("project_wiki_repositories_synced_in_percentage")
                .projectWikiRepositoriesVerifiedInPercentage("project_wiki_repositories_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusSnippet geoNodeStatusSnippet() {
        return GitLabGeoNodeStatusSnippetBuilder.builder()
                .snippetRepositoriesCount(1)
                .snippetRepositoriesChecksumTotalCount(1)
                .snippetRepositoriesChecksummedCount(1)
                .snippetRepositoriesChecksumFailedCount(1)
                .snippetRepositoriesSyncedCount(1)
                .snippetRepositoriesFailedCount(1)
                .snippetRepositoriesRegistryCount(1)
                .snippetRepositoriesVerificationTotalCount(1)
                .snippetRepositoriesVerifiedCount(1)
                .snippetRepositoriesVerificationFailedCount(1)
                .snippetRepositoriesOldestUnsyncedTime(1)
                .snippetRepositoriesSyncedInPercentage("snippet_repositories_synced_in_percentage")
                .snippetRepositoriesVerifiedInPercentage("snippet_repositories_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusSupply geoNodeStatusSupply() {
        return GitLabGeoNodeStatusSupplyBuilder.builder()
                .supplyChainAttestationsCount(1)
                .supplyChainAttestationsChecksumTotalCount(1)
                .supplyChainAttestationsChecksummedCount(1)
                .supplyChainAttestationsChecksumFailedCount(1)
                .supplyChainAttestationsSyncedCount(1)
                .supplyChainAttestationsFailedCount(1)
                .supplyChainAttestationsRegistryCount(1)
                .supplyChainAttestationsVerificationTotalCount(1)
                .supplyChainAttestationsVerifiedCount(1)
                .supplyChainAttestationsVerificationFailedCount(1)
                .supplyChainAttestationsOldestUnsyncedTime(1)
                .supplyChainAttestationsSyncedInPercentage("supply_chain_attestations_synced_in_percentage")
                .supplyChainAttestationsVerifiedInPercentage("supply_chain_attestations_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusTerraform geoNodeStatusTerraform() {
        return GitLabGeoNodeStatusTerraformBuilder.builder()
                .terraformStateVersionsCount(1)
                .terraformStateVersionsChecksumTotalCount(1)
                .terraformStateVersionsChecksummedCount(1)
                .terraformStateVersionsChecksumFailedCount(1)
                .terraformStateVersionsSyncedCount(1)
                .terraformStateVersionsFailedCount(1)
                .terraformStateVersionsRegistryCount(1)
                .terraformStateVersionsVerificationTotalCount(1)
                .terraformStateVersionsVerifiedCount(1)
                .terraformStateVersionsVerificationFailedCount(1)
                .terraformStateVersionsOldestUnsyncedTime(1)
                .terraformStateVersionsSyncedInPercentage("terraform_state_versions_synced_in_percentage")
                .terraformStateVersionsVerifiedInPercentage("terraform_state_versions_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusUploads geoNodeStatusUploads() {
        return GitLabGeoNodeStatusUploadsBuilder.builder()
                .uploadsCount(1)
                .uploadsChecksumTotalCount(1)
                .uploadsChecksummedCount(1)
                .uploadsChecksumFailedCount(1)
                .uploadsSyncedCount(1)
                .uploadsFailedCount(1)
                .uploadsRegistryCount(1)
                .uploadsVerificationTotalCount(1)
                .uploadsVerifiedCount(1)
                .uploadsVerificationFailedCount(1)
                .uploadsOldestUnsyncedTime(1)
                .uploadsSyncedInPercentage("uploads_synced_in_percentage")
                .uploadsVerifiedInPercentage("uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusUser geoNodeStatusUser() {
        return GitLabGeoNodeStatusUserBuilder.builder()
                .userPermissionExportUploadUploadsCount(1)
                .userPermissionExportUploadUploadsChecksumTotalCount(1)
                .userPermissionExportUploadUploadsChecksummedCount(1)
                .userPermissionExportUploadUploadsChecksumFailedCount(1)
                .userPermissionExportUploadUploadsSyncedCount(1)
                .userPermissionExportUploadUploadsFailedCount(1)
                .userPermissionExportUploadUploadsRegistryCount(1)
                .userPermissionExportUploadUploadsVerificationTotalCount(1)
                .userPermissionExportUploadUploadsVerifiedCount(1)
                .userPermissionExportUploadUploadsVerificationFailedCount(1)
                .userPermissionExportUploadUploadsOldestUnsyncedTime(1)
                .userUploadsCount(1)
                .userUploadsChecksumTotalCount(1)
                .userUploadsChecksummedCount(1)
                .userUploadsChecksumFailedCount(1)
                .userUploadsSyncedCount(1)
                .userUploadsFailedCount(1)
                .userUploadsRegistryCount(1)
                .userUploadsVerificationTotalCount(1)
                .userUploadsVerifiedCount(1)
                .userUploadsVerificationFailedCount(1)
                .userUploadsOldestUnsyncedTime(1)
                .userPermissionExportUploadUploadsSyncedInPercentage(
                        "user_permission_export_upload_uploads_synced_in_percentage")
                .userPermissionExportUploadUploadsVerifiedInPercentage(
                        "user_permission_export_upload_uploads_verified_in_percentage")
                .userUploadsSyncedInPercentage("user_uploads_synced_in_percentage")
                .userUploadsVerifiedInPercentage("user_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGeoNodeStatusVulnerability geoNodeStatusVulnerability() {
        return GitLabGeoNodeStatusVulnerabilityBuilder.builder()
                .vulnerabilityArchiveExportUploadsCount(1)
                .vulnerabilityArchiveExportUploadsChecksumTotalCount(1)
                .vulnerabilityArchiveExportUploadsChecksummedCount(1)
                .vulnerabilityArchiveExportUploadsChecksumFailedCount(1)
                .vulnerabilityArchiveExportUploadsSyncedCount(1)
                .vulnerabilityArchiveExportUploadsFailedCount(1)
                .vulnerabilityArchiveExportUploadsRegistryCount(1)
                .vulnerabilityArchiveExportUploadsVerificationTotalCount(1)
                .vulnerabilityArchiveExportUploadsVerifiedCount(1)
                .vulnerabilityArchiveExportUploadsVerificationFailedCount(1)
                .vulnerabilityArchiveExportUploadsOldestUnsyncedTime(1)
                .vulnerabilityExportPartUploadsCount(1)
                .vulnerabilityExportPartUploadsChecksumTotalCount(1)
                .vulnerabilityExportPartUploadsChecksummedCount(1)
                .vulnerabilityExportPartUploadsChecksumFailedCount(1)
                .vulnerabilityExportPartUploadsSyncedCount(1)
                .vulnerabilityExportPartUploadsFailedCount(1)
                .vulnerabilityExportPartUploadsRegistryCount(1)
                .vulnerabilityExportPartUploadsVerificationTotalCount(1)
                .vulnerabilityExportPartUploadsVerifiedCount(1)
                .vulnerabilityExportPartUploadsVerificationFailedCount(1)
                .vulnerabilityExportPartUploadsOldestUnsyncedTime(1)
                .vulnerabilityExportUploadsCount(1)
                .vulnerabilityExportUploadsChecksumTotalCount(1)
                .vulnerabilityExportUploadsChecksummedCount(1)
                .vulnerabilityExportUploadsChecksumFailedCount(1)
                .vulnerabilityExportUploadsSyncedCount(1)
                .vulnerabilityExportUploadsFailedCount(1)
                .vulnerabilityExportUploadsRegistryCount(1)
                .vulnerabilityExportUploadsVerificationTotalCount(1)
                .vulnerabilityExportUploadsVerifiedCount(1)
                .vulnerabilityExportUploadsVerificationFailedCount(1)
                .vulnerabilityExportUploadsOldestUnsyncedTime(1)
                .vulnerabilityRemediationUploadsCount(1)
                .vulnerabilityRemediationUploadsChecksumTotalCount(1)
                .vulnerabilityRemediationUploadsChecksummedCount(1)
                .vulnerabilityRemediationUploadsChecksumFailedCount(1)
                .vulnerabilityRemediationUploadsSyncedCount(1)
                .vulnerabilityRemediationUploadsFailedCount(1)
                .vulnerabilityRemediationUploadsRegistryCount(1)
                .vulnerabilityRemediationUploadsVerificationTotalCount(1)
                .vulnerabilityRemediationUploadsVerifiedCount(1)
                .vulnerabilityRemediationUploadsVerificationFailedCount(1)
                .vulnerabilityRemediationUploadsOldestUnsyncedTime(1)
                .vulnerabilityArchiveExportUploadsSyncedInPercentage(
                        "vulnerability_archive_export_uploads_synced_in_percentage")
                .vulnerabilityArchiveExportUploadsVerifiedInPercentage(
                        "vulnerability_archive_export_uploads_verified_in_percentage")
                .vulnerabilityExportPartUploadsSyncedInPercentage(
                        "vulnerability_export_part_uploads_synced_in_percentage")
                .vulnerabilityExportPartUploadsVerifiedInPercentage(
                        "vulnerability_export_part_uploads_verified_in_percentage")
                .vulnerabilityExportUploadsSyncedInPercentage("vulnerability_export_uploads_synced_in_percentage")
                .vulnerabilityExportUploadsVerifiedInPercentage("vulnerability_export_uploads_verified_in_percentage")
                .vulnerabilityRemediationUploadsSyncedInPercentage(
                        "vulnerability_remediation_uploads_synced_in_percentage")
                .vulnerabilityRemediationUploadsVerifiedInPercentage(
                        "vulnerability_remediation_uploads_verified_in_percentage")
                .build();
    }

    public static GitLabGranularScope granularScope() {
        return GitLabGranularScopeBuilder.builder()
                .access("personal_projects")
                .permissions(List.of("read_job"))
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitLabGroup group() {
        return GitLabGroupBuilder.builder()
                .id(3_000_000_000L)
                .webUrl("http://gitlab.example.com/groups/diaspora")
                .name("Diaspora")
                .path("path")
                .description("description")
                .visibility(GitLabVisibility.PRIVATE)
                .shareWithGroupLock(true)
                .requireTwoFactorAuthentication(true)
                .twoFactorGracePeriod(1)
                .projectCreationLevel("project_creation_level")
                .autoDevopsEnabled(true)
                .subgroupCreationLevel("subgroup_creation_level")
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDiffPreviewInEmail(true)
                .mentionsDisabled(true)
                .lfsEnabled(true)
                .archived(true)
                .mathRenderingLimitsEnabled(true)
                .lockMathRenderingLimitsEnabled(true)
                .crmEnabled(true)
                .resourceAccessTokenNotifyInherited(true)
                .lockResourceAccessTokenNotifyInherited(true)
                .defaultBranch("default_branch")
                .defaultBranchProtection(1)
                .defaultBranchProtectionDefaults(groupDefaultBranchProtectionDefaults())
                .avatarUrl("avatar_url")
                .requestAccessEnabled(true)
                .fullName("full_name")
                .fullPath("full_path")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .parentId(3_000_000_000L)
                .organizationId(3_000_000_000L)
                .sharedRunnersSetting("shared_runners_setting")
                .maxArtifactsSize(3_000_000_000L)
                .customAttributes(List.of(customAttribute()))
                .statistics(groupStatistics())
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .rootStorageStatistics(namespaceRootStorageStatistics())
                .ldapCn("ldap_cn")
                .ldapAccess(1)
                .ldapGroupLinks(List.of(ldapGroupLink()))
                .samlGroupLinks(List.of(samlGroupLink()))
                .fileTemplateProjectId(3_000_000_000L)
                .wikiAccessLevel("wiki_access_level")
                .repositoryStorage("repository_storage")
                .duoCoreFeaturesEnabled(true)
                .duoFeaturesEnabled(true)
                .lockDuoFeaturesEnabled(true)
                .duoCodeSuggestionsEnabled(true)
                .lockDuoCodeSuggestionsEnabled(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel("lite")
                .duoCodeReviewDecisionsEnabled(true)
                .webBasedCommitSigningEnabled(true)
                .allowPersonalSnippets(true)
                .duoNamespaceAccessRules(List.of(Map.of("key", "value")))
                .builtInProjectTemplatesEnabled(true)
                .lockBuiltInProjectTemplatesEnabled(true)
                .build();
    }

    public static GitLabGroupDefaultBranchProtectionDefaults groupDefaultBranchProtectionDefaults() {
        return GitLabGroupDefaultBranchProtectionDefaultsBuilder.builder()
                .allowedToPush(List.of(groupDefaultBranchProtectionDefaultsAllowedToPush()))
                .allowForcePush(true)
                .allowedToMerge(List.of(groupDefaultBranchProtectionDefaultsAllowedToMerge()))
                .codeOwnerApprovalRequired(true)
                .developerCanInitialPush(true)
                .build();
    }

    public static GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge
            groupDefaultBranchProtectionDefaultsAllowedToMerge() {
        return GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder()
                .accessLevel(GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupDefaultBranchProtectionDefaultsAllowedToPush
            groupDefaultBranchProtectionDefaultsAllowedToPush() {
        return GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder()
                .accessLevel(GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupLabel groupLabel() {
        return GitLabGroupLabelBuilder.builder()
                .id(3_000_000_000L)
                .name("bug")
                .description("Bug reported by user")
                .textColor("#FFFFFF")
                .descriptionHtml("<p>Bug reported by user</p>")
                .color("#FF0000")
                .archived(true)
                .openIssuesCount(1)
                .closedIssuesCount(1)
                .openMergeRequestsCount(1)
                .subscribed(true)
                .build();
    }

    public static GitLabGroupRepositoryStorageMove groupRepositoryStorageMove() {
        return GitLabGroupRepositoryStorageMoveBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state("scheduled")
                .sourceStorageName("default")
                .destinationStorageName("storage1")
                .errorMessage("Failed to move repository")
                .group(basicGroupDetails())
                .build();
    }

    public static GitLabGroupSearchListItem groupSearchListItem() {
        return GitLabGroupSearchListItemBuilder.builder()
                .basename("README")
                .data("---\ntitle: Page\n---")
                .path("project1")
                .filename("README.md")
                .id(3_000_000_000L)
                .ref("main")
                .startline(1)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupStatistics groupStatistics() {
        return GitLabGroupStatisticsBuilder.builder()
                .storageSize(3_000_000_000L)
                .repositorySize(3_000_000_000L)
                .wikiSize(3_000_000_000L)
                .lfsObjectsSize(3_000_000_000L)
                .jobArtifactsSize(3_000_000_000L)
                .pipelineArtifactsSize(3_000_000_000L)
                .packagesSize(3_000_000_000L)
                .snippetsSize(3_000_000_000L)
                .uploadsSize(3_000_000_000L)
                .build();
    }

    public static GitLabIdentity identity() {
        return GitLabIdentityBuilder.builder()
                .provider("provider")
                .externUid("extern_uid")
                .samlProviderId(3_000_000_000L)
                .build();
    }

    public static GitLabIdentityDetail identityDetail() {
        return GitLabIdentityDetailBuilder.builder()
                .externUid("extern_uid")
                .userId(3_000_000_000L)
                .active(true)
                .build();
    }

    public static GitLabInstanceSearchListItem instanceSearchListItem() {
        return GitLabInstanceSearchListItemBuilder.builder()
                .basename("README")
                .data("---\ntitle: Page\n---")
                .path("project1")
                .filename("README.md")
                .id(3_000_000_000L)
                .ref("main")
                .startline(1)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceSearchListItemLinks instanceSearchListItemLinks() {
        return GitLabInstanceSearchListItemLinksBuilder.builder()
                .self("http://example.com/api/v4/projects/1/issues/2")
                .notes("http://example.com/api/v4/projects/1/issues/2/notes")
                .awardEmoji("http://example.com/api/v4/projects/1/issues/2/award_emoji")
                .project("http://example.com/api/v4/projects/1")
                .closedAsDuplicateOf("http://example.com/api/v4/projects/1/issues/75")
                .build();
    }

    public static GitLabIntegration integration() {
        return GitLabIntegrationBuilder.builder()
                .id(3_000_000_000L)
                .title("Jenkins CI")
                .slug("jenkins")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .active(true)
                .commitEvents(true)
                .pushEvents(true)
                .issuesEvents(true)
                .incidentEvents(true)
                .alertEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .deploymentEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .jobEvents(true)
                .commentOnEventEnabled(true)
                .inherited(true)
                .vulnerabilityEvents(true)
                .properties(Map.of("key", "value"))
                .filter(Map.of("key", "value"))
                .build();
    }

    public static GitLabIntegrationBasic integrationBasic() {
        return GitLabIntegrationBasicBuilder.builder()
                .id(3_000_000_000L)
                .title("Jenkins CI")
                .slug("jenkins")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .active(true)
                .commitEvents(true)
                .pushEvents(true)
                .issuesEvents(true)
                .incidentEvents(true)
                .alertEvents(true)
                .confidentialIssuesEvents(true)
                .mergeRequestsEvents(true)
                .tagPushEvents(true)
                .deploymentEvents(true)
                .noteEvents(true)
                .confidentialNoteEvents(true)
                .pipelineEvents(true)
                .wikiPageEvents(true)
                .jobEvents(true)
                .commentOnEventEnabled(true)
                .inherited(true)
                .vulnerabilityEvents(true)
                .build();
    }

    public static GitLabIssuableReferences issuableReferences() {
        return GitLabIssuableReferencesBuilder.builder()
                .shortValue("&6")
                .relative("&6")
                .full("test&6")
                .build();
    }

    public static GitLabIssuableTimeStats issuableTimeStats() {
        return GitLabIssuableTimeStatsBuilder.builder()
                .timeEstimate(1)
                .totalTimeSpent(1)
                .humanTimeEstimate("3h 30m")
                .humanTotalTimeSpent("1h")
                .build();
    }

    public static GitLabIssueBasic issueBasic() {
        return GitLabIssueBasicBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state(GitLabIssueState.OPENED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(userBasic())
                .labels(List.of("bug"))
                .milestone(milestone())
                .assignees(List.of(userBasic()))
                .author(userBasic())
                .type(GitLabIssueBasicType.ISSUE)
                .assignee(userBasic())
                .userNotesCount(1)
                .mergeRequestsCount(1)
                .upvotes(1)
                .downvotes(1)
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .discussionLocked(true)
                .issueType("issue")
                .webUrl("http://example.com/example/example/issues/14")
                .timeStats(issuableTimeStats())
                .taskCompletionStatus(taskCompletionStatus())
                .weight(1)
                .blockingIssuesCount(1)
                .build();
    }

    public static GitLabIteration iteration() {
        return GitLabIterationBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .sequence(1)
                .groupId(3_000_000_000L)
                .title("Iteration I")
                .description("Iteration description")
                .state(GitLabIterationState.N_1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .webUrl("https://gitlab.example.com/groups/gitlab-org/-/iterations/1")
                .build();
    }

    public static GitLabLabelBasic labelBasic() {
        return GitLabLabelBasicBuilder.builder()
                .id(3_000_000_000L)
                .name("bug")
                .description("Bug reported by user")
                .textColor("#FFFFFF")
                .descriptionHtml("<p>Bug reported by user</p>")
                .color("#FF0000")
                .archived(true)
                .build();
    }

    public static GitLabLdapGroupLink ldapGroupLink() {
        return GitLabLdapGroupLinkBuilder.builder()
                .cn("ldap-group-1")
                .groupAccess(GitLabAccessLevel.MINIMAL_ACCESS)
                .provider("ldapmain")
                .filter("id >= 500")
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabLicense license() {
        return GitLabLicenseBuilder.builder()
                .key("gpl-3.0")
                .name("GNU General Public License v3.0")
                .nickname("GNU GPLv3")
                .htmlUrl("http://choosealicense.com/licenses/gpl-3.0")
                .sourceUrl("source_url")
                .popular(true)
                .description("A simple license")
                .conditions(List.of("include-copyright"))
                .permissions(List.of("commercial-use"))
                .limitations(List.of("liability"))
                .content("GNU GENERAL PUBLIC LICENSE")
                .build();
    }

    public static GitLabLicenseBasic licenseBasic() {
        return GitLabLicenseBasicBuilder.builder()
                .key("gpl-3.0")
                .name("GNU General Public License v3.0")
                .nickname("GNU GPLv3")
                .htmlUrl("http://choosealicense.com/licenses/gpl-3.0")
                .sourceUrl("source_url")
                .build();
    }

    public static GitLabList list() {
        return GitLabListBuilder.builder()
                .id(3_000_000_000L)
                .label(labelBasic())
                .position(1)
                .milestone(milestone())
                .iteration(iteration())
                .assignee(userSafe())
                .status(workItemsStatus())
                .maxIssueCount(1)
                .maxIssueWeight(1)
                .limitMetric("issue_count")
                .build();
    }

    public static GitLabMarkdownUploadAdmin markdownUploadAdmin() {
        return GitLabMarkdownUploadAdminBuilder.builder()
                .id(3_000_000_000L)
                .size(3_000_000_000L)
                .filename("image.png")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .uploadedBy(userSafe())
                .build();
    }

    public static GitLabMember member() {
        return GitLabMemberBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .accessLevel(GitLabAccessLevel.MINIMAL_ACCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(userBasic())
                .expiresAt(LocalDate.parse("2026-01-01"))
                .twoFactorEnabled(true)
                .groupSamlIdentity(identity())
                .groupScimIdentity(scimIdentity())
                .email("email")
                .isUsingSeat(true)
                .override(true)
                .membershipState("membership_state")
                .memberRole(memberRole())
                .build();
    }

    public static GitLabMemberRole memberRole() {
        return GitLabMemberRoleBuilder.builder()
                .id(3_000_000_000L)
                .groupId(3_000_000_000L)
                .name("Custom guest")
                .description("Guest user who can also read_code")
                .baseAccessLevel(GitLabMemberRoleBaseAccessLevel.MINIMAL_ACCESS)
                .applySecurityScanProfiles(true)
                .adminMergeRequest(true)
                .archiveProject(true)
                .archiveSubgroup(true)
                .adminAiCatalogItemConsumer(true)
                .createSecurityScanProfiles(true)
                .destroyPackage(true)
                .removeProject(true)
                .deleteSecurityScanProfiles(true)
                .removeGroup(true)
                .dismissVulnerability(true)
                .updateVulnerabilitySeverity(true)
                .updateVulnerabilityStatus(true)
                .manageSecurityPolicyLink(true)
                .adminAiCatalogItem(true)
                .adminComplianceFramework(true)
                .adminCicdVariables(true)
                .manageDeployTokens(true)
                .manageGroupAccessTokens(true)
                .adminGroupMember(true)
                .adminIntegrations(true)
                .manageMergeRequestSettings(true)
                .manageProjectAccessTokens(true)
                .adminProtectedBranch(true)
                .adminProtectedEnvironments(true)
                .adminPushRules(true)
                .adminRunners(true)
                .adminSecurityAttributes(true)
                .adminTerraformState(true)
                .adminVulnerability(true)
                .adminWebHook(true)
                .pullContainerImage(true)
                .pushContainerImage(true)
                .readAgentArtifacts(true)
                .readComplianceDashboard(true)
                .readSecurityScanProfiles(true)
                .readVirtualRegistry(true)
                .updateSecAiWorkflowSettings(true)
                .updateSecurityScanProfiles(true)
                .readAdminCicd(true)
                .readContainerRegistryProtectionRule(true)
                .readCrmContact(true)
                .readDependency(true)
                .readAdminGroups(true)
                .readPackageProtectionRule(true)
                .readAdminProjects(true)
                .readCode(true)
                .readRunners(true)
                .readSecurityAttribute(true)
                .readAdminSubscription(true)
                .readAdminMonitoring(true)
                .readAdminUsers(true)
                .readVulnerability(true)
                .build();
    }

    public static GitLabMergeRequest mergeRequest() {
        return GitLabMergeRequestBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state(GitLabMergeRequestState.OPENED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedBy(userBasic())
                .mergeUser(userBasic())
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(userBasic())
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .titleHtml("title_html")
                .descriptionHtml("description_html")
                .targetBranch("target_branch")
                .sourceBranch("source_branch")
                .userNotesCount(1)
                .upvotes(1)
                .downvotes(1)
                .author(mergeRequestAuthor())
                .assignees(List.of(userBasic()))
                .assignee(userBasic())
                .reviewers(List.of(userBasic()))
                .sourceProjectId(3_000_000_000L)
                .targetProjectId(3_000_000_000L)
                .labels(List.of("label"))
                .draft(true)
                .imported(true)
                .importedFrom("bitbucket")
                .workInProgress(true)
                .milestone(milestone())
                .mergeWhenPipelineSucceeds(true)
                .mergeStatus("unchecked")
                .detailedMergeStatus("mergeable")
                .mergeAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .sha("1234abcd")
                .mergeCommitSha("1234abcd")
                .squashCommitSha("1234abcd")
                .discussionLocked(true)
                .shouldRemoveSourceBranch(true)
                .forceRemoveSourceBranch(true)
                .preparedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowCollaboration(true)
                .allowMaintainerToPush(true)
                .reference("!1")
                .references(issuableReferences())
                .webUrl("https://gitlab.example.com/my-group/my-project/-/merge_requests/1")
                .timeStats(issuableTimeStats())
                .squash(true)
                .squashOnMerge(true)
                .taskCompletionStatus(taskCompletionStatus())
                .hasConflicts(true)
                .blockingDiscussionsResolved(true)
                .approvalsBeforeMerge(1)
                .subscribed(true)
                .changesCount("1")
                .latestBuildStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .latestBuildFinishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .firstDeployedToProductionAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pipeline(ciPipelineBasic())
                .headPipeline(ciPipeline())
                .diffRefs(diffRefs())
                .mergeError("Merge error")
                .rebaseInProgress(true)
                .divergedCommitsCount(1)
                .firstContribution(true)
                .lockVersion(1)
                .user(mergeRequestUser())
                .build();
    }

    public static GitLabMergeRequestApprovalRuleSourceRule mergeRequestApprovalRuleSourceRule() {
        return GitLabMergeRequestApprovalRuleSourceRuleBuilder.builder()
                .approvalsRequired(1)
                .build();
    }

    public static GitLabMergeRequestApprovals mergeRequestApprovals() {
        return GitLabMergeRequestApprovalsBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state("closed")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeStatus("can_be_merged")
                .approved(true)
                .approvalsRequired(1)
                .approvalsLeft(1)
                .requirePasswordToApprove(true)
                .approvedBy(List.of(approvals()))
                .suggestedApprovers(List.of(userBasic()))
                .approvers(List.of(Map.of("key", "value")))
                .approverGroups(List.of(Map.of("key", "value")))
                .userHasApproved(true)
                .userCanApprove(true)
                .approvalRulesLeft(List.of(approvalRuleShort()))
                .hasApprovalRules(true)
                .mergeRequestApproversAvailable(true)
                .multipleApprovalRulesAvailable(true)
                .invalidApproversRules(List.of(approvalRuleShort()))
                .build();
    }

    public static GitLabMergeRequestAuthor mergeRequestAuthor() {
        return GitLabMergeRequestAuthorBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .bot(true)
                .build();
    }

    public static GitLabMergeRequestBasic mergeRequestBasic() {
        return GitLabMergeRequestBasicBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state(GitLabMergeRequestState.OPENED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedBy(userBasic())
                .mergeUser(userBasic())
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(userBasic())
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .titleHtml("title_html")
                .descriptionHtml("description_html")
                .targetBranch("target_branch")
                .sourceBranch("source_branch")
                .userNotesCount(1)
                .upvotes(1)
                .downvotes(1)
                .author(mergeRequestAuthor())
                .assignees(List.of(userBasic()))
                .assignee(userBasic())
                .reviewers(List.of(userBasic()))
                .sourceProjectId(3_000_000_000L)
                .targetProjectId(3_000_000_000L)
                .labels(List.of("label"))
                .draft(true)
                .imported(true)
                .importedFrom("bitbucket")
                .workInProgress(true)
                .milestone(milestone())
                .mergeWhenPipelineSucceeds(true)
                .mergeStatus("unchecked")
                .detailedMergeStatus("mergeable")
                .mergeAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .sha("1234abcd")
                .mergeCommitSha("1234abcd")
                .squashCommitSha("1234abcd")
                .discussionLocked(true)
                .shouldRemoveSourceBranch(true)
                .forceRemoveSourceBranch(true)
                .preparedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowCollaboration(true)
                .allowMaintainerToPush(true)
                .reference("!1")
                .references(issuableReferences())
                .webUrl("https://gitlab.example.com/my-group/my-project/-/merge_requests/1")
                .timeStats(issuableTimeStats())
                .squash(true)
                .squashOnMerge(true)
                .taskCompletionStatus(taskCompletionStatus())
                .hasConflicts(true)
                .blockingDiscussionsResolved(true)
                .approvalsBeforeMerge(1)
                .build();
    }

    public static GitLabMergeRequestUser mergeRequestUser() {
        return GitLabMergeRequestUserBuilder.builder().canMerge(true).build();
    }

    public static GitLabMilestone milestone() {
        return GitLabMilestoneBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .title("title")
                .description("description")
                .state(GitLabMilestoneState.ACTIVE)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .startDate(LocalDate.parse("2026-01-01"))
                .expired(true)
                .webUrl("web_url")
                .build();
    }

    public static GitLabMilestoneWithStats milestoneWithStats() {
        return GitLabMilestoneWithStatsBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .title("title")
                .description("description")
                .state(GitLabMilestoneState.ACTIVE)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .startDate(LocalDate.parse("2026-01-01"))
                .expired(true)
                .webUrl("web_url")
                .issueStats(milestoneWithStatsIssueStats())
                .build();
    }

    public static GitLabMilestoneWithStatsIssueStats milestoneWithStatsIssueStats() {
        return GitLabMilestoneWithStatsIssueStatsBuilder.builder()
                .total(1)
                .closed(1)
                .build();
    }

    public static GitLabNamespaceBasic namespaceBasic() {
        return GitLabNamespaceBasicBuilder.builder()
                .id(3_000_000_000L)
                .name("project")
                .path("my_project")
                .kind("project")
                .fullPath("group/my_project")
                .parentId(3_000_000_000L)
                .avatarUrl("https://example.com/avatar/12345")
                .webUrl("https://example.com/group/my_project")
                .build();
    }

    public static GitLabNamespaceRootStorageStatistics namespaceRootStorageStatistics() {
        return GitLabNamespaceRootStorageStatisticsBuilder.builder()
                .buildArtifactsSize(3_000_000_000L)
                .containerRegistrySize(3_000_000_000L)
                .containerRegistrySizeIsEstimated(true)
                .dependencyProxySize(3_000_000_000L)
                .lfsObjectsSize(3_000_000_000L)
                .packagesSize(3_000_000_000L)
                .pipelineArtifactsSize(3_000_000_000L)
                .repositorySize(3_000_000_000L)
                .snippetsSize(3_000_000_000L)
                .storageSize(3_000_000_000L)
                .uploadsSize(3_000_000_000L)
                .wikiSize(3_000_000_000L)
                .build();
    }

    public static GitLabNamespaceTransferStatus namespaceTransferStatus() {
        return GitLabNamespaceTransferStatusBuilder.builder()
                .status(GitLabNamespaceTransferStatusStatus.SCHEDULED)
                .scheduledAt(Instant.parse("2026-01-01T00:00:00Z"))
                .error("Project with same name or path in target namespace already exists")
                .build();
    }

    public static GitLabNote note() {
        return GitLabNoteBuilder.builder()
                .id(3_000_000_000L)
                .type("DiscussionNote")
                .body("Note body.")
                .author(userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .system(true)
                .noteableId(3_000_000_000L)
                .noteableType("Issue")
                .projectId(3_000_000_000L)
                .commitId("7b09ce7e6f80347baf0316c8c94cdba9a0a7e91d")
                .position(Map.of("key", "value"))
                .resolvable(true)
                .resolved(true)
                .resolvedBy(userBasic())
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .suggestions(List.of(suggestion()))
                .confidential(true)
                .internal(true)
                .imported(true)
                .importedFrom("github")
                .noteableIid(3_000_000_000L)
                .commandsChanges(Map.of("key", "value"))
                .build();
    }

    public static GitLabNugetDependency nugetDependency() {
        return GitLabNugetDependencyBuilder.builder()
                .atId("http://gitlab.com/Sandbox.App/1.0.0.json#dependency")
                .atType("PackageDependency")
                .id("Dependency")
                .range("2.0.0")
                .build();
    }

    public static GitLabNugetDependencyGroup nugetDependencyGroup() {
        return GitLabNugetDependencyGroupBuilder.builder()
                .atId("http://gitlab.com/Sandbox.App/1.0.0.json#dependencygroup")
                .atType("PackageDependencyGroup")
                .targetFramework("fwk test")
                .dependencies(List.of(nugetDependency()))
                .build();
    }

    public static GitLabNugetPackageMetadata nugetPackageMetadata() {
        return GitLabNugetPackageMetadataBuilder.builder()
                .atId("https://gitlab.example.com/api/v4/projects/1/packages/nuget/metadata/MyNuGetPkg/1.3.0.17.json")
                .packageContent(
                        "https://gitlab.example.com/api/v4/projects/1/packages/nuget/download/MyNuGetPkg/1.3.0.17/helloworld.1.3.0.17.nupkg")
                .catalogEntry(nugetPackageMetadataCatalogEntry())
                .build();
    }

    public static GitLabNugetPackageMetadataCatalogEntry nugetPackageMetadataCatalogEntry() {
        return GitLabNugetPackageMetadataCatalogEntryBuilder.builder()
                .atId("https://gitlab.example.com/api/v4/projects/1/packages/nuget/metadata/MyNuGetPkg/1.3.0.17.json")
                .dependencyGroups(List.of(nugetDependencyGroup()))
                .id("MyNuGetPkg")
                .version("1.3.0.17")
                .tags("tag#1 tag#2")
                .packageContent(
                        "https://gitlab.example.com/api/v4/projects/1/packages/nuget/download/MyNuGetPkg/1.3.0.17/helloworld.1.3.0.17.nupkg")
                .authors("Authors")
                .description("Description")
                .summary("Description")
                .projectUrl("http://sandbox.com/project")
                .licenseUrl("http://sandbox.com/license")
                .iconUrl("http://sandbox.com/icon")
                .published(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabNugetPackagesMetadata nugetPackagesMetadata() {
        return GitLabNugetPackagesMetadataBuilder.builder()
                .count(1)
                .items(List.of(nugetPackagesMetadataItem()))
                .build();
    }

    public static GitLabNugetPackagesMetadataItem nugetPackagesMetadataItem() {
        return GitLabNugetPackagesMetadataItemBuilder.builder()
                .atId("https://gitlab.example.com/api/v4/projects/1/packages/nuget/metadata/MyNuGetPkg/1.3.0.17.json")
                .lower("1.3.0.17")
                .upper("1.3.0.17")
                .count(1)
                .items(List.of(nugetPackageMetadata()))
                .build();
    }

    public static GitLabNugetSearchResult nugetSearchResult() {
        return GitLabNugetSearchResultBuilder.builder()
                .atType("Package")
                .id("MyNuGetPkg")
                .title("MyNuGetPkg")
                .totalDownloads(1)
                .verified(true)
                .version("1.3.0.17")
                .versions(List.of(nugetSearchResultVersion()))
                .tags("tag#1 tag#2")
                .authors("Authors")
                .description("Description")
                .summary("Description")
                .projectUrl("http://sandbox.com/project")
                .licenseUrl("http://sandbox.com/license")
                .iconUrl("http://sandbox.com/icon")
                .build();
    }

    public static GitLabNugetSearchResultVersion nugetSearchResultVersion() {
        return GitLabNugetSearchResultVersionBuilder.builder()
                .atId("https://gitlab.example.com/api/v4/projects/1/packages/nuget/metadata/MyNuGetPkg/1.3.0.17.json")
                .version("1.3.0.17")
                .downloads(1)
                .build();
    }

    public static GitLabNugetSearchResults nugetSearchResults() {
        return GitLabNugetSearchResultsBuilder.builder()
                .totalHits(1)
                .data(List.of(nugetSearchResult()))
                .build();
    }

    public static GitLabNugetServiceIndex nugetServiceIndex() {
        return GitLabNugetServiceIndexBuilder.builder()
                .version("1.3.0.17")
                .resources(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitLabPackage packageValue() {
        return GitLabPackageBuilder.builder()
                .id(3_000_000_000L)
                .name("@foo/bar")
                .conanPackageName("conan_package_name")
                .version("1.0.3")
                .packageType(GitLabPackageType.MAVEN)
                .status("default")
                .links(packageLinks())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastDownloadedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creatorId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .projectPath("gitlab/foo/bar")
                .tags(List.of(packageTag()))
                .pipeline(packagePipeline())
                .pipelines(List.of(packagePipeline()))
                .versions(List.of(packageVersion()))
                .build();
    }

    public static GitLabPackageDebianDistribution packageDebianDistribution() {
        return GitLabPackageDebianDistributionBuilder.builder()
                .id(3_000_000_000L)
                .codename("sid")
                .suite("unstable")
                .origin("Grep")
                .label("grep.be")
                .version("12")
                .description("My description")
                .validTimeDurationSeconds(1)
                .components(List.of("main"))
                .architectures(List.of("amd64"))
                .build();
    }

    public static GitLabPackageLinks packageLinks() {
        return GitLabPackageLinksBuilder.builder()
                .webPath("web_path")
                .deleteApiPath("delete_api_path")
                .build();
    }

    public static GitLabPackagePipeline packagePipeline() {
        return GitLabPackagePipelineBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .sha("0ec9e58fdfca6cdd6652c083c9edb53abc0bad52")
                .ref("feature-branch")
                .status(GitLabPipelineStatus.CREATED)
                .source("push")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("https://gitlab.example.com/gitlab-org/gitlab-foss/-/pipelines/61")
                .user(userBasic())
                .build();
    }

    public static GitLabPackageTag packageTag() {
        return GitLabPackageTagBuilder.builder()
                .id(3_000_000_000L)
                .packageId(3_000_000_000L)
                .name("name")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .build();
    }

    public static GitLabPackageVersion packageVersion() {
        return GitLabPackageVersionBuilder.builder()
                .id(3_000_000_000L)
                .version("version")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tags(List.of(packageVersionTag()))
                .pipeline(packagePipeline())
                .build();
    }

    public static GitLabPackageVersionTag packageVersionTag() {
        return GitLabPackageVersionTagBuilder.builder()
                .id(3_000_000_000L)
                .packageId(3_000_000_000L)
                .name("name")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .build();
    }

    public static GitLabPersonalAccessToken personalAccessToken() {
        return GitLabPersonalAccessTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("John Doe")
                .revoked(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("Token to manage api")
                .scopes(List.of("api"))
                .userId(3_000_000_000L)
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedIps(List.of("127.0.0.1"))
                .granularScopes(List.of(granularScope()))
                .active(true)
                .granular(true)
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabPersonalAccessTokenWithToken personalAccessTokenWithToken() {
        return GitLabPersonalAccessTokenWithTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("John Doe")
                .revoked(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("Token to manage api")
                .scopes(List.of("api"))
                .userId(3_000_000_000L)
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedIps(List.of("127.0.0.1"))
                .granularScopes(List.of(granularScope()))
                .active(true)
                .granular(true)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .token("glpat-<example-token>")
                .build();
    }

    public static GitLabPlatformKubernetes platformKubernetes() {
        return GitLabPlatformKubernetesBuilder.builder()
                .apiUrl("api_url")
                .namespace("namespace")
                .authorizationType("authorization_type")
                .caCert("ca_cert")
                .build();
    }

    public static GitLabProject project() {
        return GitLabProjectBuilder.builder()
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
                .license(licenseBasic())
                .avatarUrl("http://example.com/uploads/project/avatar/3/uploads/avatar.png")
                .starCount(1)
                .lastActivityAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitLabVisibility.PRIVATE)
                .namespace(namespaceBasic())
                .customAttributes(List.of(customAttribute()))
                .repositoryStorage("default")
                .forkedFromProject(basicProjectDetails())
                .containerRegistryImagePrefix("registry.gitlab.example.com/gitlab/gitlab-client")
                .links(projectLinks())
                .markedForDeletionAt(LocalDate.parse("2026-01-01"))
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .packagesEnabled(true)
                .emptyRepo(true)
                .archived(true)
                .owner(userBasic())
                .resolveOutdatedDiffDiscussions(true)
                .containerExpirationPolicy(containerExpirationPolicy())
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
                .statistics(projectStatistics())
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
                .build();
    }

    public static GitLabProjectEntity projectEntity() {
        return GitLabProjectEntityBuilder.builder()
                .id(3_000_000_000L)
                .name("GitLab")
                .fullPath("gitlab-org/gitlab")
                .fullName("GitLab Org / GitLab")
                .refsUrl("refs_url")
                .forked(true)
                .build();
    }

    public static GitLabProjectIdentity projectIdentity() {
        return GitLabProjectIdentityBuilder.builder()
                .id(3_000_000_000L)
                .description("desc")
                .name("project1")
                .nameWithNamespace("John Doe / project1")
                .path("project1")
                .pathWithNamespace("namespace1/project1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectImportEntity projectImportEntity() {
        return GitLabProjectImportEntityBuilder.builder()
                .id(3_000_000_000L)
                .name("GitLab")
                .fullPath("gitlab-org/gitlab")
                .fullName("GitLab Org / GitLab")
                .refsUrl("refs_url")
                .forked(true)
                .importSource("source/source-repo")
                .importStatus(GitLabProjectImportEntityImportStatus.SCHEDULED)
                .humanImportStatusName("canceled")
                .providerLink("/source/source-repo")
                .importError("import_error")
                .importWarning("import_warning")
                .relationType("relation_type")
                .build();
    }

    public static GitLabProjectImportFailedRelation projectImportFailedRelation() {
        return GitLabProjectImportFailedRelationBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .exceptionClass("StandardError")
                .source("ImportRepositoryWorker")
                .exceptionMessage("exception_message")
                .relationName("issues")
                .lineNumber(1)
                .build();
    }

    public static GitLabProjectImportStatus projectImportStatus() {
        return GitLabProjectImportStatusBuilder.builder()
                .id(3_000_000_000L)
                .description("desc")
                .name("project1")
                .nameWithNamespace("John Doe / project1")
                .path("project1")
                .pathWithNamespace("namespace1/project1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .importStatus("scheduled")
                .importType("gitlab_project")
                .correlationId("dfcf583058ed4508e4c7c617bd7f0edd")
                .failedRelations(List.of(projectImportFailedRelation()))
                .importError("Error message")
                .stats(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectLinks projectLinks() {
        return GitLabProjectLinksBuilder.builder()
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

    public static GitLabProjectRepositoryStorageMove projectRepositoryStorageMove() {
        return GitLabProjectRepositoryStorageMoveBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state("scheduled")
                .sourceStorageName("default")
                .destinationStorageName("storage1")
                .errorMessage("Failed to move repository")
                .project(projectIdentity())
                .build();
    }

    public static GitLabProjectStatistics projectStatistics() {
        return GitLabProjectStatisticsBuilder.builder()
                .commitCount(1)
                .storageSize(3_000_000_000L)
                .repositorySize(3_000_000_000L)
                .wikiSize(3_000_000_000L)
                .lfsObjectsSize(3_000_000_000L)
                .jobArtifactsSize(3_000_000_000L)
                .pipelineArtifactsSize(3_000_000_000L)
                .packagesSize(3_000_000_000L)
                .snippetsSize(3_000_000_000L)
                .uploadsSize(3_000_000_000L)
                .containerRegistrySize(3_000_000_000L)
                .build();
    }

    public static GitLabProtectedBranch protectedBranch() {
        return GitLabProtectedBranchBuilder.builder()
                .id(3_000_000_000L)
                .name("main")
                .pushAccessLevels(List.of(protectedRefAccess()))
                .mergeAccessLevels(List.of(protectedRefAccess()))
                .allowForcePush(true)
                .unprotectAccessLevels(List.of(protectedRefAccess()))
                .codeOwnerApprovalRequired(true)
                .inherited(true)
                .build();
    }

    public static GitLabProtectedEnvironment protectedEnvironment() {
        return GitLabProtectedEnvironmentBuilder.builder()
                .name("production")
                .deployAccessLevels(List.of(protectedEnvironmentsDeployAccessLevel()))
                .requiredApprovalCount(1)
                .approvalRules(List.of(protectedEnvironmentsApprovalRule()))
                .build();
    }

    public static GitLabProtectedEnvironmentsApprovalRule protectedEnvironmentsApprovalRule() {
        return GitLabProtectedEnvironmentsApprovalRuleBuilder.builder()
                .id(3_000_000_000L)
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .accessLevel(1)
                .accessLevelDescription("access_level_description")
                .requiredApprovals(1)
                .groupInheritanceType(1)
                .build();
    }

    public static GitLabProtectedEnvironmentsDeployAccessLevel protectedEnvironmentsDeployAccessLevel() {
        return GitLabProtectedEnvironmentsDeployAccessLevelBuilder.builder()
                .id(3_000_000_000L)
                .accessLevel(1)
                .accessLevelDescription("Maintainers")
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .groupInheritanceType(1)
                .build();
    }

    public static GitLabProtectedRefAccess protectedRefAccess() {
        return GitLabProtectedRefAccessBuilder.builder()
                .id(3_000_000_000L)
                .accessLevel(GitLabProtectedRefAccessLevel.NO_ACCESS)
                .accessLevelDescription("Maintainers")
                .deployKeyId(3_000_000_000L)
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .memberRoleId(3_000_000_000L)
                .memberRoleName("Lead Developer")
                .build();
    }

    public static GitLabProviderGcp providerGcp() {
        return GitLabProviderGcpBuilder.builder()
                .clusterId(3_000_000_000L)
                .statusName("status_name")
                .gcpProjectId("gcp_project_id")
                .zone("zone")
                .machineType("machine_type")
                .numNodes(1)
                .endpoint("endpoint")
                .build();
    }

    public static GitLabRelatedEpicLink relatedEpicLink() {
        return GitLabRelatedEpicLinkBuilder.builder()
                .id(3_000_000_000L)
                .sourceEpic(epic())
                .targetEpic(epic())
                .linkType("relates_to")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabRelease release() {
        return GitLabReleaseBuilder.builder()
                .name("Release v1.0")
                .tagName("v1.0")
                .description("Finally released v1.0")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .releasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .upcomingRelease(true)
                .descriptionHtml("description_html")
                .author(userBasic())
                .commit(commit())
                .milestones(List.of(milestoneWithStats()))
                .commitPath("/root/app/commit/588440f66559714280628a4f9799f0c4eb880a4a")
                .tagPath("/root/app/-/tags/v1.0")
                .assets(releaseAssets())
                .evidences(List.of(releaseEvidence()))
                .links(releaseLinks())
                .warnings(List.of("No evidence was collected for this release."))
                .build();
    }

    public static GitLabReleaseAssets releaseAssets() {
        return GitLabReleaseAssetsBuilder.builder()
                .count(1)
                .sources(List.of(releaseSource()))
                .links(List.of(releaseLink()))
                .build();
    }

    public static GitLabReleaseEvidence releaseEvidence() {
        return GitLabReleaseEvidenceBuilder.builder()
                .sha("760d6cdfb0879c3ffedec13af470e0f71cf52c6cde4d")
                .filepath("https://gitlab.example.com/root/app/-/releases/v1.0/evidence.json")
                .collectedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabReleaseLink releaseLink() {
        return GitLabReleaseLinkBuilder.builder()
                .id(3_000_000_000L)
                .name("app-v1.0.dmg")
                .url("https://gitlab.example.com/root/app/-/jobs/688/artifacts/raw/bin/app-v1.0.dmg")
                .directAssetUrl("https://gitlab.example.com/root/app/-/releases/v1.0/downloads/app-v1.0.dmg")
                .linkType(GitLabReleaseLinkType.OTHER)
                .build();
    }

    public static GitLabReleaseLinks releaseLinks() {
        return GitLabReleaseLinksBuilder.builder()
                .closedIssuesUrl("closed_issues_url")
                .closedMergeRequestsUrl("closed_merge_requests_url")
                .editUrl("edit_url")
                .mergedMergeRequestsUrl("merged_merge_requests_url")
                .openedIssuesUrl("opened_issues_url")
                .openedMergeRequestsUrl("opened_merge_requests_url")
                .self("self")
                .build();
    }

    public static GitLabReleaseSource releaseSource() {
        return GitLabReleaseSourceBuilder.builder()
                .format("zip")
                .url("https://gitlab.example.com/root/app/-/archive/v1.0/app-v1.0.zip")
                .build();
    }

    public static GitLabResourceAccessToken resourceAccessToken() {
        return GitLabResourceAccessTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("John Doe")
                .revoked(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("Token to manage api")
                .scopes(List.of("api"))
                .userId(3_000_000_000L)
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedIps(List.of("127.0.0.1"))
                .granularScopes(List.of(granularScope()))
                .active(true)
                .granular(true)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .accessLevel(GitLabAccessLevel.GUEST)
                .role("Maintainer")
                .resourceType(GitLabResourceAccessTokenResourceType.PROJECT)
                .resourceId(3_000_000_000L)
                .build();
    }

    public static GitLabResourceLabelEvent resourceLabelEvent() {
        return GitLabResourceLabelEventBuilder.builder()
                .id(3_000_000_000L)
                .user(userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resourceType("Issue")
                .resourceId(3_000_000_000L)
                .label(labelBasic())
                .action("add")
                .build();
    }

    public static GitLabSamlGroupLink samlGroupLink() {
        return GitLabSamlGroupLinkBuilder.builder()
                .name("saml-group-1")
                .accessLevel(GitLabAccessLevel.MINIMAL_ACCESS)
                .memberRoleId(3_000_000_000L)
                .provider("saml")
                .build();
    }

    public static GitLabScimIdentity scimIdentity() {
        return GitLabScimIdentityBuilder.builder()
                .externUid("extern_uid")
                .groupId(3_000_000_000L)
                .active(true)
                .build();
    }

    public static GitLabSnippet snippet() {
        return GitLabSnippetBuilder.builder()
                .id(3_000_000_000L)
                .title("test")
                .description("Ruby test snippet")
                .visibility(GitLabVisibility.PRIVATE)
                .author(userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .webUrl("http://example.com/example/example/snippets/1")
                .rawUrl("http://example.com/example/example/snippets/1/raw")
                .sshUrlToRepo("ssh://user@gitlab.example.com/snippets/65.git")
                .httpUrlToRepo("https://gitlab.example.com/snippets/65.git")
                .fileName("add.rb")
                .files(List.of(Map.of("key", "value")))
                .imported(true)
                .importedFrom("none")
                .repositoryStorage("default")
                .build();
    }

    public static GitLabSnippetRepositoryStorageMove snippetRepositoryStorageMove() {
        return GitLabSnippetRepositoryStorageMoveBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state("scheduled")
                .sourceStorageName("default")
                .destinationStorageName("storage1")
                .errorMessage("Failed to move repository")
                .snippet(basicSnippet())
                .build();
    }

    public static GitLabSshKey sshKey() {
        return GitLabSshKeyBuilder.builder()
                .id(3_000_000_000L)
                .title("Sample key 25")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .key(
                        "ssh-rsa AAAAB3NzaC1yc2EAAAABJQAAAIEAiPWx6WM4lhHNedGfBpPJNPpZ7yKu+dnn1SJejgt1256k6Yjz\\\n      GGphH2TUxwKzxcKDKKezwkpfnxPkSMkuEspGRt/aZZ9wa++Oi7Qkr8prgHc4soW6NUlfDzpvZK2H5E7eQaSeP3SAwGmQKUFHCdd\\\n      NaP0L+hM7zhFNzjFvpaMgJw0=")
                .usageType("auth")
                .build();
    }

    public static GitLabSshKeyWithUser sshKeyWithUser() {
        return GitLabSshKeyWithUserBuilder.builder()
                .id(3_000_000_000L)
                .title("Sample key 25")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .key(
                        "ssh-rsa AAAAB3NzaC1yc2EAAAABJQAAAIEAiPWx6WM4lhHNedGfBpPJNPpZ7yKu+dnn1SJejgt1256k6Yjz\\\n      GGphH2TUxwKzxcKDKKezwkpfnxPkSMkuEspGRt/aZZ9wa++Oi7Qkr8prgHc4soW6NUlfDzpvZK2H5E7eQaSeP3SAwGmQKUFHCdd\\\n      NaP0L+hM7zhFNzjFvpaMgJw0=")
                .usageType("auth")
                .user(userPublic())
                .build();
    }

    public static GitLabStorageShardEntity storageShardEntity() {
        return GitLabStorageShardEntityBuilder.builder().name("name").build();
    }

    public static GitLabSuggestion suggestion() {
        return GitLabSuggestionBuilder.builder()
                .id(3_000_000_000L)
                .fromLine(1)
                .toLine(1)
                .appliable(true)
                .applied(true)
                .fromContent("Original content\n")
                .toContent("New content\n")
                .build();
    }

    public static GitLabTaskCompletionStatus taskCompletionStatus() {
        return GitLabTaskCompletionStatusBuilder.builder()
                .count(1)
                .completedCount(1)
                .build();
    }

    public static GitLabTemplate template() {
        return GitLabTemplateBuilder.builder()
                .name("Ruby")
                .content("# Ruby gitignore template")
                .build();
    }

    public static GitLabTemplateList templateList() {
        return GitLabTemplateListBuilder.builder()
                .key("mit")
                .name("MIT License")
                .build();
    }

    public static GitLabTodo todo() {
        return GitLabTodoBuilder.builder()
                .id(3_000_000_000L)
                .project(projectIdentity())
                .group(namespaceBasic())
                .author(userBasic())
                .actionName("assigned")
                .targetType("Issue")
                .target(Map.of("key", "value"))
                .targetUrl("http://example.com/foo/bar/-/issues/1")
                .body("Task description")
                .state("pending")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUser user() {
        return GitLabUserBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .bio("bio")
                .location("location")
                .linkedin("linkedin")
                .twitter("twitter")
                .discord("discord")
                .websiteUrl("website_url")
                .github("github")
                .jobTitle("job_title")
                .pronouns("pronouns")
                .organization("organization")
                .bot(true)
                .workInformation("work_information")
                .followers(1)
                .following(1)
                .isFollowed(true)
                .localTime("local_time")
                .build();
    }

    public static GitLabUserAgentDetail userAgentDetail() {
        return GitLabUserAgentDetailBuilder.builder()
                .userAgent("AppleWebKit/537.36")
                .ipAddress("127.0.0.1")
                .akismetSubmitted(true)
                .build();
    }

    public static GitLabUserBasic userBasic() {
        return GitLabUserBasicBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .build();
    }

    public static GitLabUserPublic userPublic() {
        return GitLabUserPublicBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .bio("bio")
                .location("location")
                .linkedin("linkedin")
                .twitter("twitter")
                .discord("discord")
                .websiteUrl("website_url")
                .github("github")
                .jobTitle("job_title")
                .pronouns("pronouns")
                .organization("organization")
                .bot(true)
                .workInformation("work_information")
                .followers(1)
                .following(1)
                .isFollowed(true)
                .localTime("local_time")
                .lastSignInAt(Instant.parse("2026-01-01T00:00:00Z"))
                .confirmedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityOn(LocalDate.parse("2026-01-01"))
                .email("john@example.com")
                .themeId(3_000_000_000L)
                .colorSchemeId(3_000_000_000L)
                .projectsLimit(1)
                .currentSignInAt(Instant.parse("2026-01-01T00:00:00Z"))
                .identities(List.of(identity()))
                .canCreateGroup(true)
                .canCreateProject(true)
                .twoFactorEnabled(true)
                .external(true)
                .privateProfile(true)
                .commitEmail("commit_email")
                .preferredLanguage("en")
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .scimIdentities(List.of(scimIdentity()))
                .build();
    }

    public static GitLabUserSafe userSafe() {
        return GitLabUserSafeBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .build();
    }

    public static GitLabVulnerability vulnerability() {
        return GitLabVulnerabilityBuilder.builder()
                .id(3_000_000_000L)
                .title("title")
                .description("description")
                .state("state")
                .severity("severity")
                .reportType("report_type")
                .project(projectIdentity())
                .finding(Map.of("key", "value"))
                .resolvedOnDefaultBranch(true)
                .projectDefaultBranch("project_default_branch")
                .authorId(3_000_000_000L)
                .resolvedById(3_000_000_000L)
                .dismissedById(3_000_000_000L)
                .confirmedById(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .confirmedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastEditedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startDate(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedById(3_000_000_000L)
                .lastEditedById(3_000_000_000L)
                .dueDate(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabWebHookLog webHookLog() {
        return GitLabWebHookLogBuilder.builder()
                .id(3_000_000_000L)
                .url("https://example.com")
                .trigger("push_hooks")
                .requestHeaders(Map.of("key", "value"))
                .requestData(Map.of("key", "value"))
                .responseHeaders(Map.of("key", "value"))
                .responseBody("\"{\\\"success\\\":true}\"")
                .executionDuration(1.5)
                .responseStatus("200")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabWikiAttachment wikiAttachment() {
        return GitLabWikiAttachmentBuilder.builder()
                .fileName("dk.png")
                .filePath("uploads/6a061c4cf9f1c28cb22c384b4b8d4e3c/dk.png")
                .branch("main")
                .link(wikiAttachmentLink())
                .build();
    }

    public static GitLabWikiAttachmentLink wikiAttachmentLink() {
        return GitLabWikiAttachmentLinkBuilder.builder()
                .url("uploads/6a061c4cf9f1c28cb22c384b4b8d4e3c/dk.png")
                .markdown("![dk](uploads/6a061c4cf9f1c28cb22c384b4b8d4e3c/dk.png)")
                .build();
    }

    public static GitLabWikiPage wikiPage() {
        return GitLabWikiPageBuilder.builder()
                .format(GitLabWikiFormat.MARKDOWN)
                .slug("deploy")
                .title("deploy")
                .wikiPageMetaId(3_000_000_000L)
                .content("Here is an instruction how to deploy this project.")
                .encoding("UTF-8")
                .frontMatter(Map.of("key", "value"))
                .build();
    }

    public static GitLabWikiPageBasic wikiPageBasic() {
        return GitLabWikiPageBasicBuilder.builder()
                .format(GitLabWikiFormat.MARKDOWN)
                .slug("deploy")
                .title("deploy")
                .wikiPageMetaId(3_000_000_000L)
                .build();
    }

    public static GitLabWorkItem workItem() {
        return GitLabWorkItemBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state("closed")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(userBasic())
                .labels(List.of("bug"))
                .milestone(milestone())
                .assignees(List.of(userBasic()))
                .author(userBasic())
                .type("TASK")
                .assignee(userBasic())
                .userNotesCount(1)
                .mergeRequestsCount(1)
                .upvotes(1)
                .downvotes(1)
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .discussionLocked(true)
                .issueType("issue")
                .webUrl("http://example.com/example/example/issues/14")
                .timeStats(issuableTimeStats())
                .taskCompletionStatus(taskCompletionStatus())
                .weight(1)
                .blockingIssuesCount(1)
                .hasTasks(true)
                .taskStatus("2 of 4 tasks completed")
                .links(instanceSearchListItemLinks())
                .references(issuableReferences())
                .severity(GitLabInstanceSearchListItemSeverity.UNKNOWN)
                .subscribed(true)
                .movedToId(3_000_000_000L)
                .imported(true)
                .importedFrom("github")
                .serviceDeskReplyTo("user@example.com")
                .epicIid(3_000_000_000L)
                .epic(epicBaseEntity())
                .iteration(iteration())
                .healthStatus("health_status")
                .build();
    }

    public static GitLabWorkItemsStatus workItemsStatus() {
        return GitLabWorkItemsStatusBuilder.builder()
                .id(3_000_000_000L)
                .name("To do")
                .iconName(GitLabWorkItemsStatusIconName.STATUS_NEUTRAL)
                .color("#737278")
                .position(1)
                .description("description")
                .category(GitLabWorkItemsStatusCategory.TRIAGE)
                .build();
    }
}
