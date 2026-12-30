package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAuditEvent;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipeline;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDependencyListExport;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequest;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceTransferStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProject;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectImportStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectRepositoryStorageMove;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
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
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitLabProjectApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectApi api() {
        return new GitLabProjectApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void statusComplianceExternalControl_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().statusComplianceExternalControl(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectStatusComplianceExternalControlPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /api/v4/projects/group%2Fsub%2Fproject/compliance_external_controls/3000000000/status");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void statusComplianceExternalControl_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().statusComplianceExternalControl(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectStatusComplianceExternalControlPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void statusComplianceExternalControl_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.statusComplianceExternalControl("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void statusComplianceExternalControl_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectStatusComplianceExternalControlPayload payload =
                ProjectsCatalogFixtures.projectStatusComplianceExternalControlPayload();

        final Throwable thrown =
                catchThrowable(() -> api.statusComplianceExternalControl(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSecurityScansSast_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityScansSast(
                "group/sub/project", "sast_endpoint", ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityScansSast_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityScansSast(
                "group/sub/project", "sast_endpoint", ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityScansSast_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createSecurityScansSast(
                        "group/sub/project",
                        "sast_endpoint",
                        ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/security_scans/sast/sast_endpoint");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"file_path\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSecurityScansSast_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSecurityScansSast(
                        "group/sub/project",
                        "sast_endpoint",
                        ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSecurityScansSast_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createSecurityScansSast("group/sub/project", "sast_endpoint", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSecurityScansSast_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateSecurityScansSastPayload payload =
                ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload();

        final Throwable thrown = catchThrowable(() -> api.createSecurityScansSast(value, "sast_endpoint", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAiAgentSessions_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAiAgentSessions("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listAiAgentSessions_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAiAgentSessions("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAiAgentSessions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsSession> page = api().listAiAgentSessions("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsSession());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAiAgentSessions_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsSession> page = api().listAiAgentSessions(
                        "group/sub/project", ProjectsCatalogFixtures.projectListAiAgentSessionsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsSession());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("agent_type", "claude-code");
        });
    }

    @Test
    void listAiAgentSessions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsSession> page =
                api().listAiAgentSessions("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsSession());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAiAgentSessions_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsSession> page = api().listAiAgentSessions(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectListAiAgentSessionsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsSession());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("agent_type", "claude-code");
        });
    }

    @Test
    void listAiAgentSessions_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAiAgentSessions("group/sub/project", (GitLabProjectListAiAgentSessionsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAiAgentSessions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAiAgentSessions("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAiAgentSessions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listAiAgentSessions("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAiAgentSessions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAiAgentSessions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAiAgentSession_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAiAgentSession(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createAiAgentSession_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAiAgentSession(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAiAgentSession_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")));

        final GitLabAiExternalAgentsSession result = api().createAiAgentSession(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.aiExternalAgentsSession());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"agent_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAiAgentSession_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAiAgentSession(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createAiAgentSession_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAiAgentSession("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAiAgentSession_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateAiAgentSessionPayload payload =
                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload();

        final Throwable thrown = catchThrowable(() -> api.createAiAgentSession(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAiAgentSession_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateAiAgentSession(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateAiAgentSession_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateAiAgentSession(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAiAgentSession_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")));

        final GitLabAiExternalAgentsSession result = api().updateAiAgentSession(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.aiExternalAgentsSession());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAiAgentSession_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAiAgentSession(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateAiAgentSession_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateAiAgentSession("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAiAgentSession_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdateAiAgentSessionPayload payload =
                ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload();

        final Throwable thrown = catchThrowable(() -> api.updateAiAgentSession(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAiAgentIdentities_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAiAgentIdentities("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listAiAgentIdentities_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAiAgentIdentities("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAiAgentIdentities_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsIdentity> page = api().listAiAgentIdentities("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsIdentity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAiAgentIdentities_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsIdentity> page = api().listAiAgentIdentities(
                        "group/sub/project", ProjectsCatalogFixtures.projectListAiAgentIdentitiesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsIdentity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("status", "active");
        });
    }

    @Test
    void listAiAgentIdentities_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsIdentity> page =
                api().listAiAgentIdentities("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsIdentity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAiAgentIdentities_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")
                                + "]"));

        final GitLabPage<GitLabAiExternalAgentsIdentity> page = api().listAiAgentIdentities(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectListAiAgentIdentitiesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.aiExternalAgentsIdentity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("status", "active");
        });
    }

    @Test
    void listAiAgentIdentities_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAiAgentIdentities("group/sub/project", (GitLabProjectListAiAgentIdentitiesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAiAgentIdentities_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAiAgentIdentities("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAiAgentIdentities_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listAiAgentIdentities("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAiAgentIdentities_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAiAgentIdentities(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAiAgentIdentity_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAiAgentIdentity(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createAiAgentIdentity_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAiAgentIdentity(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAiAgentIdentity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")));

        final GitLabAiExternalAgentsIdentity result = api().createAiAgentIdentity(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.aiExternalAgentsIdentity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"agent_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAiAgentIdentity_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAiAgentIdentity(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createAiAgentIdentity_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAiAgentIdentity("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAiAgentIdentity_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateAiAgentIdentityPayload payload =
                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload();

        final Throwable thrown = catchThrowable(() -> api.createAiAgentIdentity(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAiAgentIdentity_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteAiAgentIdentity("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteAiAgentIdentity_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteAiAgentIdentity("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteAiAgentIdentity_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAiAgentIdentity("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAiAgentIdentity_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteAiAgentIdentity("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAiAgentIdentity_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAiAgentIdentity(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAiAgentAuditEvent_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAiAgentAuditEvent(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createAiAgentAuditEvent_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createAiAgentAuditEvent(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAiAgentAuditEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createAiAgentAuditEvent(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ai_agent/audit_events");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"session_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAiAgentAuditEvent_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAiAgentAuditEvent(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createAiAgentAuditEvent_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAiAgentAuditEvent("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAiAgentAuditEvent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateAiAgentAuditEventPayload payload =
                ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload();

        final Throwable thrown = catchThrowable(() -> api.createAiAgentAuditEvent(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDependencyListExport_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createDependencyListExport(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateDependencyListExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createDependencyListExport_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createDependencyListExport(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateDependencyListExportPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createDependencyListExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = api().createDependencyListExport(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateDependencyListExportPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"send_email\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDependencyListExport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDependencyListExport(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateDependencyListExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createDependencyListExport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createDependencyListExport("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDependencyListExport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateDependencyListExportPayload payload =
                ProjectsCatalogFixtures.projectCreateDependencyListExportPayload();

        final Throwable thrown = catchThrowable(() -> api.createDependencyListExport(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDependencyListExportWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createDependencyListExport("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createDependencyListExportWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createDependencyListExport("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createDependencyListExportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = api().createDependencyListExport("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createDependencyListExportWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDependencyListExport("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDependencyListExportWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createDependencyListExport(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAnalyticsDeploymentFrequency_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAnalyticsDeploymentFrequency(
                "group/sub/project",
                GitLabProjectListAnalyticsDeploymentFrequencyFilter.of(
                        "environment", Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listAnalyticsDeploymentFrequency_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAnalyticsDeploymentFrequency(
                "group/sub/project",
                GitLabProjectListAnalyticsDeploymentFrequencyFilter.of(
                        "environment", Instant.parse("2026-01-01T00:00:00Z"))));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAnalyticsDeploymentFrequency_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabAnalyticsDeploymentFrequency.class, "analytics-deployment-frequency.json")
                                + "]"));

        final List<GitLabAnalyticsDeploymentFrequency> result = api().listAnalyticsDeploymentFrequency(
                        "group/sub/project",
                        GitLabProjectListAnalyticsDeploymentFrequencyFilter.of(
                                "environment", Instant.parse("2026-01-01T00:00:00Z")));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ProjectsCatalogFixtures.analyticsDeploymentFrequency());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency");
            softly.assertThat(request.uri()).hasParameter("environment", "environment");
        });
    }

    @Test
    void listAnalyticsDeploymentFrequency_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAnalyticsDeploymentFrequency("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAnalyticsDeploymentFrequency_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectListAnalyticsDeploymentFrequencyFilter filter =
                GitLabProjectListAnalyticsDeploymentFrequencyFilter.of(
                        "environment", Instant.parse("2026-01-01T00:00:00Z"));

        final Throwable thrown = catchThrowable(() -> api.listAnalyticsDeploymentFrequency(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listManagedLicenses_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabManagedLicense.class, "managed-license.json") + "]"));

        final GitLabPage<GitLabManagedLicense> page = api().listManagedLicenses("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.managedLicense());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/managed_licenses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listManagedLicenses_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabManagedLicense.class, "managed-license.json") + "]"));

        final GitLabPage<GitLabManagedLicense> page =
                api().listManagedLicenses("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.managedLicense());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/managed_licenses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listManagedLicenses_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listManagedLicenses("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listManagedLicenses_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listManagedLicenses("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listManagedLicenses_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listManagedLicenses(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createManagedLicense_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabManagedLicense.class, "managed-license.json")));

        final GitLabManagedLicense result = api().createManagedLicense(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateManagedLicensePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.managedLicense());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/managed_licenses");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createManagedLicense_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createManagedLicense(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateManagedLicensePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createManagedLicense_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createManagedLicense("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createManagedLicense_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateManagedLicensePayload payload =
                ProjectsCatalogFixtures.projectCreateManagedLicensePayload();

        final Throwable thrown = catchThrowable(() -> api.createManagedLicense(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listManagedLicensesByManagedLicenseId_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitLabManagedLicense.class, "managed-license.json") + "]"));

        final List<GitLabManagedLicense> result =
                api().listManagedLicensesByManagedLicenseId("group/sub/project", "managed_license_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ProjectsCatalogFixtures.managedLicense());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listManagedLicensesByManagedLicenseId_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listManagedLicensesByManagedLicenseId(value, "managed_license_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateManagedLicense_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabManagedLicense.class, "managed-license.json")));

        final GitLabManagedLicense result = api().updateManagedLicense(
                        "group/sub/project",
                        "managed_license_id",
                        ProjectsCatalogFixtures.projectUpdateManagedLicensePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.managedLicense());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateManagedLicense_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateManagedLicense(
                        "group/sub/project",
                        "managed_license_id",
                        ProjectsCatalogFixtures.projectUpdateManagedLicensePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateManagedLicense_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateManagedLicense("group/sub/project", "managed_license_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateManagedLicense_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdateManagedLicensePayload payload =
                ProjectsCatalogFixtures.projectUpdateManagedLicensePayload();

        final Throwable thrown = catchThrowable(() -> api.updateManagedLicense(value, "managed_license_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateManagedLicenseWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabManagedLicense.class, "managed-license.json")));

        final GitLabManagedLicense result = api().updateManagedLicense("group/sub/project", "managed_license_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.managedLicense());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PATCH /api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateManagedLicenseWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateManagedLicense("group/sub/project", "managed_license_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateManagedLicenseWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateManagedLicense(value, "managed_license_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteManagedLicense_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteManagedLicense("group/sub/project", "managed_license_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteManagedLicense_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteManagedLicense("group/sub/project", "managed_license_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteManagedLicense_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteManagedLicense(value, "managed_license_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callDependencyProxyPackagesNpm_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.callDependencyProxyPackagesNpm("group/sub/project", "package_name", "file_name"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void callDependencyProxyPackagesNpm_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.callDependencyProxyPackagesNpm("group/sub/project", "package_name", "file_name"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void callDependencyProxyPackagesNpm_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callDependencyProxyPackagesNpm("group/sub/project", "package_name", "file_name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/npm/package_name/-/file_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callDependencyProxyPackagesNpm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().callDependencyProxyPackagesNpm("group/sub/project", "package_name", "file_name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callDependencyProxyPackagesNpm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callDependencyProxyPackagesNpm(value, "package_name", "file_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDependencyProxyPackagesMaven_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getDependencyProxyPackagesMaven(
                "group/sub/project", "path", "file_name", OutputStream.nullOutputStream()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getDependencyProxyPackagesMaven_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getDependencyProxyPackagesMaven(
                "group/sub/project", "path", "file_name", OutputStream.nullOutputStream()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getDependencyProxyPackagesMaven_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getDependencyProxyPackagesMaven("group/sub/project", "path", "file_name", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void getDependencyProxyPackagesMaven_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getDependencyProxyPackagesMaven("group/sub/project", "path", "file_name", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDependencyProxyPackagesMaven_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown =
                catchThrowable(() -> api.getDependencyProxyPackagesMaven(value, "path", "file_name", out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getApprovalSettings_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getApprovalSettings("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getApprovalSettings_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getApprovalSettings("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getApprovalSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabProjectApprovalSettings.class, "project-approval-settings.json")));

        final GitLabProjectApprovalSettings result = api().getApprovalSettings("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettings());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/approval_settings");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getApprovalSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getApprovalSettings("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getApprovalSettings_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabProjectApprovalSettings.class, "project-approval-settings.json")));

        api().getApprovalSettings("group/sub/project", ProjectsCatalogFixtures.projectGetApprovalSettingsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("target_branch", "target_branch");
    }

    @Test
    void getApprovalSettings_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getApprovalSettings("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getApprovalSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getApprovalSettings(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createApprovalSettingsRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovalSettingsRule(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createApprovalSettingsRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovalSettingsRule(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createApprovalSettingsRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectApprovalSettingRule.class, "project-approval-setting-rule.json")));

        final GitLabProjectApprovalSettingRule result = api().createApprovalSettingsRule(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettingRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createApprovalSettingsRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createApprovalSettingsRule(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createApprovalSettingsRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createApprovalSettingsRule("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createApprovalSettingsRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateApprovalSettingsRulePayload payload =
                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload();

        final Throwable thrown = catchThrowable(() -> api.createApprovalSettingsRule(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateApprovalSettingsRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateApprovalSettingsRule(
                "group/sub/project",
                3_000_000_000L,
                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateApprovalSettingsRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateApprovalSettingsRule(
                "group/sub/project",
                3_000_000_000L,
                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateApprovalSettingsRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectApprovalSettingRule.class, "project-approval-setting-rule.json")));

        final GitLabProjectApprovalSettingRule result = api().updateApprovalSettingsRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettingRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateApprovalSettingsRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateApprovalSettingsRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateApprovalSettingsRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateApprovalSettingsRule("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateApprovalSettingsRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdateApprovalSettingsRulePayload payload =
                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload();

        final Throwable thrown = catchThrowable(() -> api.updateApprovalSettingsRule(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateApprovalSettingsRuleWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.updateApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateApprovalSettingsRuleWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.updateApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateApprovalSettingsRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectApprovalSettingRule.class, "project-approval-setting-rule.json")));

        final GitLabProjectApprovalSettingRule result =
                api().updateApprovalSettingsRule("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettingRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateApprovalSettingsRuleWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateApprovalSettingsRuleWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateApprovalSettingsRule(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteApprovalSettingsRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteApprovalSettingsRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.deleteApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteApprovalSettingsRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteApprovalSettingsRule("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteApprovalSettingsRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteApprovalSettingsRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteApprovalSettingsRule(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listApprovalRules_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listApprovalRules("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listApprovalRules_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listApprovalRules("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listApprovalRules_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")
                                + "]"));

        final GitLabPage<GitLabProjectApprovalRule> page = api().listApprovalRules("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/approval_rules");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listApprovalRules_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")
                                + "]"));

        final GitLabPage<GitLabProjectApprovalRule> page =
                api().listApprovalRules("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/approval_rules");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listApprovalRules_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listApprovalRules("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listApprovalRules_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listApprovalRules("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listApprovalRules_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listApprovalRules(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovalRule(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createApprovalRule(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalRulePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final GitLabProjectApprovalRule result = api().createApprovalRule(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalRulePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/approval_rules");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createApprovalRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createApprovalRule(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createApprovalRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createApprovalRule("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateApprovalRulePayload payload =
                ProjectsCatalogFixtures.projectCreateApprovalRulePayload();

        final Throwable thrown = catchThrowable(() -> api.createApprovalRule(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getApprovalRule("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final Optional<GitLabProjectApprovalRule> result = api().getApprovalRule("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getApprovalRule_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabProjectApprovalRule> result = api().getApprovalRule("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getApprovalRule(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateApprovalRule(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateApprovalRule(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateApprovalRulePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final GitLabProjectApprovalRule result = api().updateApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectUpdateApprovalRulePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateApprovalRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateApprovalRule(
                        "group/sub/project",
                        3_000_000_000L,
                        ProjectsCatalogFixtures.projectUpdateApprovalRulePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateApprovalRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateApprovalRule("group/sub/project", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdateApprovalRulePayload payload =
                ProjectsCatalogFixtures.projectUpdateApprovalRulePayload();

        final Throwable thrown = catchThrowable(() -> api.updateApprovalRule(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.updateApprovalRule("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final GitLabProjectApprovalRule result = api().updateApprovalRule("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalRule());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateApprovalRuleWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateApprovalRule(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteApprovalRule_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.deleteApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteApprovalRule_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.deleteApprovalRule("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteApprovalRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteApprovalRule("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteApprovalRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteApprovalRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteApprovalRule(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowArtifactsArtifacts_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowArtifactsArtifactsList.class,
                                "ml-mlflow-artifacts-artifacts-list.json")));

        final GitLabMlMlflowArtifactsArtifactsList result =
                api().getMlMlflowApiMlflowArtifactsArtifacts("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowArtifactsArtifactsList());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMlMlflowApiMlflowArtifactsArtifacts_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getMlMlflowApiMlflowArtifactsArtifacts("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowArtifactsArtifacts_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowArtifactsArtifactsList.class,
                                "ml-mlflow-artifacts-artifacts-list.json")));

        api().getMlMlflowApiMlflowArtifactsArtifacts(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowArtifactsArtifactsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("path", "path");
    }

    @Test
    void getMlMlflowApiMlflowArtifactsArtifacts_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowArtifactsArtifacts("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowArtifactsArtifacts_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowArtifactsArtifacts(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callMlMlflowApiMlflowArtifactsArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callMlMlflowApiMlflowArtifactsArtifact("group/sub/project", "model_version", "file_path");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts/model_version/file_path");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callMlMlflowApiMlflowArtifactsArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().callMlMlflowApiMlflowArtifactsArtifact("group/sub/project", "model_version", "file_path"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callMlMlflowApiMlflowArtifactsArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callMlMlflowApiMlflowArtifactsArtifact(value, "model_version", "file_path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result = api().createMlMlflowApiMlflowRegisteredModel(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/create");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModel_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createMlMlflowApiMlflowRegisteredModel(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModel_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createMlMlflowApiMlflowRegisteredModel("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMlMlflowApiMlflowRegisteredModel_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload payload =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload();

        final Throwable thrown = catchThrowable(() -> api.createMlMlflowApiMlflowRegisteredModel(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result =
                api().getMlMlflowApiMlflowRegisteredModelsGet("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsGet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getMlMlflowApiMlflowRegisteredModelsGet("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsGet_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        api().getMlMlflowApiMlflowRegisteredModelsGet(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRegisteredModelsGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("name", "name");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsGet_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowRegisteredModelsGet("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowRegisteredModelsGet_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowRegisteredModelsGet(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result = api().updateMlMlflowApiMlflowRegisteredModel(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRegisteredModelPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModel_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateMlMlflowApiMlflowRegisteredModel(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRegisteredModelPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModel_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateMlMlflowApiMlflowRegisteredModel("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateMlMlflowApiMlflowRegisteredModel_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdateMlMlflowApiMlflowRegisteredModelPayload payload =
                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRegisteredModelPayload();

        final Throwable thrown = catchThrowable(() -> api.updateMlMlflowApiMlflowRegisteredModel(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModelWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result =
                api().updateMlMlflowApiMlflowRegisteredModel("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModelWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateMlMlflowApiMlflowRegisteredModel("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateMlMlflowApiMlflowRegisteredModelWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateMlMlflowApiMlflowRegisteredModel(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersion_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetLatestVersions.class, "ml-mlflow-get-latest-versions.json")));

        final GitLabMlMlflowGetLatestVersions result = api().createMlMlflowApiMlflowRegisteredModelsGetLatestVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectMlflowRegisteredModelLatestVersionsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetLatestVersions());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersion_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createMlMlflowApiMlflowRegisteredModelsGetLatestVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectMlflowRegisteredModelLatestVersionsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createMlMlflowApiMlflowRegisteredModelsGetLatestVersion("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersion_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectMlflowRegisteredModelLatestVersionsPayload payload =
                ProjectsCatalogFixtures.projectMlflowRegisteredModelLatestVersionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createMlMlflowApiMlflowRegisteredModelsGetLatestVersion(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersionWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetLatestVersions.class, "ml-mlflow-get-latest-versions.json")));

        final GitLabMlMlflowGetLatestVersions result =
                api().createMlMlflowApiMlflowRegisteredModelsGetLatestVersion("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetLatestVersions());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createMlMlflowApiMlflowRegisteredModelsGetLatestVersion("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersionWithoutBody_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createMlMlflowApiMlflowRegisteredModelsGetLatestVersion(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowRegisteredModel.class, "ml-mlflow-registered-model.json")));

        final Optional<GitLabMlMlflowRegisteredModel> result =
                api().deleteMlMlflowApiMlflowRegisteredModelsDelete("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.mlMlflowRegisteredModel());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteMlMlflowApiMlflowRegisteredModelsDelete("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabMlMlflowRegisteredModel> result =
                api().deleteMlMlflowApiMlflowRegisteredModelsDelete("group/sub/project");

        assertThat(result).isEmpty();
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowRegisteredModel.class, "ml-mlflow-registered-model.json")));

        api().deleteMlMlflowApiMlflowRegisteredModelsDelete(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("name", "name");
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteMlMlflowApiMlflowRegisteredModelsDelete("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteMlMlflowApiMlflowRegisteredModelsDelete(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsSearch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowListRegisteredModels.class, "ml-mlflow-list-registered-models.json")));

        final GitLabMlMlflowListRegisteredModels result =
                api().getMlMlflowApiMlflowRegisteredModelsSearch("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowListRegisteredModels());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsSearch_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getMlMlflowApiMlflowRegisteredModelsSearch("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsSearch_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowListRegisteredModels.class, "ml-mlflow-list-registered-models.json")));

        api().getMlMlflowApiMlflowRegisteredModelsSearch(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRegisteredModelsSearchFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("filter", "filter");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsSearch_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowRegisteredModelsSearch("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowRegisteredModelsSearch_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowRegisteredModelsSearch(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsAlias_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result =
                api().getMlMlflowApiMlflowRegisteredModelsAlias("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsAlias_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getMlMlflowApiMlflowRegisteredModelsAlias("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsAlias_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        api().getMlMlflowApiMlflowRegisteredModelsAlias(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRegisteredModelsAliasFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("name", "name");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsAlias_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowRegisteredModelsAlias("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowRegisteredModelsAlias_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowRegisteredModelsAlias(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMlMlflowApiMlflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabMlMlflowGetRun.class, "ml-mlflow-get-run.json")));

        final GitLabMlMlflowGetRun result = api().createMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRun());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/create");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"experiment_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.createMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowRunsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabMlMlflowGetRun.class, "ml-mlflow-get-run.json")));

        final GitLabMlMlflowGetRun result = api().getMlMlflowApiMlflowRunsGet(
                        "group/sub/project", GitLabProjectGetMlMlflowApiMlflowRunsGetFilter.of("run_id"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRun());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("run_id", "run_id");
        });
    }

    @Test
    void getMlMlflowApiMlflowRunsGet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMlMlflowApiMlflowRunsGet(
                        "group/sub/project", GitLabProjectGetMlMlflowApiMlflowRunsGetFilter.of("run_id")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowRunsGet_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabMlMlflowGetRun.class, "ml-mlflow-get-run.json")));

        api().getMlMlflowApiMlflowRunsGet(
                        "group/sub/project", ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowRunsGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("run_uuid", "run_uuid");
    }

    @Test
    void getMlMlflowApiMlflowRunsGet_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowRunsGet("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowRunsGet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectGetMlMlflowApiMlflowRunsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRunsGetFilter.of("run_id");

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowRunsGet(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void searchMlMlflowApiMlflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowSearchRuns.class, "ml-mlflow-search-runs.json")));

        final GitLabMlMlflowSearchRuns result = api().searchMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowSearchRuns());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/search");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"experiment_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void searchMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().searchMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void searchMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.searchMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void searchMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectSearchMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.searchMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateMlMlflowApiMlflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowUpdateRun.class, "ml-mlflow-update-run.json")));

        final GitLabMlMlflowUpdateRun result = api().updateMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowUpdateRun());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/update");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"run_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdateMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.updateMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void logMetricMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().logMetricMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-metric");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"run_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void logMetricMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().logMetricMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void logMetricMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.logMetricMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void logMetricMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectLogMetricMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.logMetricMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void logParameterMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().logParameterMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectLogParameterMlMlflowApiMlflowRunPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-parameter");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"run_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void logParameterMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().logParameterMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectLogParameterMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void logParameterMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.logParameterMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void logParameterMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectLogParameterMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectLogParameterMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.logParameterMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setTagMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setTagMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectSetTagMlMlflowApiMlflowRunPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/set-tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"run_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setTagMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setTagMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectSetTagMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void setTagMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setTagMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setTagMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectSetTagMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectSetTagMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.setTagMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void logBatchMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().logBatchMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-batch");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"run_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void logBatchMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().logBatchMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void logBatchMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.logBatchMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void logBatchMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectLogBatchMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.logBatchMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/delete");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"run_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deleteMlMlflowApiMlflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteMlMlflowApiMlflowRun(
                        "group/sub/project", ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteMlMlflowApiMlflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteMlMlflowApiMlflowRun("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteMlMlflowApiMlflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectDeleteMlMlflowApiMlflowRunPayload payload =
                ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload();

        final Throwable thrown = catchThrowable(() -> api.deleteMlMlflowApiMlflowRun(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMlMlflowApiMlflowModelVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = api().createMlMlflowApiMlflowModelVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createMlMlflowApiMlflowModelVersion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createMlMlflowApiMlflowModelVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createMlMlflowApiMlflowModelVersion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createMlMlflowApiMlflowModelVersion("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMlMlflowApiMlflowModelVersion_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload payload =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload();

        final Throwable thrown = catchThrowable(() -> api.createMlMlflowApiMlflowModelVersion(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMlMlflowApiMlflowModelVersionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = api().createMlMlflowApiMlflowModelVersion("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createMlMlflowApiMlflowModelVersionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createMlMlflowApiMlflowModelVersion("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMlMlflowApiMlflowModelVersionWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createMlMlflowApiMlflowModelVersion(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGetDownloadUri_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowGetDownload.class, "ml-mlflow-get-download.json")));

        final GitLabMlMlflowGetDownload result = api().getMlMlflowApiMlflowModelVersionsGetDownloadUri(
                        "group/sub/project",
                        GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter.of("name", 1));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetDownload());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGetDownloadUri_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMlMlflowApiMlflowModelVersionsGetDownloadUri(
                        "group/sub/project",
                        GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter.of("name", 1)));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGetDownloadUri_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowGetDownload.class, "ml-mlflow-get-download.json")));

        api().getMlMlflowApiMlflowModelVersionsGetDownloadUri(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("name", "name");
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGetDownloadUri_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowModelVersionsGetDownloadUri("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowModelVersionsGetDownloadUri_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter filter =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter.of("name", 1);

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowModelVersionsGetDownloadUri(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = api().getMlMlflowApiMlflowModelVersionsGet(
                        "group/sub/project",
                        GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter.of("name", "version"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMlMlflowApiMlflowModelVersionsGet(
                        "group/sub/project",
                        GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter.of("name", "version")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGet_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        api().getMlMlflowApiMlflowModelVersionsGet(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowModelVersionsGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("name", "name");
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGet_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowModelVersionsGet("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowModelVersionsGet_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter.of("name", "version");

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowModelVersionsGet(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateMlMlflowApiMlflowModelVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = api().updateMlMlflowApiMlflowModelVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowModelVersionPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateMlMlflowApiMlflowModelVersion_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateMlMlflowApiMlflowModelVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowModelVersionPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void updateMlMlflowApiMlflowModelVersion_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateMlMlflowApiMlflowModelVersion("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateMlMlflowApiMlflowModelVersion_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdateMlMlflowApiMlflowModelVersionPayload payload =
                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowModelVersionPayload();

        final Throwable thrown = catchThrowable(() -> api.updateMlMlflowApiMlflowModelVersion(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateMlMlflowApiMlflowModelVersionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = api().updateMlMlflowApiMlflowModelVersion("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateMlMlflowApiMlflowModelVersionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateMlMlflowApiMlflowModelVersion("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateMlMlflowApiMlflowModelVersionWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateMlMlflowApiMlflowModelVersion(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowMetricsGetHistory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetMetricHistory.class, "ml-mlflow-get-metric-history.json")));

        final GitLabMlMlflowGetMetricHistory result = api().getMlMlflowApiMlflowMetricsGetHistory(
                        "group/sub/project",
                        GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter.of("run_id", "metric_key"));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetMetricHistory());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("run_id", "run_id");
        });
    }

    @Test
    void getMlMlflowApiMlflowMetricsGetHistory_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMlMlflowApiMlflowMetricsGetHistory(
                        "group/sub/project",
                        GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter.of("run_id", "metric_key")));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowMetricsGetHistory_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowGetMetricHistory.class, "ml-mlflow-get-metric-history.json")));

        api().getMlMlflowApiMlflowMetricsGetHistory(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowMetricsGetHistoryFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("max_results", "1");
    }

    @Test
    void getMlMlflowApiMlflowMetricsGetHistory_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowMetricsGetHistory("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowMetricsGetHistory_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter filter =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter.of("run_id", "metric_key");

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowMetricsGetHistory(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowGetExperiment.class, "ml-mlflow-get-experiment.json")));

        final GitLabMlMlflowGetExperiment result = api().getMlMlflowApiMlflowExperimentsGet("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetExperiment());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMlMlflowApiMlflowExperimentsGet("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGet_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowGetExperiment.class, "ml-mlflow-get-experiment.json")));

        api().getMlMlflowApiMlflowExperimentsGet(
                        "group/sub/project", ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowExperimentsGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("experiment_id", "experiment_id");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGet_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowExperimentsGet("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowExperimentsGet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowExperimentsGet(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGetByName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowGetExperiment.class, "ml-mlflow-get-experiment.json")));

        final GitLabMlMlflowGetExperiment result = api().getMlMlflowApiMlflowExperimentsGetByName("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetExperiment());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get-by-name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGetByName_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getMlMlflowApiMlflowExperimentsGetByName("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGetByName_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowGetExperiment.class, "ml-mlflow-get-experiment.json")));

        api().getMlMlflowApiMlflowExperimentsGetByName(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowExperimentsGetByNameFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("experiment_name", "experiment_name");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGetByName_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowExperimentsGetByName("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowExperimentsGetByName_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowExperimentsGetByName(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMlMlflowApiMlflowExperimentsList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowListExperiment.class, "ml-mlflow-list-experiment.json")));

        final GitLabMlMlflowListExperiment result = api().getMlMlflowApiMlflowExperimentsList("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowListExperiment());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMlMlflowApiMlflowExperimentsList_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getMlMlflowApiMlflowExperimentsList("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getMlMlflowApiMlflowExperimentsList_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabMlMlflowListExperiment.class, "ml-mlflow-list-experiment.json")));

        api().getMlMlflowApiMlflowExperimentsList(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectGetMlMlflowApiMlflowExperimentsListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("max_results", "1");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsList_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getMlMlflowApiMlflowExperimentsList("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMlMlflowApiMlflowExperimentsList_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMlMlflowApiMlflowExperimentsList(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void searchMlMlflowApiMlflowExperiment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowSearchExperiments.class, "ml-mlflow-search-experiments.json")));

        final GitLabMlMlflowSearchExperiments result = api().searchMlMlflowApiMlflowExperiment(
                        "group/sub/project", ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowSearchExperiments());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"max_results\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void searchMlMlflowApiMlflowExperiment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().searchMlMlflowApiMlflowExperiment(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void searchMlMlflowApiMlflowExperiment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.searchMlMlflowApiMlflowExperiment("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void searchMlMlflowApiMlflowExperiment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectSearchMlMlflowApiMlflowExperimentPayload payload =
                ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload();

        final Throwable thrown = catchThrowable(() -> api.searchMlMlflowApiMlflowExperiment(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void searchMlMlflowApiMlflowExperimentWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabMlMlflowSearchExperiments.class, "ml-mlflow-search-experiments.json")));

        final GitLabMlMlflowSearchExperiments result = api().searchMlMlflowApiMlflowExperiment("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowSearchExperiments());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void searchMlMlflowApiMlflowExperimentWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().searchMlMlflowApiMlflowExperiment("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void searchMlMlflowApiMlflowExperimentWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.searchMlMlflowApiMlflowExperiment(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createMlMlflowApiMlflowExperiment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabMlMlflowNewExperiment.class, "ml-mlflow-new-experiment.json")));

        final GitLabMlMlflowNewExperiment result = api().createMlMlflowApiMlflowExperiment(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowNewExperiment());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/create");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createMlMlflowApiMlflowExperiment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createMlMlflowApiMlflowExperiment(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createMlMlflowApiMlflowExperiment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createMlMlflowApiMlflowExperiment("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createMlMlflowApiMlflowExperiment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateMlMlflowApiMlflowExperimentPayload payload =
                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload();

        final Throwable thrown = catchThrowable(() -> api.createMlMlflowApiMlflowExperiment(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setExperimentTagMlMlflowApiMlflowExperiment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setExperimentTagMlMlflowApiMlflowExperiment(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/set-experiment-tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"experiment_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setExperimentTagMlMlflowApiMlflowExperiment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setExperimentTagMlMlflowApiMlflowExperiment(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void setExperimentTagMlMlflowApiMlflowExperiment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setExperimentTagMlMlflowApiMlflowExperiment("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setExperimentTagMlMlflowApiMlflowExperiment_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectSetExperimentTagMlMlflowApiMlflowExperimentPayload payload =
                ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload();

        final Throwable thrown = catchThrowable(() -> api.setExperimentTagMlMlflowApiMlflowExperiment(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteMlMlflowApiMlflowExperiment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteMlMlflowApiMlflowExperiment(
                        "group/sub/project", ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/delete");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"experiment_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deleteMlMlflowApiMlflowExperiment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteMlMlflowApiMlflowExperiment(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteMlMlflowApiMlflowExperiment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteMlMlflowApiMlflowExperiment("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteMlMlflowApiMlflowExperiment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectDeleteMlMlflowApiMlflowExperimentPayload payload =
                ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload();

        final Throwable thrown = catchThrowable(() -> api.deleteMlMlflowApiMlflowExperiment(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryStorageMoves_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabProjectRepositoryStorageMove.class,
                                        "project-repository-storage-move.json")
                                + "]"));

        final GitLabPage<GitLabProjectRepositoryStorageMove> page =
                api().listRepositoryStorageMoves("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.projectRepositoryStorageMove());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepositoryStorageMoves_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabProjectRepositoryStorageMove.class,
                                        "project-repository-storage-move.json")
                                + "]"));

        final GitLabPage<GitLabProjectRepositoryStorageMove> page =
                api().listRepositoryStorageMoves("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.projectRepositoryStorageMove());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepositoryStorageMoves_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryStorageMoves("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryStorageMoves_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listRepositoryStorageMoves("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryStorageMoves_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryStorageMoves(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectRepositoryStorageMove.class, "project-repository-storage-move.json")));

        final GitLabProjectRepositoryStorageMove result = api().createRepositoryStorageMove(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateRepositoryStorageMovePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.projectRepositoryStorageMove());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"destination_storage_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryStorageMove_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryStorageMove(
                        "group/sub/project", ProjectsCatalogFixtures.projectCreateRepositoryStorageMovePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createRepositoryStorageMove_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryStorageMove("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryStorageMove_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectCreateRepositoryStorageMovePayload payload =
                ProjectsCatalogFixtures.projectCreateRepositoryStorageMovePayload();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryStorageMove(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectRepositoryStorageMove.class, "project-repository-storage-move.json")));

        final GitLabProjectRepositoryStorageMove result = api().createRepositoryStorageMove("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.projectRepositoryStorageMove());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryStorageMove("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryStorageMoveWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryStorageMove(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectRepositoryStorageMove.class, "project-repository-storage-move.json")));

        final Optional<GitLabProjectRepositoryStorageMove> result =
                api().getRepositoryStorageMove("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.projectRepositoryStorageMove());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryStorageMove_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabProjectRepositoryStorageMove> result =
                api().getRepositoryStorageMove("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryStorageMove_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryStorageMove(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restore_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = api().restore("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/restore");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restore_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().restore("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void restore_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.restore(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabProjectWithAccess.class, "project-with-access.json") + "]"));

        final GitLabPage<GitLabProjectWithAccess> page = api().list();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectWithAccess());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/projects");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabProjectWithAccess.class, "project-with-access.json") + "]"));

        final GitLabPage<GitLabProjectWithAccess> page = api().list(ProjectsCatalogFixtures.projectListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectWithAccess());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/projects");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("archived", "true");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabProjectWithAccess.class, "project-with-access.json") + "]"));

        final GitLabPage<GitLabProjectWithAccess> page = api().list(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectWithAccess());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/projects");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabProjectWithAccess.class, "project-with-access.json") + "]"));

        final GitLabPage<GitLabProjectWithAccess> page =
                api().list(ProjectsCatalogFixtures.projectListFilter(), GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.projectWithAccess());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/projects");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("archived", "true");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list((GitLabProjectListFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list((GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = api().create(ProjectsCatalogFixtures.projectCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().create(ProjectsCatalogFixtures.projectCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create((GitLabProjectCreatePayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result =
                api().create(MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void createWithForm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().create(MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = api().create();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().create());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result =
                api().createUser(3_000_000_000L, ProjectsCatalogFixtures.projectCreateUserPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects/user/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createUser(3_000_000_000L, ProjectsCatalogFixtures.projectCreateUserPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createUser(3_000_000_000L, (GitLabProjectCreateUserPayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createUserWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = api().createUser(
                        3_000_000_000L,
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects/user/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void createUserWithForm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createUser(
                        3_000_000_000L,
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void listShareLocations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final List<GitLabPublicGroupDetails> result = api().listShareLocations(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/3000000000/share_locations");
        });
    }

    @Test
    void listShareLocations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listShareLocations(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectWithAccessAndCatalog.class, "project-with-access-and-catalog.json")));

        final Optional<GitLabProjectWithAccessAndCatalog> result = api().get("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectWithAccessAndCatalog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabProjectWithAccessAndCatalog> result = api().get("group/sub/project");

        assertThat(result).isEmpty();
    }

    @Test
    void get_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabProjectWithAccessAndCatalog.class, "project-with-access-and-catalog.json")));

        api().get("group/sub/project", ProjectsCatalogFixtures.projectGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("statistics", "true");
    }

    @Test
    void get_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectWithCatalog.class, "project-with-catalog.json")));

        final GitLabProjectWithCatalog result =
                api().update("group/sub/project", ProjectsCatalogFixtures.projectUpdatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectWithCatalog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().update("group/sub/project", ProjectsCatalogFixtures.projectUpdatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void update_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.update("group/sub/project", (GitLabProjectUpdatePayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void update_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectUpdatePayload payload = ProjectsCatalogFixtures.projectUpdatePayload();

        final Throwable thrown = catchThrowable(() -> api.update(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectWithCatalog.class, "project-with-catalog.json")));

        final GitLabProjectWithCatalog result = api().update(
                        "group/sub/project",
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectWithCatalog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void updateWithForm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update(
                        "group/sub/project",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWithForm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.update(value, form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectWithCatalog.class, "project-with-catalog.json")));

        final GitLabProjectWithCatalog result = api().update("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectWithCatalog());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().delete("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.delete(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPagesAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPagesAccess("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/pages_access");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPagesAccess_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callPagesAccess("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPagesAccess_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callPagesAccess(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void archive_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = api().archive("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/archive");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void archive_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().archive("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void archive_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.archive(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unarchive_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = api().unarchive("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/unarchive");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unarchive_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unarchive("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unarchive_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unarchive(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getLanguages_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "{\"alpha\":1.5}"));

        final Map<String, Double> result = api().getLanguages("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsOnly(Map.entry("alpha", 1.5));
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/languages");
        });
    }

    @Test
    void getLanguages_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getLanguages("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getLanguages_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getLanguages(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void share_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabProjectGroupLink.class, "project-group-link.json")));

        final GitLabProjectGroupLink result =
                api().share("group/sub/project", ProjectsCatalogFixtures.projectSharePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectGroupLink());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/share");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"group_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void share_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().share("group/sub/project", ProjectsCatalogFixtures.projectSharePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void share_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.share("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void share_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectSharePayload payload = ProjectsCatalogFixtures.projectSharePayload();

        final Throwable thrown = catchThrowable(() -> api.share(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteShare_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteShare("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/share/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteShare_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteShare("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteShare_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteShare(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createImportProjectMember_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createImportProjectMember("group/sub/project", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/import_project_members/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createImportProjectMember_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createImportProjectMember("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createImportProjectMember_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createImportProjectMember(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsers_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]"));

        final GitLabPage<GitLabUserBasic> page = api().listUsers("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.userBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/users");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listUsers_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]"));

        final GitLabPage<GitLabUserBasic> page =
                api().listUsers("group/sub/project", ProjectsCatalogFixtures.projectListUsersFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.userBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/users");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("search", "search");
        });
    }

    @Test
    void listUsers_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]"));

        final GitLabPage<GitLabUserBasic> page = api().listUsers("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.userBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/users");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listUsers_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]"));

        final GitLabPage<GitLabUserBasic> page = api().listUsers(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectListUsersFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.userBasic());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/users");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("search", "search");
        });
    }

    @Test
    void listUsers_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listUsers("group/sub/project", (GitLabProjectListUsersFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsers_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsers("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsers_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listUsers("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listUsers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsers(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGroups_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page = api().listGroups("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listGroups_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page =
                api().listGroups("group/sub/project", ProjectsCatalogFixtures.projectListGroupsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("search", "search");
        });
    }

    @Test
    void listGroups_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page =
                api().listGroups("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listGroups_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page = api().listGroups(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectListGroupsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("search", "search");
        });
    }

    @Test
    void listGroups_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listGroups("group/sub/project", (GitLabProjectListGroupsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGroups_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGroups("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGroups_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listGroups("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listGroups_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGroups(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInvitedGroups_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page = api().listInvitedGroups("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/invited_groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listInvitedGroups_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page =
                api().listInvitedGroups("group/sub/project", ProjectsCatalogFixtures.projectListInvitedGroupsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/invited_groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("relation", "direct");
        });
    }

    @Test
    void listInvitedGroups_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page =
                api().listInvitedGroups("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/invited_groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listInvitedGroups_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page = api().listInvitedGroups(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectListInvitedGroupsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/invited_groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("relation", "direct");
        });
    }

    @Test
    void listInvitedGroups_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listInvitedGroups("group/sub/project", (GitLabProjectListInvitedGroupsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInvitedGroups_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listInvitedGroups("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInvitedGroups_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listInvitedGroups("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listInvitedGroups_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInvitedGroups(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void housekeeping_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().housekeeping("group/sub/project", ProjectsCatalogFixtures.projectHousekeepingPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/housekeeping");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"task\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void housekeeping_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().housekeeping("group/sub/project", ProjectsCatalogFixtures.projectHousekeepingPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void housekeeping_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.housekeeping("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void housekeeping_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectHousekeepingPayload payload = ProjectsCatalogFixtures.projectHousekeepingPayload();

        final Throwable thrown = catchThrowable(() -> api.housekeeping(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void housekeepingWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().housekeeping("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/housekeeping");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void housekeepingWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().housekeeping("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void housekeepingWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.housekeeping(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repositorySize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().repositorySize("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/repository_size");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void repositorySize_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().repositorySize("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void repositorySize_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repositorySize(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTransfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabNamespaceTransferStatus.class, "namespace-transfer-status.json")));

        final GitLabNamespaceTransferStatus result = api().getTransfer("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.namespaceTransferStatus());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/transfer");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getTransfer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getTransfer("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTransfer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTransfer(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void transfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result =
                api().transfer("group/sub/project", ProjectsCatalogFixtures.projectTransferPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/transfer");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"namespace\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void transfer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().transfer("group/sub/project", ProjectsCatalogFixtures.projectTransferPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void transfer_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.transfer("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void transfer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectTransferPayload payload = ProjectsCatalogFixtures.projectTransferPayload();

        final Throwable thrown = catchThrowable(() -> api.transfer(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTransferLocations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page = api().listTransferLocations("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/transfer_locations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listTransferLocations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page = api().listTransferLocations(
                        "group/sub/project", ProjectsCatalogFixtures.projectListTransferLocationsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/transfer_locations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("search", "search");
        });
    }

    @Test
    void listTransferLocations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page =
                api().listTransferLocations("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/transfer_locations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listTransferLocations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final GitLabPage<GitLabPublicGroupDetails> page = api().listTransferLocations(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectListTransferLocationsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/transfer_locations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("search", "search");
        });
    }

    @Test
    void listTransferLocations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listTransferLocations("group/sub/project", (GitLabProjectListTransferLocationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTransferLocations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listTransferLocations("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTransferLocations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listTransferLocations("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listTransferLocations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTransferLocations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getStorage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabProjectRepositoryStorage.class, "project-repository-storage.json")));

        final GitLabProjectRepositoryStorage result = api().getStorage("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectRepositoryStorage());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/storage");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getStorage_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getStorage("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getStorage_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStorage(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAuditEvents_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAuditEvents("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listAuditEvents_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listAuditEvents("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAuditEvents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]"));

        final GitLabPage<GitLabAuditEvent> page = api().listAuditEvents("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/audit_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAuditEvents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]"));

        final GitLabPage<GitLabAuditEvent> page =
                api().listAuditEvents("group/sub/project", ProjectsCatalogFixtures.projectListAuditEventsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/audit_events");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("created_after", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listAuditEvents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]"));

        final GitLabPage<GitLabAuditEvent> page =
                api().listAuditEvents("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/audit_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAuditEvents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]"));

        final GitLabPage<GitLabAuditEvent> page = api().listAuditEvents(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectListAuditEventsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/audit_events");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("created_after", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listAuditEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAuditEvents("group/sub/project", (GitLabProjectListAuditEventsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAuditEvents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAuditEvents("group/sub/project", (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAuditEvents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAuditEvents(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAuditEvent_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getAuditEvent("group/sub/project", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getAuditEvent_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectApi lowTier = new GitLabProjectApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getAuditEvent("group/sub/project", 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAuditEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabAuditEvent.class, "audit-event.json")));

        final Optional<GitLabAuditEvent> result = api().getAuditEvent("group/sub/project", 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.auditEvent());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/audit_events/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAuditEvent_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabAuditEvent> result = api().getAuditEvent("group/sub/project", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAuditEvent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAuditEvent(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnapshot_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getSnapshot("group/sub/project", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/x-tar, */*;q=0.1");
        });
    }

    @Test
    void getSnapshot_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getSnapshot("group/sub/project", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/x-tar, */*;q=0.1");
        });
    }

    @Test
    void getSnapshot_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getSnapshot("group/sub/project", null, out));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnapshot_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getSnapshot(value, out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void remoteImport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectImportStatus.class, "project-import-status.json")));

        final GitLabProjectImportStatus result = api().remoteImport(
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects/remote-import");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void remoteImport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().remoteImport(
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void authorizeImportRelation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorizeImportRelation();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/import-relation/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorizeImportRelation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorizeImportRelation());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void importRelation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabRelationImportTracker.class, "relation-import-tracker.json")));

        final GitLabRelationImportTracker result = api().importRelation(
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.relationImportTracker());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects/import-relation");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void importRelation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().importRelation(
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void listRelationImports_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabRelationImportTracker.class, "relation-import-tracker.json")
                                + "]"));

        final List<GitLabRelationImportTracker> result = api().listRelationImports("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ProjectsCatalogFixtures.relationImportTracker());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/relation-imports");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRelationImports_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRelationImports(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void remoteImportS3_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabProjectImportStatus.class, "project-import-status.json")));

        final GitLabProjectImportStatus result = api().remoteImportS3(
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/projects/remote-import-s3");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void remoteImportS3_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().remoteImportS3(
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getAvatar_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getAvatar("group/sub/project", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void getAvatar_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getAvatar("group/sub/project", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAvatar_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getAvatar(value, out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCiConfig_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = api().createCiConfig("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/create_ci_config");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createCiConfig_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createCiConfig("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCiConfig_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCiConfig(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createGithubWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createGithubWebhook(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/3000000000/github/webhooks");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createGithubWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createGithubWebhook(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pipelineTrigger_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result =
                api().pipelineTrigger("group/sub/project", ProjectsCatalogFixtures.projectPipelineTriggerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/trigger/pipeline");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pipelineTrigger_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().pipelineTrigger("group/sub/project", ProjectsCatalogFixtures.projectPipelineTriggerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pipelineTrigger_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pipelineTrigger("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pipelineTrigger_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectPipelineTriggerPayload payload = ProjectsCatalogFixtures.projectPipelineTriggerPayload();

        final Throwable thrown = catchThrowable(() -> api.pipelineTrigger(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pipelineRefTrigger_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result = api().pipelineRefTrigger(
                        "group/sub/project", "ref", ProjectsCatalogFixtures.projectPipelineRefTriggerPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/ref/ref/trigger/pipeline");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pipelineRefTrigger_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pipelineRefTrigger(
                        "group/sub/project", "ref", ProjectsCatalogFixtures.projectPipelineRefTriggerPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pipelineRefTrigger_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pipelineRefTrigger("group/sub/project", "ref", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pipelineRefTrigger_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectPipelineRefTriggerPayload payload =
                ProjectsCatalogFixtures.projectPipelineRefTriggerPayload();

        final Throwable thrown = catchThrowable(() -> api.pipelineRefTrigger(value, "ref", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteArtifact("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/projects/group%2Fsub%2Fproject/artifacts");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteArtifact("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteArtifact(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void publishCatalog_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabCiCatalogResourcesVersion.class, "ci-catalog-resources-version.json")));

        final GitLabCiCatalogResourcesVersion result =
                api().publishCatalog("group/sub/project", ProjectsCatalogFixtures.projectPublishCatalogPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.ciCatalogResourcesVersion());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/projects/group%2Fsub%2Fproject/catalog/publish");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"version\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void publishCatalog_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().publishCatalog("group/sub/project", ProjectsCatalogFixtures.projectPublishCatalogPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void publishCatalog_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabProjectApi api = api();

        final Throwable thrown = catchThrowable(() -> api.publishCatalog("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void publishCatalog_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectApi api = api();
        final GitLabProjectPublishCatalogPayload payload = ProjectsCatalogFixtures.projectPublishCatalogPayload();

        final Throwable thrown = catchThrowable(() -> api.publishCatalog(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
