package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DuoAgentPlatformFlowsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowsBasicCheckpointIsCopied() {
        final GitLabAiDuoWorkflowsBasicCheckpoint fixture =
                DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsBasicCheckpoint();

        assertThat(GitLabAiDuoWorkflowsBasicCheckpointBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowsCheckpointIsCopied() {
        final GitLabAiDuoWorkflowsCheckpoint fixture = DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpoint();

        assertThat(GitLabAiDuoWorkflowsCheckpointBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowsCheckpointWriteIsCopied() {
        final GitLabAiDuoWorkflowsCheckpointWrite fixture =
                DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpointWrite();

        assertThat(GitLabAiDuoWorkflowsCheckpointWriteBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowsEventIsCopied() {
        final GitLabAiDuoWorkflowsEvent fixture = DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsEvent();

        assertThat(GitLabAiDuoWorkflowsEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowsSessionCapsuleIsCopied() {
        final GitLabAiDuoWorkflowsSessionCapsule fixture =
                DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule();

        assertThat(GitLabAiDuoWorkflowsSessionCapsuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowsWorkflowIsCopied() {
        final GitLabAiDuoWorkflowsWorkflow fixture = DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflow();

        assertThat(GitLabAiDuoWorkflowsWorkflowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiDuoWorkflowsWorkflowAgentPrivilegesIsCopied() {
        final GitLabAiDuoWorkflowsWorkflowAgentPrivileges fixture =
                DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflowAgentPrivileges();

        assertThat(GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter();

        assertThat(GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCallListToolsFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsCallListToolsFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCallListToolsFilter();

        assertThat(GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter();

        assertThat(GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCallWsFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsCallWsFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCallWsFilter();

        assertThat(GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext();

        assertThat(GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateAgentWorkflowPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowPayload();

        assertThat(GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload();

        assertThat(GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea();

        assertThat(GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload();

        assertThat(GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateWorkflowAdditionalContextIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowAdditionalContext();

        assertThat(GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateWorkflowPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload();

        assertThat(GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateWorkflowsAuditEventIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent();

        assertThat(GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload();

        assertThat(GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsCreateWorkflowsEventPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload();

        assertThat(GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsDirectAccessPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsDirectAccessPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsDirectAccessPayload();

        assertThat(GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsExecuteWorkflowPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload();

        assertThat(GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsGetWorkflowsCheckpointFilter();

        assertThat(GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter();

        assertThat(GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter();

        assertThat(GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsListWorkflowsCapsulesFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsListWorkflowsCapsulesFilter();

        assertThat(GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsListWorkflowsCheckpointsFilter();

        assertThat(GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsListWorkflowsEventsFilterIsCopied() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsListWorkflowsEventsFilter();

        assertThat(GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsResumeWorkflowPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsResumeWorkflowPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload();

        assertThat(GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsRevokeTokenPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsRevokeTokenPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsRevokeTokenPayload();

        assertThat(GitLabDuoAgentPlatformFlowsRevokeTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsUpdateWorkflowPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsUpdateWorkflowPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload();

        assertThat(GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadIsCopied() {
        final GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowsEventPayload();

        assertThat(GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowCheckpointCreateChannelBlobIsCopied() {
        final GitLabDuoWorkflowCheckpointCreateChannelBlob fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob();

        assertThat(GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowCheckpointCreatePayloadIsCopied() {
        final GitLabDuoWorkflowCheckpointCreatePayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload();

        assertThat(GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteIsCopied() {
        final GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreateCheckpointWrite();

        assertThat(GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoWorkflowCheckpointWritesBatchCreatePayloadIsCopied() {
        final GitLabDuoWorkflowCheckpointWritesBatchCreatePayload fixture =
                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload();

        assertThat(GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
