package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitLabDuoAgentPlatformFlowsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabDuoAgentPlatformFlowsApi api() {
        return new GitLabDuoAgentPlatformFlowsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabDuoAgentPlatformFlowsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createWorkflowsAuditEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createWorkflowsAuditEvent(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/3000000000/audit_events");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"events\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkflowsAuditEvent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflowsAuditEvent(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkflowsAuditEvent_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkflowsAuditEvent(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createToolsRiskAssessmentResult_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createToolsRiskAssessmentResult(
                        DuoAgentPlatformFlowsCatalogFixtures
                                .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/tools/risk_assessment/results");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createToolsRiskAssessmentResult_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createToolsRiskAssessmentResult(
                        DuoAgentPlatformFlowsCatalogFixtures
                                .duoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createToolsRiskAssessmentResult_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createToolsRiskAssessmentResult(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCodeReviewAddComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createCodeReviewAddComment(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/code_review/add_comments");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCodeReviewAddComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createCodeReviewAddComment(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createCodeReviewAddComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCodeReviewAddComment(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callCodeReviewCustomInstructions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callCodeReviewCustomInstructions(GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter.of(
                "project_id", 3_000_000_000L));

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/code_review/custom_instructions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("project_id", "project_id");
        });
    }

    @Test
    void callCodeReviewCustomInstructions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callCodeReviewCustomInstructions(
                        GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter.of(
                                "project_id", 3_000_000_000L)));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callCodeReviewCustomInstructions_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callCodeReviewCustomInstructions(
                        DuoAgentPlatformFlowsCatalogFixtures
                                .duoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("project_id", "project_id");
    }

    @Test
    void callCodeReviewCustomInstructions_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callCodeReviewCustomInstructions(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAgentWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createAgentWorkflow(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/agent_workflows");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAgentWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAgentWorkflow(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createAgentWorkflow_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAgentWorkflow(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAgentWorkflowWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createAgentWorkflow();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/agent_workflows");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createAgentWorkflowWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAgentWorkflow());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void authorizeWorkflowsCapsule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeWorkflowsCapsule(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/3000000000/capsules/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorizeWorkflowsCapsule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorizeWorkflowsCapsule(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void listWorkflowsCapsules_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiDuoWorkflowsSessionCapsule.class,
                                        "ai-duo-workflows-session-capsule.json")
                                + "]"));

        final GitLabPage<GitLabAiDuoWorkflowsSessionCapsule> page = api().listWorkflowsCapsules(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/capsules");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkflowsCapsules_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiDuoWorkflowsSessionCapsule.class,
                                        "ai-duo-workflows-session-capsule.json")
                                + "]"));

        final GitLabPage<GitLabAiDuoWorkflowsSessionCapsule> page = api().listWorkflowsCapsules(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsListWorkflowsCapsulesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/capsules");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("thread_ts", "thread_ts");
        });
    }

    @Test
    void listWorkflowsCapsules_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiDuoWorkflowsSessionCapsule.class,
                                        "ai-duo-workflows-session-capsule.json")
                                + "]"));

        final GitLabPage<GitLabAiDuoWorkflowsSessionCapsule> page =
                api().listWorkflowsCapsules(3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/capsules");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkflowsCapsules_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiDuoWorkflowsSessionCapsule.class,
                                        "ai-duo-workflows-session-capsule.json")
                                + "]"));

        final GitLabPage<GitLabAiDuoWorkflowsSessionCapsule> page = api().listWorkflowsCapsules(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsListWorkflowsCapsulesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/capsules");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("thread_ts", "thread_ts");
        });
    }

    @Test
    void listWorkflowsCapsules_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkflowsCapsules(
                3_000_000_000L, (GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowsCapsules_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listWorkflowsCapsules(3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowsCapsules_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listWorkflowsCapsules(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkflowsCapsule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiDuoWorkflowsSessionCapsule.class, "ai-duo-workflows-session-capsule.json")));

        final GitLabAiDuoWorkflowsSessionCapsule result = api().createWorkflowsCapsule(
                        3_000_000_000L,
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsSessionCapsule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/3000000000/capsules");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void createWorkflowsCapsule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflowsCapsule(
                        3_000_000_000L,
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getWorkflowsCapsulesDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getWorkflowsCapsulesDownload(3_000_000_000L, "capsule_id", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/x-tar, */*;q=0.1");
        });
    }

    @Test
    void getWorkflowsCapsulesDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getWorkflowsCapsulesDownload(3_000_000_000L, "capsule_id", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/x-tar, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkflowsCapsulesDownload_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowsCapsulesDownload(3_000_000_000L, value, out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("capsuleId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeToken(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsRevokeTokenPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/revoke_token");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revokeToken_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().revokeToken(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsRevokeTokenPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void revokeToken_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeToken(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiDuoWorkflowsWorkflow.class, "ai-duo-workflows-workflow.json")));

        final Optional<GitLabAiDuoWorkflowsWorkflow> result = api().getWorkflow(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflow());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflow_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAiDuoWorkflowsWorkflow> result = api().getWorkflow(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void updateWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateWorkflow(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/ai/duo_workflows/workflows/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"status_event\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkflow(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWorkflow_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWorkflow(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callWorkflowsCatalogItems_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callWorkflowsCatalogItems(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/catalog_items");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callWorkflowsCatalogItems_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callWorkflowsCatalogItems(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callWorkflowsCatalogItems_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callWorkflowsCatalogItems(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("requested_schema", "1");
    }

    @Test
    void callWorkflowsCatalogItems_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callWorkflowsCatalogItems(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowsCheckpoints_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")
                                + "]"));

        final List<GitLabAiDuoWorkflowsCheckpoint> result = api().listWorkflowsCheckpoints(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpoint());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/checkpoints");
        });
    }

    @Test
    void listWorkflowsCheckpoints_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkflowsCheckpoints(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkflowsCheckpoint_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiDuoWorkflowsBasicCheckpoint.class, "ai-duo-workflows-basic-checkpoint.json")));

        final GitLabAiDuoWorkflowsBasicCheckpoint result = api().createWorkflowsCheckpoint(
                        3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsBasicCheckpoint());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/3000000000/checkpoints");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"thread_ts\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkflowsCheckpoint_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflowsCheckpoint(
                        3_000_000_000L, DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkflowsCheckpoint_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkflowsCheckpoint(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowsCheckpointsByThreadTs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")));

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result = api().getWorkflowsCheckpointsByThreadTs(
                        3_000_000_000L,
                        GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter.of("thread_ts"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpoint());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/by_thread_ts");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("thread_ts", "thread_ts");
        });
    }

    @Test
    void getWorkflowsCheckpointsByThreadTs_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result = api().getWorkflowsCheckpointsByThreadTs(
                        3_000_000_000L,
                        GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter.of("thread_ts"));

        assertThat(result).isEmpty();
    }

    @Test
    void getWorkflowsCheckpointsByThreadTs_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")));

        api().getWorkflowsCheckpointsByThreadTs(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures
                                .duoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("accept_compressed", "true");
    }

    @Test
    void getWorkflowsCheckpointsByThreadTs_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowsCheckpointsByThreadTs(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowsCheckpoint_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")));

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result =
                api().getWorkflowsCheckpoint(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsCheckpoint());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/checkpoints/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflowsCheckpoint_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAiDuoWorkflowsCheckpoint> result =
                api().getWorkflowsCheckpoint(3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getWorkflowsCheckpoint_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiDuoWorkflowsCheckpoint.class, "ai-duo-workflows-checkpoint.json")));

        api().getWorkflowsCheckpoint(
                        3_000_000_000L,
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsGetWorkflowsCheckpointFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("accept_compressed", "true");
    }

    @Test
    void getWorkflowsCheckpoint_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowsCheckpoint(3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkpointWritesBatchWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().checkpointWritesBatchWorkflow(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/3000000000/checkpoint_writes_batch");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"thread_ts\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void checkpointWritesBatchWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().checkpointWritesBatchWorkflow(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void checkpointWritesBatchWorkflow_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkpointWritesBatchWorkflow(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowsEvents_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabAiDuoWorkflowsEvent.class, "ai-duo-workflows-event.json")
                                + "]"));

        final List<GitLabAiDuoWorkflowsEvent> result = api().listWorkflowsEvents(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/3000000000/events");
        });
    }

    @Test
    void listWorkflowsEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkflowsEvents(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkflowsEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabAiDuoWorkflowsEvent.class, "ai-duo-workflows-event.json")));

        final GitLabAiDuoWorkflowsEvent result = api().createWorkflowsEvent(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/3000000000/events");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"event_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkflowsEvent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflowsEvent(
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkflowsEvent_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkflowsEvent(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkflowsEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabAiDuoWorkflowsEvent.class, "ai-duo-workflows-event.json")));

        final GitLabAiDuoWorkflowsEvent result = api().updateWorkflowsEvent(
                        3_000_000_000L,
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowsEventPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/ai/duo_workflows/workflows/3000000000/events/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"event_status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkflowsEvent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkflowsEvent(
                        3_000_000_000L,
                        3_000_000_000L,
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowsEventPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateWorkflowsEvent_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWorkflowsEvent(3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void directAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().directAccess(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsDirectAccessPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/direct_access");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"workflow_definition\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void directAccess_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().directAccess(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsDirectAccessPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void directAccess_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.directAccess(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void directAccessWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().directAccess();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/direct_access");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void directAccessWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().directAccess());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callListTools_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callListTools();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/ai/duo_workflows/list_tools");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callListTools_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callListTools());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callListTools_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callListTools(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCallListToolsFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("workflow_definition", "workflow_definition");
    }

    @Test
    void callListTools_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callListTools(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callWs_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callWs();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/ai/duo_workflows/ws");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callWs_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callWs());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callWs_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callWs(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCallWsFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("workflow_id", "workflow_id");
    }

    @Test
    void callWs_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callWs(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowsTraceJsonl_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getWorkflowsTraceJsonl(3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/x-ndjson, */*;q=0.1");
        });
    }

    @Test
    void getWorkflowsTraceJsonl_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getWorkflowsTraceJsonl(3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/x-ndjson, */*;q=0.1");
        });
    }

    @Test
    void getWorkflowsTraceJsonl_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowsTraceJsonl(3_000_000_000L, null, out));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkflow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiDuoWorkflowsWorkflow.class, "ai-duo-workflows-workflow.json")));

        final GitLabAiDuoWorkflowsWorkflow result =
                api().createWorkflow(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflow());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/ai/duo_workflows/workflows");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflow(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWorkflow_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkflow(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkflowWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiDuoWorkflowsWorkflow.class, "ai-duo-workflows-workflow.json")));

        final GitLabAiDuoWorkflowsWorkflow result = api().createWorkflow();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflow());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/ai/duo_workflows/workflows");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createWorkflowWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflow());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getWorkflowsAgentPrivileges_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiDuoWorkflowsWorkflowAgentPrivileges.class,
                                "ai-duo-workflows-workflow-agent-privileges.json")));

        final GitLabAiDuoWorkflowsWorkflowAgentPrivileges result = api().getWorkflowsAgentPrivileges();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(DuoAgentPlatformFlowsCatalogFixtures.aiDuoWorkflowsWorkflowAgentPrivileges());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/agent_privileges");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflowsAgentPrivileges_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getWorkflowsAgentPrivileges());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void executeWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().executeWorkflow(
                        "workflow_id",
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/workflow_id/execute");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"project_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void executeWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().executeWorkflow(
                        "workflow_id",
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void executeWorkflow_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.executeWorkflow("workflow_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void executeWorkflow_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayload payload =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload();

        final Throwable thrown = catchThrowable(() -> api.executeWorkflow(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void executeWorkflowWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().executeWorkflow("workflow_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/workflow_id/execute");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void executeWorkflowWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().executeWorkflow("workflow_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void executeWorkflowWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.executeWorkflow(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void authorizeWorkflowsSessionFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeWorkflowsSessionFile("workflow_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/workflow_id/session_files/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorizeWorkflowsSessionFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorizeWorkflowsSessionFile("workflow_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void authorizeWorkflowsSessionFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.authorizeWorkflowsSessionFile(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkflowsSessionFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createWorkflowsSessionFile(
                        "workflow_id",
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/workflow_id/session_files");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void createWorkflowsSessionFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflowsSessionFile(
                        "workflow_id",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkflowsSessionFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.createWorkflowsSessionFile(value, form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callWorkflowsSessionFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callWorkflowsSessionFile("workflow_id", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callWorkflowsSessionFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callWorkflowsSessionFile("workflow_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callWorkflowsSessionFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callWorkflowsSessionFile(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callWorkflowsSessionFilesRaw_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callWorkflowsSessionFilesRaw("workflow_id", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/ai/duo_workflows/workflows/workflow_id/session_files/3000000000/raw");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callWorkflowsSessionFilesRaw_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().callWorkflowsSessionFilesRaw("workflow_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callWorkflowsSessionFilesRaw_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callWorkflowsSessionFilesRaw(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resumeWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().resumeWorkflow(
                        "workflow_id",
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/workflow_id/resume");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"human_approval\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void resumeWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().resumeWorkflow(
                        "workflow_id",
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void resumeWorkflow_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.resumeWorkflow("workflow_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void resumeWorkflow_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();
        final GitLabDuoAgentPlatformFlowsResumeWorkflowPayload payload =
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload();

        final Throwable thrown = catchThrowable(() -> api.resumeWorkflow(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restartWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().restartWorkflow("workflow_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/ai/duo_workflows/workflows/workflow_id/restart");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restartWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().restartWorkflow("workflow_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restartWorkflow_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabDuoAgentPlatformFlowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.restartWorkflow(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workflowId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
