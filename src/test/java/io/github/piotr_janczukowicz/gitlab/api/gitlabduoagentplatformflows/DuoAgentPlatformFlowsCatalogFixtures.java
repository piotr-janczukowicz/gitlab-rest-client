package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class DuoAgentPlatformFlowsCatalogFixtures {

    private DuoAgentPlatformFlowsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAiDuoWorkflowsBasicCheckpoint aiDuoWorkflowsBasicCheckpoint() {
        return GitLabAiDuoWorkflowsBasicCheckpointBuilder.builder()
                .id(3_000_000_000L)
                .threadTs("thread_ts")
                .parentTs("parent_ts")
                .checkpointNs("checkpoint_ns")
                .build();
    }

    public static GitLabAiDuoWorkflowsCheckpoint aiDuoWorkflowsCheckpoint() {
        return GitLabAiDuoWorkflowsCheckpointBuilder.builder()
                .id(3_000_000_000L)
                .threadTs("thread_ts")
                .parentTs("parent_ts")
                .checkpointNs("checkpoint_ns")
                .checkpoint(Map.of("key", "value"))
                .compressedCheckpoint("compressed_checkpoint")
                .checkpointWrites(List.of(aiDuoWorkflowsCheckpointWrite()))
                .currentThread(1)
                .metadata(Map.of("key", "value"))
                .build();
    }

    public static GitLabAiDuoWorkflowsCheckpointWrite aiDuoWorkflowsCheckpointWrite() {
        return GitLabAiDuoWorkflowsCheckpointWriteBuilder.builder()
                .id(3_000_000_000L)
                .threadTs("thread_ts")
                .task("task")
                .idx(1)
                .channel("channel")
                .writeType("write_type")
                .data("data")
                .build();
    }

    public static GitLabAiDuoWorkflowsEvent aiDuoWorkflowsEvent() {
        return GitLabAiDuoWorkflowsEventBuilder.builder()
                .id(3_000_000_000L)
                .correlationId("correlation_id")
                .eventType("event_type")
                .eventStatus("event_status")
                .message("message")
                .build();
    }

    public static GitLabAiDuoWorkflowsSessionCapsule aiDuoWorkflowsSessionCapsule() {
        return GitLabAiDuoWorkflowsSessionCapsuleBuilder.builder()
                .id(3_000_000_000L)
                .workflowId(3_000_000_000L)
                .threadTs("1f0a3b2c-4d5e-6f70-8192-a3b4c5d6e7f8")
                .size(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expireAt(Instant.parse("2026-01-01T00:00:00Z"))
                .downloadUrl("https://gitlab.example.com/api/v4/ai/duo_workflows/workflows/1/capsules/1/download")
                .build();
    }

    public static GitLabAiDuoWorkflowsWorkflow aiDuoWorkflowsWorkflow() {
        return GitLabAiDuoWorkflowsWorkflowBuilder.builder()
                .id(3_000_000_000L)
                .webUrl("https://gitlab.example.com/group/project/-/automate/agent-sessions/42")
                .projectId(3_000_000_000L)
                .namespaceId(3_000_000_000L)
                .serviceAccountId(3_000_000_000L)
                .agentPrivileges(List.of(3_000_000_000L))
                .agentPrivilegesNames(List.of("agent_privileges_name"))
                .preApprovedAgentPrivileges(List.of(3_000_000_000L))
                .preApprovedAgentPrivilegesNames(List.of("pre_approved_agent_privileges_name"))
                .workflowDefinition("workflow_definition")
                .status("status")
                .summary("summary")
                .title("title")
                .allowAgentToRequestUser(true)
                .image("image")
                .environment("environment")
                .aiCatalogItemVersionId(3_000_000_000L)
                .workload(Map.of("key", "value"))
                .mcpEnabled(true)
                .incrementalCheckpointsEnabled(true)
                .gitlabUrl("gitlab_url")
                .build();
    }

    public static GitLabAiDuoWorkflowsWorkflowAgentPrivileges aiDuoWorkflowsWorkflowAgentPrivileges() {
        return GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder.builder()
                .allPrivileges(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter
            duoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter() {
        return GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder()
                .projectId("project_id")
                .mergeRequestIid(3_000_000_000L)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCallListToolsFilter duoAgentPlatformFlowsCallListToolsFilter() {
        return GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder.builder()
                .workflowDefinition("workflow_definition")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter
            duoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter() {
        return GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder.builder()
                .requestedSchema(GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema.N_1)
                .workspaceAgents(true)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCallWsFilter duoAgentPlatformFlowsCallWsFilter() {
        return GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder()
                .workflowId("workflow_id")
                .environment("environment")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext
            duoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext() {
        return GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder.builder()
                .category("Category")
                .content("Content")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload
            duoAgentPlatformFlowsCreateAgentWorkflowPayload() {
        return GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder.builder()
                .projectId("1")
                .namespaceId("1")
                .aiCatalogItemConsumerId(3_000_000_000L)
                .startWorkflow(true)
                .goal("Fix pipeline for merge request 1 in project 1")
                .workflowDefinition("developer/v1")
                .allowAgentToRequestUser(true)
                .image("registry.gitlab.com/gitlab-org/duo-workflow/custom-image:latest")
                .sourceBranch("main")
                .environment(GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment.IDE)
                .aiCatalogItemVersionId(3_000_000_000L)
                .additionalContext(List.of(duoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext()))
                .issueId(3_000_000_000L)
                .mergeRequestId(3_000_000_000L)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayload
            duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload() {
        return GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder.builder()
                .projectId("project_id")
                .mergeRequestIid(3_000_000_000L)
                .reviewOutput("review_output")
                .workflowId(3_000_000_000L)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea
            duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea() {
        return GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder()
                .name("name")
                .level(GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel.LOW)
                .reason("reason")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload
            duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload() {
        return GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder.builder()
                .projectId("project_id")
                .mergeRequestIid(3_000_000_000L)
                .workflowId(3_000_000_000L)
                .diffSha("0123456789abcdef0123456789abcdef01234567")
                .areas(List.of(duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea()))
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext
            duoAgentPlatformFlowsCreateWorkflowAdditionalContext() {
        return GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder.builder()
                .category("Category")
                .content("Content")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowPayload duoAgentPlatformFlowsCreateWorkflowPayload() {
        return GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder.builder()
                .projectId("1")
                .namespaceId("1")
                .aiCatalogItemConsumerId(3_000_000_000L)
                .startWorkflow(true)
                .goal("Fix pipeline for merge request 1 in project 1")
                .agentPrivileges(List.of(1))
                .preApprovedAgentPrivileges(List.of(3_000_000_000L))
                .workflowDefinition("developer/v1")
                .allowAgentToRequestUser(true)
                .image("registry.gitlab.com/gitlab-org/duo-workflow/custom-image:latest")
                .sourceBranch("main")
                .environment(GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment.IDE)
                .aiCatalogItemVersionId(3_000_000_000L)
                .additionalContext(List.of(duoAgentPlatformFlowsCreateWorkflowAdditionalContext()))
                .issueId(3_000_000_000L)
                .mergeRequestId(3_000_000_000L)
                .source(GitLabDuoAgentPlatformFlowsCreateWorkflowSource.MERGE_REQUEST_CODE_CONFLICT)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent
            duoAgentPlatformFlowsCreateWorkflowsAuditEvent() {
        return GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder.builder()
                .id("id")
                .type("type")
                .source("source")
                .time(Instant.parse("2026-01-01T00:00:00Z"))
                .data(Map.of("key", "value"))
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload
            duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload() {
        return GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder.builder()
                .events(List.of(duoAgentPlatformFlowsCreateWorkflowsAuditEvent()))
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload
            duoAgentPlatformFlowsCreateWorkflowsEventPayload() {
        return GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder.builder()
                .eventType(GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType.PAUSE)
                .message("message")
                .correlationId("123e4567-e89b-12d3-a456-426614174000")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsDirectAccessPayload duoAgentPlatformFlowsDirectAccessPayload() {
        return GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder.builder()
                .workflowDefinition("developer/v1")
                .rootNamespaceId("1")
                .projectId("1")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload duoAgentPlatformFlowsExecuteWorkflowPayload() {
        return GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder()
                .projectId("1")
                .namespaceId("1")
                .rootNamespaceId("1")
                .aiCatalogItemVersionId(3_000_000_000L)
                .clientType("browser")
                .userSelectedModelIdentifier("claude_sonnet_4_5")
                .userSelectedEffort("high")
                .detached(true)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter
            duoAgentPlatformFlowsGetWorkflowsCheckpointFilter() {
        return GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder.builder()
                .acceptCompressed(true)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter
            duoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter() {
        return GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder()
                .threadTs("thread_ts")
                .acceptCompressed(true)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter
            duoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter() {
        return GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder.builder()
                .full(true)
                .thread("thread")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter
            duoAgentPlatformFlowsListWorkflowsCapsulesFilter() {
        return GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder()
                .threadTs("thread_ts")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter
            duoAgentPlatformFlowsListWorkflowsCheckpointsFilter() {
        return GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                .acceptCompressed(true)
                .checkpointNs("checkpoint_ns")
                .channels(List.of("channel"))
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter
            duoAgentPlatformFlowsListWorkflowsEventsFilter() {
        return GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder.builder()
                .eventType(GitLabDuoAgentPlatformFlowsListWorkflowsEventType.MAILBOX_MESSAGE)
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsResumeWorkflowPayload duoAgentPlatformFlowsResumeWorkflowPayload() {
        return GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder.builder()
                .humanApproval(true)
                .humanMessage("Looks good, please proceed")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsRevokeTokenPayload duoAgentPlatformFlowsRevokeTokenPayload() {
        return GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder.builder()
                .token("token")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsUpdateWorkflowPayload duoAgentPlatformFlowsUpdateWorkflowPayload() {
        return GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder.builder()
                .statusEvent("finish")
                .dropReason("token_rejected")
                .build();
    }

    public static GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayload
            duoAgentPlatformFlowsUpdateWorkflowsEventPayload() {
        return GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder.builder()
                .eventStatus(GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus.QUEUED)
                .build();
    }

    public static GitLabDuoWorkflowCheckpointCreateChannelBlob duoWorkflowCheckpointCreateChannelBlob() {
        return GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder()
                .channel("channel")
                .version("version")
                .writeType("write_type")
                .stepAction(GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction.CONVERSATION)
                .data("data")
                .build();
    }

    public static GitLabDuoWorkflowCheckpointCreatePayload duoWorkflowCheckpointCreatePayload() {
        return GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder()
                .threadTs("thread_ts")
                .parentTs("parent_ts")
                .checkpointNs("checkpoint_ns")
                .checkpoint(Map.of("key", "value"))
                .compressedCheckpoint("compressed_checkpoint")
                .metadata(Map.of("key", "value"))
                .modelMetadataJson("model_metadata_json")
                .flowMetadataJson("flow_metadata_json")
                .currentThread(1)
                .channelKeys(List.of("channel_key"))
                .consumedMessageIds(List.of("consumed_message_id"))
                .channelBlobs(List.of(duoWorkflowCheckpointCreateChannelBlob()))
                .build();
    }

    public static GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite
            duoWorkflowCheckpointWritesBatchCreateCheckpointWrite() {
        return GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder.builder()
                .task("task")
                .idx(1)
                .channel("channel")
                .writeType("write_type")
                .data("data")
                .build();
    }

    public static GitLabDuoWorkflowCheckpointWritesBatchCreatePayload duoWorkflowCheckpointWritesBatchCreatePayload() {
        return GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder.builder()
                .threadTs("thread_ts")
                .checkpointWrites(List.of(duoWorkflowCheckpointWritesBatchCreateCheckpointWrite()))
                .build();
    }
}
