package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabDuoAgentPlatformFlowsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabDuoAgentPlatformFlowsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabDuoAgentPlatformFlowsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabDuoAgentPlatformFlowsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createWorkflowsAuditEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/audit_events", GitLabApiStubSupport.noContent());

        run(api -> api.createWorkflowsAuditEvent(
                3_000_000_000L,
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/audit_events");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/audit_events",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/ai/duo_workflows/workflows/3000000000/audit_events", "Content-Type", "application/json");
    }

    @Test
    void createWorkflowsAuditEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/audit_events", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.createWorkflowsAuditEvent(
                3_000_000_000L,
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/audit_events");
    }

    @Test
    void createToolsRiskAssessmentResult_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/tools/risk_assessment/results", GitLabApiStubSupport.noContent());

        run(api -> api.createToolsRiskAssessmentResult(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/tools/risk_assessment/results");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/tools/risk_assessment/results",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures
                                .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/ai/duo_workflows/tools/risk_assessment/results", "Content-Type", "application/json");
    }

    @Test
    void createToolsRiskAssessmentResult_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/tools/risk_assessment/results", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.createToolsRiskAssessmentResult(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/tools/risk_assessment/results");
    }

    @Test
    void createCodeReviewAddComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/code_review/add_comments", GitLabApiStubSupport.noContent());

        run(api -> api.createCodeReviewAddComment(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/code_review/add_comments");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/code_review/add_comments",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/ai/duo_workflows/code_review/add_comments", "Content-Type", "application/json");
    }

    @Test
    void createCodeReviewAddComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/code_review/add_comments", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.createCodeReviewAddComment(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/code_review/add_comments");
    }

    @Test
    void callCodeReviewCustomInstructions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/code_review/custom_instructions", GitLabApiStubSupport.noContent());

        run(api -> api.callCodeReviewCustomInstructions(
                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter.of("project_id", 3_000_000_000L)));

        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/code_review/custom_instructions");
        HTTP.verifyQueryParam(
                GET, "/api/v4/ai/duo_workflows/code_review/custom_instructions", "project_id", "project_id");
        HTTP.verifyQueryParam(
                GET, "/api/v4/ai/duo_workflows/code_review/custom_instructions", "merge_request_iid", "3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/code_review/custom_instructions");
    }

    @Test
    void callCodeReviewCustomInstructions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/code_review/custom_instructions", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.callCodeReviewCustomInstructions(
                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter.of("project_id", 3_000_000_000L));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/code_review/custom_instructions");
    }

    @Test
    void createAgentWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/agent_workflows", GitLabApiStubSupport.noContent());

        run(api -> api.createAgentWorkflow(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/agent_workflows");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/agent_workflows",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowPayload()));
        HTTP.verifyHeader(POST, "/api/v4/ai/duo_workflows/agent_workflows", "Content-Type", "application/json");
    }

    @Test
    void createAgentWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/agent_workflows", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.createAgentWorkflow(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/agent_workflows");
    }

    @Test
    void createAgentWorkflowWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/agent_workflows", GitLabApiStubSupport.noContent());

        run(GitLabDuoAgentPlatformFlowsApi::createAgentWorkflow);

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/agent_workflows");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/duo_workflows/agent_workflows");
    }

    @Test
    void createAgentWorkflowWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/agent_workflows", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = GitLabDuoAgentPlatformFlowsApi::createAgentWorkflow;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/agent_workflows");
    }

    @Test
    void authorizeWorkflowsCapsule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeWorkflowsCapsule(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/authorize");
    }

    @Test
    void authorizeWorkflowsCapsule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.authorizeWorkflowsCapsule(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/authorize");
    }

    @Test
    void listWorkflowsCapsules_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/capsules",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabAiDuoWorkflowsSessionCapsule.class,
                                        "ai-duo-workflows-session-capsule.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/ai/duo_workflows/workflows/3000000000/capsules?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabAiDuoWorkflowsSessionCapsule.class, "ai-duo-workflows-session-capsule.json")
                        + "]"));

        final List<GitLabAiDuoWorkflowsSessionCapsule> items =
                call(api -> api.listWorkflowsCapsules(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule(),
                        DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule());
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules", 2);
    }

    @Test
    void createWorkflowsCapsule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/capsules",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiDuoWorkflowsSessionCapsule.class, "ai-duo-workflows-session-capsule.json")));

        final GitLabAiDuoWorkflowsSessionCapsule result = call(api -> api.createWorkflowsCapsule(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule());
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules");
    }

    @Test
    void createWorkflowsCapsule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDuoAgentPlatformFlowsApi, Object> request = api -> api.createWorkflowsCapsule(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules");
    }

    @Test
    void getWorkflowsCapsulesDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/capsule_id/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getWorkflowsCapsulesDownload(3_000_000_000L, "capsule_id", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/capsule_id/download");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/capsule_id/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/capsule_id/download",
                "Accept",
                "application/x-tar, */*;q=0.1");
    }

    @Test
    void getWorkflowsCapsulesDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/capsules/capsule_id/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getWorkflowsCapsulesDownload(3_000_000_000L, "capsule_id", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void revokeToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/revoke_token", GitLabApiStubSupport.noContent());

        run(api -> api.revokeToken(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsRevokeTokenPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/revoke_token");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/revoke_token",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsRevokeTokenPayload()));
        HTTP.verifyHeader(POST, "/api/v4/ai/duo_workflows/revoke_token", "Content-Type", "application/json");
    }

    @Test
    void revokeToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/revoke_token", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request =
                api -> api.revokeToken(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsRevokeTokenPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/revoke_token");
    }

    @Test
    void getWorkflow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiDuoWorkflowsWorkflow.class, "ai-duo-workflows-workflow.json")));

        final Optional<GitLabAiDuoWorkflowsWorkflow> result = call(api -> api.getWorkflow(3_000_000_000L));

        assertThat(result).contains(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflow());
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000");
    }

    @Test
    void getWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/workflows/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabAiDuoWorkflowsWorkflow> result = call(api -> api.getWorkflow(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000");
    }

    @Test
    void updateWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/api/v4/ai/duo_workflows/workflows/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.updateWorkflow(
                3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload()));

        HTTP.verifyRequested(PATCH, "/api/v4/ai/duo_workflows/workflows/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/ai/duo_workflows/workflows/3000000000",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload()));
        HTTP.verifyHeader(PATCH, "/api/v4/ai/duo_workflows/workflows/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/ai/duo_workflows/workflows/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.updateWorkflow(
                3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/ai/duo_workflows/workflows/3000000000");
    }

    @Test
    void callWorkflowsCatalogItems_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/catalog_items", GitLabApiStubSupport.noContent());

        run(api -> api.callWorkflowsCatalogItems(3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/catalog_items");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/catalog_items", "requested_schema");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/catalog_items", "workspace_agents");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/catalog_items");
    }

    @Test
    void callWorkflowsCatalogItems_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/catalog_items", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.callWorkflowsCatalogItems(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/catalog_items");
    }

    @Test
    void listWorkflowsCheckpoints_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")
                        + "]"));

        final List<GitLabAiDuoWorkflowsCheckpoint> result = call(api -> api.listWorkflowsCheckpoints(3_000_000_000L));

        assertThat(result).containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpoint());
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints", "accept_compressed");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints", "checkpoint_ns");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints", "channels");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints");
    }

    @Test
    void createWorkflowsCheckpoint_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiDuoWorkflowsBasicCheckpoint.class, "ai-duo-workflows-basic-checkpoint.json")));

        final GitLabAiDuoWorkflowsBasicCheckpoint result = call(api -> api.createWorkflowsCheckpoint(
                3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload()));

        assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsBasicCheckpoint());
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints",
                GitLabApiStubSupport.json(DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints", "Content-Type", "application/json");
    }

    @Test
    void createWorkflowsCheckpoint_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDuoAgentPlatformFlowsApi, Object> request = api -> api.createWorkflowsCheckpoint(
                3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints");
    }

    @Test
    void getWorkflowsCheckpointsByThreadTs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")));

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result = call(api -> api.getWorkflowsCheckpointsByThreadTs(
                3_000_000_000L, GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter.of("thread_ts")));

        assertThat(result).contains(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpoint());
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts",
                "thread_ts",
                "thread_ts");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts", "accept_compressed");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts");
    }

    @Test
    void getWorkflowsCheckpointsByThreadTs_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result = call(api -> api.getWorkflowsCheckpointsByThreadTs(
                3_000_000_000L, GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter.of("thread_ts")));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts");
    }

    @Test
    void getWorkflowsCheckpoint_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")));

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result =
                call(api -> api.getWorkflowsCheckpoint(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpoint());
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/3000000000");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/3000000000", "accept_compressed");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/3000000000");
    }

    @Test
    void getWorkflowsCheckpoint_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result =
                call(api -> api.getWorkflowsCheckpoint(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/3000000000");
    }

    @Test
    void checkpointWritesBatchWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoint_writes_batch",
                GitLabApiStubSupport.noContent());

        run(api -> api.checkpointWritesBatchWorkflow(
                3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoint_writes_batch");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoint_writes_batch",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoint_writes_batch",
                "Content-Type",
                "application/json");
    }

    @Test
    void checkpointWritesBatchWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoint_writes_batch",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.checkpointWritesBatchWorkflow(
                3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/checkpoint_writes_batch");
    }

    @Test
    void listWorkflowsEvents_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/events",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabAiDuoWorkflowsEvent.class, "ai-duo-workflows-event.json") + "]"));

        final List<GitLabAiDuoWorkflowsEvent> result = call(api -> api.listWorkflowsEvents(3_000_000_000L));

        assertThat(result).containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsEvent());
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/events");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/events", "event_type");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/events");
    }

    @Test
    void createWorkflowsEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/events",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiDuoWorkflowsEvent.class, "ai-duo-workflows-event.json")));

        final GitLabAiDuoWorkflowsEvent result = call(api -> api.createWorkflowsEvent(
                3_000_000_000L,
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload()));

        assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsEvent());
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/events");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/workflows/3000000000/events",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/ai/duo_workflows/workflows/3000000000/events", "Content-Type", "application/json");
    }

    @Test
    void createWorkflowsEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/events", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDuoAgentPlatformFlowsApi, Object> request = api -> api.createWorkflowsEvent(
                3_000_000_000L,
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/3000000000/events");
    }

    @Test
    void updateWorkflowsEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/ai/duo_workflows/workflows/3000000000/events/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiDuoWorkflowsEvent.class, "ai-duo-workflows-event.json")));

        final GitLabAiDuoWorkflowsEvent result = call(api -> api.updateWorkflowsEvent(
                3_000_000_000L,
                3_000_000_000L,
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowsEventPayload()));

        assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsEvent());
        HTTP.verifyRequested(PUT, "/api/v4/ai/duo_workflows/workflows/3000000000/events/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/ai/duo_workflows/workflows/3000000000/events/3000000000",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowsEventPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/ai/duo_workflows/workflows/3000000000/events/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWorkflowsEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/ai/duo_workflows/workflows/3000000000/events/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDuoAgentPlatformFlowsApi, Object> request = api -> api.updateWorkflowsEvent(
                3_000_000_000L,
                3_000_000_000L,
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowsEventPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/ai/duo_workflows/workflows/3000000000/events/3000000000");
    }

    @Test
    void directAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/direct_access", GitLabApiStubSupport.noContent());

        run(api -> api.directAccess(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsDirectAccessPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/direct_access");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/direct_access",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsDirectAccessPayload()));
        HTTP.verifyHeader(POST, "/api/v4/ai/duo_workflows/direct_access", "Content-Type", "application/json");
    }

    @Test
    void directAccess_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/direct_access", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api ->
                api.directAccess(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsDirectAccessPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/direct_access");
    }

    @Test
    void directAccessWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/direct_access", GitLabApiStubSupport.noContent());

        run(GitLabDuoAgentPlatformFlowsApi::directAccess);

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/direct_access");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/duo_workflows/direct_access");
    }

    @Test
    void directAccessWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/direct_access", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = GitLabDuoAgentPlatformFlowsApi::directAccess;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/direct_access");
    }

    @Test
    void callListTools_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/list_tools", GitLabApiStubSupport.noContent());

        run(GitLabDuoAgentPlatformFlowsApi::callListTools);

        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/list_tools");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/list_tools", "workflow_definition");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/list_tools");
    }

    @Test
    void callListTools_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/list_tools", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = GitLabDuoAgentPlatformFlowsApi::callListTools;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/list_tools");
    }

    @Test
    void callWs_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/ws", GitLabApiStubSupport.noContent());

        run(GitLabDuoAgentPlatformFlowsApi::callWs);

        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/ws");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/ws", "workflow_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/ws", "environment");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/ws");
    }

    @Test
    void callWs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/ws", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = GitLabDuoAgentPlatformFlowsApi::callWs;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/ws");
    }

    @Test
    void getWorkflowsTraceJsonl_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/trace.jsonl",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getWorkflowsTraceJsonl(3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/trace.jsonl");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/trace.jsonl", "full");
        HTTP.verifyNoQueryParam(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/trace.jsonl", "thread");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/3000000000/trace.jsonl");
        HTTP.verifyHeader(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/trace.jsonl",
                "Accept",
                "application/x-ndjson, */*;q=0.1");
    }

    @Test
    void getWorkflowsTraceJsonl_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/3000000000/trace.jsonl",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getWorkflowsTraceJsonl(3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void createWorkflow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiDuoWorkflowsWorkflow.class, "ai-duo-workflows-workflow.json")));

        final GitLabAiDuoWorkflowsWorkflow result = call(api ->
                api.createWorkflow(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload()));

        assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflow());
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/workflows",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload()));
        HTTP.verifyHeader(POST, "/api/v4/ai/duo_workflows/workflows", "Content-Type", "application/json");
    }

    @Test
    void createWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDuoAgentPlatformFlowsApi, Object> request = api ->
                api.createWorkflow(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows");
    }

    @Test
    void createWorkflowWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiDuoWorkflowsWorkflow.class, "ai-duo-workflows-workflow.json")));

        final GitLabAiDuoWorkflowsWorkflow result = call(GitLabDuoAgentPlatformFlowsApi::createWorkflow);

        assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflow());
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/duo_workflows/workflows");
    }

    @Test
    void createWorkflowWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDuoAgentPlatformFlowsApi, Object> request =
                GitLabDuoAgentPlatformFlowsApi::createWorkflow;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows");
    }

    @Test
    void getWorkflowsAgentPrivileges_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/agent_privileges",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiDuoWorkflowsWorkflowAgentPrivileges.class,
                        "ai-duo-workflows-workflow-agent-privileges.json")));

        final GitLabAiDuoWorkflowsWorkflowAgentPrivileges result =
                call(GitLabDuoAgentPlatformFlowsApi::getWorkflowsAgentPrivileges);

        assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflowAgentPrivileges());
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/agent_privileges");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/agent_privileges");
    }

    @Test
    void getWorkflowsAgentPrivileges_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/ai/duo_workflows/workflows/agent_privileges", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabDuoAgentPlatformFlowsApi, Object> request =
                GitLabDuoAgentPlatformFlowsApi::getWorkflowsAgentPrivileges;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/agent_privileges");
    }

    @Test
    void executeWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute", GitLabApiStubSupport.noContent());

        run(api -> api.executeWorkflow(
                "workflow_id", DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/execute",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute", "Content-Type", "application/json");
    }

    @Test
    void executeWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.executeWorkflow(
                "workflow_id", DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute");
    }

    @Test
    void executeWorkflowWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute", GitLabApiStubSupport.noContent());

        run(api -> api.executeWorkflow("workflow_id"));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute");
    }

    @Test
    void executeWorkflowWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.executeWorkflow("workflow_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/execute");
    }

    @Test
    void authorizeWorkflowsSessionFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeWorkflowsSessionFile("workflow_id"));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/authorize");
    }

    @Test
    void authorizeWorkflowsSessionFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request =
                api -> api.authorizeWorkflowsSessionFile("workflow_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/authorize");
    }

    @Test
    void createWorkflowsSessionFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files", GitLabApiStubSupport.noContent());

        run(api -> api.createWorkflowsSessionFile(
                "workflow_id",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files");
    }

    @Test
    void createWorkflowsSessionFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.createWorkflowsSessionFile(
                "workflow_id",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files");
    }

    @Test
    void callWorkflowsSessionFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.callWorkflowsSessionFile("workflow_id", 3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000");
    }

    @Test
    void callWorkflowsSessionFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request =
                api -> api.callWorkflowsSessionFile("workflow_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000");
    }

    @Test
    void callWorkflowsSessionFilesRaw_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000/raw",
                GitLabApiStubSupport.noContent());

        run(api -> api.callWorkflowsSessionFilesRaw("workflow_id", 3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000/raw");
        HTTP.verifyAbsentBody(GET, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000/raw");
    }

    @Test
    void callWorkflowsSessionFilesRaw_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000/raw",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request =
                api -> api.callWorkflowsSessionFilesRaw("workflow_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000/raw");
    }

    @Test
    void resumeWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/resume", GitLabApiStubSupport.noContent());

        run(api -> api.resumeWorkflow(
                "workflow_id", DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload()));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/resume");
        HTTP.verifyBody(
                POST,
                "/api/v4/ai/duo_workflows/workflows/workflow_id/resume",
                GitLabApiStubSupport.json(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/resume", "Content-Type", "application/json");
    }

    @Test
    void resumeWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/resume", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.resumeWorkflow(
                "workflow_id", DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/resume");
    }

    @Test
    void restartWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/restart", GitLabApiStubSupport.noContent());

        run(api -> api.restartWorkflow("workflow_id"));

        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/restart");
        HTTP.verifyAbsentBody(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/restart");
    }

    @Test
    void restartWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/restart", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoAgentPlatformFlowsApi> request = api -> api.restartWorkflow("workflow_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/ai/duo_workflows/workflows/workflow_id/restart");
    }
}
