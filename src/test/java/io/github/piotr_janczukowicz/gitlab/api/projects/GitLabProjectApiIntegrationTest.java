package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@SuppressWarnings("PMD.NcssCount")
@IntegrationTest
class GitLabProjectApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void statusComplianceExternalControl_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/compliance_external_controls/3000000000/status",
                GitLabApiStubSupport.noContent());

        run(api -> api.statusComplianceExternalControl(
                "group/sub/project",
                3_000_000_000L,
                ProjectsCatalogFixtures.projectStatusComplianceExternalControlPayload()));

        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/compliance_external_controls/3000000000/status");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/compliance_external_controls/3000000000/status",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectStatusComplianceExternalControlPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/compliance_external_controls/3000000000/status",
                "Content-Type",
                "application/json");
    }

    @Test
    void statusComplianceExternalControl_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/compliance_external_controls/3000000000/status",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.statusComplianceExternalControl(
                "group/sub/project",
                3_000_000_000L,
                ProjectsCatalogFixtures.projectStatusComplianceExternalControlPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/compliance_external_controls/3000000000/status");
    }

    @Test
    void createSecurityScansSast_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/security_scans/sast/sast_endpoint",
                GitLabApiStubSupport.noContent());

        run(api -> api.createSecurityScansSast(
                "group/sub/project", "sast_endpoint", ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/security_scans/sast/sast_endpoint");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/security_scans/sast/sast_endpoint",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/security_scans/sast/sast_endpoint",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSecurityScansSast_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/security_scans/sast/sast_endpoint",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.createSecurityScansSast(
                "group/sub/project", "sast_endpoint", ProjectsCatalogFixtures.projectCreateSecurityScansSastPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/security_scans/sast/sast_endpoint");
    }

    @Test
    void listAiAgentSessions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")
                        + "]"));

        final List<GitLabAiExternalAgentsSession> items =
                call(api -> api.listAiAgentSessions("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectsCatalogFixtures.aiExternalAgentsSession(),
                        ProjectsCatalogFixtures.aiExternalAgentsSession());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions", 2);
    }

    @Test
    void createAiAgentSession_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")));

        final GitLabAiExternalAgentsSession result = call(api -> api.createAiAgentSession(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.aiExternalAgentsSession());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions", "Content-Type", "application/json");
    }

    @Test
    void createAiAgentSession_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createAiAgentSession(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions");
    }

    @Test
    void updateAiAgentSession_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabAiExternalAgentsSession.class, "ai-external-agents-session.json")));

        final GitLabAiExternalAgentsSession result = call(api -> api.updateAiAgentSession(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.aiExternalAgentsSession());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions/3000000000",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateAiAgentSession_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.updateAiAgentSession(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/sessions/3000000000");
    }

    @Test
    void listAiAgentIdentities_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")
                        + "]"));

        final List<GitLabAiExternalAgentsIdentity> items =
                call(api -> api.listAiAgentIdentities("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectsCatalogFixtures.aiExternalAgentsIdentity(),
                        ProjectsCatalogFixtures.aiExternalAgentsIdentity());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities", 2);
    }

    @Test
    void createAiAgentIdentity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabAiExternalAgentsIdentity.class, "ai-external-agents-identity.json")));

        final GitLabAiExternalAgentsIdentity result = call(api -> api.createAiAgentIdentity(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.aiExternalAgentsIdentity());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities", "Content-Type", "application/json");
    }

    @Test
    void createAiAgentIdentity_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createAiAgentIdentity(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities");
    }

    @Test
    void deleteAiAgentIdentity_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteAiAgentIdentity("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities/3000000000");
    }

    @Test
    void deleteAiAgentIdentity_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request =
                api -> api.deleteAiAgentIdentity("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/identities/3000000000");
    }

    @Test
    void createAiAgentAuditEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/audit_events", GitLabApiStubSupport.noContent());

        run(api -> api.createAiAgentAuditEvent(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/audit_events");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/audit_events",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/audit_events",
                "Content-Type",
                "application/json");
    }

    @Test
    void createAiAgentAuditEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/audit_events", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.createAiAgentAuditEvent(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ai_agent/audit_events");
    }

    @Test
    void createDependencyListExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = call(api -> api.createDependencyListExport(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateDependencyListExportPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateDependencyListExportPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports",
                "Content-Type",
                "application/json");
    }

    @Test
    void createDependencyListExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createDependencyListExport(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateDependencyListExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void createDependencyListExportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = call(api -> api.createDependencyListExport("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void createDependencyListExportWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createDependencyListExport("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void listAnalyticsDeploymentFrequency_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabAnalyticsDeploymentFrequency.class, "analytics-deployment-frequency.json")
                        + "]"));

        final List<GitLabAnalyticsDeploymentFrequency> result = call(api -> api.listAnalyticsDeploymentFrequency(
                "group/sub/project",
                GitLabProjectListAnalyticsDeploymentFrequencyFilter.of(
                        "environment", Instant.parse("2026-01-01T00:00:00Z"))));

        assertThat(result).containsExactly(ProjectsCatalogFixtures.analyticsDeploymentFrequency());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency",
                "environment",
                "environment");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency",
                "from",
                "2026-01-01T00:00:00Z");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency", "to");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency", "interval");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/analytics/deployment_frequency");
    }

    @Test
    void listManagedLicenses_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabManagedLicense.class, "managed-license.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabManagedLicense.class, "managed-license.json") + "]"));

        final List<GitLabManagedLicense> items =
                call(api -> api.listManagedLicenses("group/sub/project").all());

        assertThat(items)
                .containsExactly(ProjectsCatalogFixtures.managedLicense(), ProjectsCatalogFixtures.managedLicense());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses", 2);
    }

    @Test
    void createManagedLicense_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabManagedLicense.class, "managed-license.json")));

        final GitLabManagedLicense result = call(api -> api.createManagedLicense(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateManagedLicensePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.managedLicense());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateManagedLicensePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses", "Content-Type", "application/json");
    }

    @Test
    void createManagedLicense_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createManagedLicense(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateManagedLicensePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses");
    }

    @Test
    void listManagedLicensesByManagedLicenseId_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabManagedLicense.class, "managed-license.json") + "]"));

        final List<GitLabManagedLicense> result =
                call(api -> api.listManagedLicensesByManagedLicenseId("group/sub/project", "managed_license_id"));

        assertThat(result).containsExactly(ProjectsCatalogFixtures.managedLicense());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
    }

    @Test
    void updateManagedLicense_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabManagedLicense.class, "managed-license.json")));

        final GitLabManagedLicense result = call(api -> api.updateManagedLicense(
                "group/sub/project",
                "managed_license_id",
                ProjectsCatalogFixtures.projectUpdateManagedLicensePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.managedLicense());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectUpdateManagedLicensePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateManagedLicense_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.updateManagedLicense(
                "group/sub/project",
                "managed_license_id",
                ProjectsCatalogFixtures.projectUpdateManagedLicensePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
    }

    @Test
    void updateManagedLicenseWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabManagedLicense.class, "managed-license.json")));

        final GitLabManagedLicense result =
                call(api -> api.updateManagedLicense("group/sub/project", "managed_license_id"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.managedLicense());
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
        HTTP.verifyAbsentBody(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
    }

    @Test
    void updateManagedLicenseWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.updateManagedLicense("group/sub/project", "managed_license_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
    }

    @Test
    void deleteManagedLicense_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteManagedLicense("group/sub/project", "managed_license_id"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
    }

    @Test
    void deleteManagedLicense_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request =
                api -> api.deleteManagedLicense("group/sub/project", "managed_license_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/managed_licenses/managed_license_id");
    }

    @Test
    void callDependencyProxyPackagesNpm_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/npm/package_name/-/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDependencyProxyPackagesNpm("group/sub/project", "package_name", "file_name"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/npm/package_name/-/file_name");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/npm/package_name/-/file_name");
    }

    @Test
    void callDependencyProxyPackagesNpm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/npm/package_name/-/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request =
                api -> api.callDependencyProxyPackagesNpm("group/sub/project", "package_name", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/npm/package_name/-/file_name");
    }

    @Test
    void getDependencyProxyPackagesMaven_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/maven/path/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getDependencyProxyPackagesMaven("group/sub/project", "path", "file_name", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/maven/path/file_name");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/maven/path/file_name");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/maven/path/file_name",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getDependencyProxyPackagesMaven_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/dependency_proxy/packages/maven/path/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written =
                call(api -> api.getDependencyProxyPackagesMaven("group/sub/project", "path", "file_name", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getApprovalSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectApprovalSettings.class, "project-approval-settings.json")));

        final GitLabProjectApprovalSettings result = call(api -> api.getApprovalSettings("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettings());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings", "target_branch");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings");
    }

    @Test
    void getApprovalSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getApprovalSettings("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings");
    }

    @Test
    void createApprovalSettingsRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectApprovalSettingRule.class, "project-approval-setting-rule.json")));

        final GitLabProjectApprovalSettingRule result = call(api -> api.createApprovalSettingsRule(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettingRule());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules",
                "Content-Type",
                "application/json");
    }

    @Test
    void createApprovalSettingsRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createApprovalSettingsRule(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules");
    }

    @Test
    void updateApprovalSettingsRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectApprovalSettingRule.class, "project-approval-setting-rule.json")));

        final GitLabProjectApprovalSettingRule result = call(api -> api.updateApprovalSettingsRule(
                "group/sub/project",
                3_000_000_000L,
                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettingRule());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateApprovalSettingsRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.updateApprovalSettingsRule(
                "group/sub/project",
                3_000_000_000L,
                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
    }

    @Test
    void updateApprovalSettingsRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectApprovalSettingRule.class, "project-approval-setting-rule.json")));

        final GitLabProjectApprovalSettingRule result =
                call(api -> api.updateApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalSettingRule());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
    }

    @Test
    void updateApprovalSettingsRuleWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.updateApprovalSettingsRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
    }

    @Test
    void deleteApprovalSettingsRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteApprovalSettingsRule("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
    }

    @Test
    void deleteApprovalSettingsRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request =
                api -> api.deleteApprovalSettingsRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/approval_settings/rules/3000000000");
    }

    @Test
    void listApprovalRules_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/approval_rules?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json") + "]"));

        final List<GitLabProjectApprovalRule> items =
                call(api -> api.listApprovalRules("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectsCatalogFixtures.projectApprovalRule(), ProjectsCatalogFixtures.projectApprovalRule());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules", 2);
    }

    @Test
    void createApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final GitLabProjectApprovalRule result = call(api -> api.createApprovalRule(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalRulePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalRule());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateApprovalRulePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules", "Content-Type", "application/json");
    }

    @Test
    void createApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api ->
                api.createApprovalRule("group/sub/project", ProjectsCatalogFixtures.projectCreateApprovalRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules");
    }

    @Test
    void getApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final Optional<GitLabProjectApprovalRule> result =
                call(api -> api.getApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(ProjectsCatalogFixtures.projectApprovalRule());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void getApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectApprovalRule> result =
                call(api -> api.getApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void updateApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final GitLabProjectApprovalRule result = call(api -> api.updateApprovalRule(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateApprovalRulePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalRule());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectUpdateApprovalRulePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.updateApprovalRule(
                "group/sub/project", 3_000_000_000L, ProjectsCatalogFixtures.projectUpdateApprovalRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectApprovalRule.class, "project-approval-rule.json")));

        final GitLabProjectApprovalRule result =
                call(api -> api.updateApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectApprovalRule());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.updateApprovalRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void deleteApprovalRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteApprovalRule("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void deleteApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.deleteApprovalRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void getMlMlflowApiMlflowArtifactsArtifacts_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowArtifactsArtifactsList.class, "ml-mlflow-artifacts-artifacts-list.json")));

        final GitLabMlMlflowArtifactsArtifactsList result =
                call(api -> api.getMlMlflowApiMlflowArtifactsArtifacts("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowArtifactsArtifactsList());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts", "path");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts");
    }

    @Test
    void getMlMlflowApiMlflowArtifactsArtifacts_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.getMlMlflowApiMlflowArtifactsArtifacts("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts");
    }

    @Test
    void callMlMlflowApiMlflowArtifactsArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts/model_version/file_path",
                GitLabApiStubSupport.noContent());

        run(api -> api.callMlMlflowApiMlflowArtifactsArtifact("group/sub/project", "model_version", "file_path"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts/model_version/file_path");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts/model_version/file_path");
    }

    @Test
    void callMlMlflowApiMlflowArtifactsArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts/model_version/file_path",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request =
                api -> api.callMlMlflowApiMlflowArtifactsArtifact("group/sub/project", "model_version", "file_path");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow-artifacts/artifacts/model_version/file_path");
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/create",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result = call(api -> api.createMlMlflowApiMlflowRegisteredModel(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/create");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/create",
                GitLabApiStubSupport.json(
                        ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/create",
                "Content-Type",
                "application/json");
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/create",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createMlMlflowApiMlflowRegisteredModel(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/create");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result =
                call(api -> api.getMlMlflowApiMlflowRegisteredModelsGet("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get", "name");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsGet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.getMlMlflowApiMlflowRegisteredModelsGet("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get");
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result = call(api -> api.updateMlMlflowApiMlflowRegisteredModel(
                "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRegisteredModelPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update",
                GitLabApiStubSupport.json(
                        ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRegisteredModelPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.updateMlMlflowApiMlflowRegisteredModel(
                "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRegisteredModelPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update");
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModelWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowGetRegisteredModel.class, "ml-mlflow-get-registered-model.json")));

        final GitLabMlMlflowGetRegisteredModel result =
                call(api -> api.updateMlMlflowApiMlflowRegisteredModel("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRegisteredModel());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update");
        HTTP.verifyAbsentBody(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update");
    }

    @Test
    void updateMlMlflowApiMlflowRegisteredModelWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.updateMlMlflowApiMlflowRegisteredModel("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/update");
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersion_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowGetLatestVersions.class, "ml-mlflow-get-latest-versions.json")));

        final GitLabMlMlflowGetLatestVersions result =
                call(api -> api.createMlMlflowApiMlflowRegisteredModelsGetLatestVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectMlflowRegisteredModelLatestVersionsPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetLatestVersions());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectMlflowRegisteredModelLatestVersionsPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.createMlMlflowApiMlflowRegisteredModelsGetLatestVersion(
                        "group/sub/project",
                        ProjectsCatalogFixtures.projectMlflowRegisteredModelLatestVersionsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions");
    }

    @Test
    void createMlMlflowApiMlflowRegisteredModelsGetLatestVersionWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowGetLatestVersions.class, "ml-mlflow-get-latest-versions.json")));

        final GitLabMlMlflowGetLatestVersions result =
                call(api -> api.createMlMlflowApiMlflowRegisteredModelsGetLatestVersion("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetLatestVersions());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions");
    }

    @Test
    void
            createMlMlflowApiMlflowRegisteredModelsGetLatestVersionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.createMlMlflowApiMlflowRegisteredModelsGetLatestVersion("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/get-latest-versions");
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowRegisteredModel.class, "ml-mlflow-registered-model.json")));

        final Optional<GitLabMlMlflowRegisteredModel> result =
                call(api -> api.deleteMlMlflowApiMlflowRegisteredModelsDelete("group/sub/project"));

        assertThat(result).contains(ProjectsCatalogFixtures.mlMlflowRegisteredModel());
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete");
        HTTP.verifyNoQueryParam(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete",
                "name");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete");
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.deleteMlMlflowApiMlflowRegisteredModelsDelete("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete");
    }

    @Test
    void deleteMlMlflowApiMlflowRegisteredModelsDelete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabMlMlflowRegisteredModel> result =
                call(api -> api.deleteMlMlflowApiMlflowRegisteredModelsDelete("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete");
        HTTP.verifyNoQueryParam(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete",
                "name");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/delete");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsSearch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowListRegisteredModels.class, "ml-mlflow-list-registered-models.json")));

        final GitLabMlMlflowListRegisteredModels result =
                call(api -> api.getMlMlflowApiMlflowRegisteredModelsSearch("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowListRegisteredModels());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search",
                "filter");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search",
                "max_results");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search",
                "order_by");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search",
                "page_token");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsSearch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.getMlMlflowApiMlflowRegisteredModelsSearch("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/search");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsAlias_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result =
                call(api -> api.getMlMlflowApiMlflowRegisteredModelsAlias("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias", "name");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias",
                "alias");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias");
    }

    @Test
    void getMlMlflowApiMlflowRegisteredModelsAlias_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.getMlMlflowApiMlflowRegisteredModelsAlias("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/registered-models/alias");
    }

    @Test
    void createMlMlflowApiMlflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/create",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetRun.class, "ml-mlflow-get-run.json")));

        final GitLabMlMlflowGetRun result = call(api -> api.createMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRun());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/create");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/create",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/create",
                "Content-Type",
                "application/json");
    }

    @Test
    void createMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/create",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/create");
    }

    @Test
    void getMlMlflowApiMlflowRunsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetRun.class, "ml-mlflow-get-run.json")));

        final GitLabMlMlflowGetRun result = call(api -> api.getMlMlflowApiMlflowRunsGet(
                "group/sub/project", GitLabProjectGetMlMlflowApiMlflowRunsGetFilter.of("run_id")));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetRun());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get", "run_id", "run_id");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get", "run_uuid");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get");
    }

    @Test
    void getMlMlflowApiMlflowRunsGet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getMlMlflowApiMlflowRunsGet(
                "group/sub/project", GitLabProjectGetMlMlflowApiMlflowRunsGetFilter.of("run_id"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/get");
    }

    @Test
    void searchMlMlflowApiMlflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/search",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowSearchRuns.class, "ml-mlflow-search-runs.json")));

        final GitLabMlMlflowSearchRuns result = call(api -> api.searchMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowSearchRuns());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/search");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/search",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/search",
                "Content-Type",
                "application/json");
    }

    @Test
    void searchMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/search",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.searchMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/search");
    }

    @Test
    void updateMlMlflowApiMlflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/update",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowUpdateRun.class, "ml-mlflow-update-run.json")));

        final GitLabMlMlflowUpdateRun result = call(api -> api.updateMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowUpdateRun());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/update");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/update",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/update",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/update",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.updateMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/update");
    }

    @Test
    void logMetricMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-metric",
                GitLabApiStubSupport.noContent());

        run(api -> api.logMetricMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-metric");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-metric",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-metric",
                "Content-Type",
                "application/json");
    }

    @Test
    void logMetricMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-metric",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.logMetricMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectLogMetricMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-metric");
    }

    @Test
    void logParameterMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-parameter",
                GitLabApiStubSupport.noContent());

        run(api -> api.logParameterMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectLogParameterMlMlflowApiMlflowRunPayload()));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-parameter");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-parameter",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectLogParameterMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-parameter",
                "Content-Type",
                "application/json");
    }

    @Test
    void logParameterMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-parameter",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.logParameterMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectLogParameterMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-parameter");
    }

    @Test
    void setTagMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/set-tag",
                GitLabApiStubSupport.noContent());

        run(api -> api.setTagMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectSetTagMlMlflowApiMlflowRunPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/set-tag");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/set-tag",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectSetTagMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/set-tag",
                "Content-Type",
                "application/json");
    }

    @Test
    void setTagMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/set-tag",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.setTagMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectSetTagMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/set-tag");
    }

    @Test
    void logBatchMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-batch",
                GitLabApiStubSupport.noContent());

        run(api -> api.logBatchMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-batch");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-batch",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-batch",
                "Content-Type",
                "application/json");
    }

    @Test
    void logBatchMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-batch",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.logBatchMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/log-batch");
    }

    @Test
    void deleteMlMlflowApiMlflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/delete",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/delete");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/delete",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/delete",
                "Content-Type",
                "application/json");
    }

    @Test
    void deleteMlMlflowApiMlflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/delete",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.deleteMlMlflowApiMlflowRun(
                "group/sub/project", ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/runs/delete");
    }

    @Test
    void createMlMlflowApiMlflowModelVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = call(api -> api.createMlMlflowApiMlflowModelVersion(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create",
                "Content-Type",
                "application/json");
    }

    @Test
    void createMlMlflowApiMlflowModelVersion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createMlMlflowApiMlflowModelVersion(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create");
    }

    @Test
    void createMlMlflowApiMlflowModelVersionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result =
                call(api -> api.createMlMlflowApiMlflowModelVersion("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create");
    }

    @Test
    void createMlMlflowApiMlflowModelVersionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.createMlMlflowApiMlflowModelVersion("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/create");
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGetDownloadUri_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetDownload.class, "ml-mlflow-get-download.json")));

        final GitLabMlMlflowGetDownload result = call(api -> api.getMlMlflowApiMlflowModelVersionsGetDownloadUri(
                "group/sub/project", GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter.of("name", 1)));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetDownload());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri",
                "name",
                "name");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri",
                "version",
                "1");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri");
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGetDownloadUri_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getMlMlflowApiMlflowModelVersionsGetDownloadUri(
                "group/sub/project", GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter.of("name", 1));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get-download-uri");
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = call(api -> api.getMlMlflowApiMlflowModelVersionsGet(
                "group/sub/project", GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter.of("name", "version")));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get",
                "name",
                "name");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get",
                "version",
                "version");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get");
    }

    @Test
    void getMlMlflowApiMlflowModelVersionsGet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getMlMlflowApiMlflowModelVersionsGet(
                "group/sub/project", GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter.of("name", "version"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/get");
    }

    @Test
    void updateMlMlflowApiMlflowModelVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result = call(api -> api.updateMlMlflowApiMlflowModelVersion(
                "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowModelVersionPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowModelVersionPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateMlMlflowApiMlflowModelVersion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.updateMlMlflowApiMlflowModelVersion(
                "group/sub/project", ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowModelVersionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update");
    }

    @Test
    void updateMlMlflowApiMlflowModelVersionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetModelVersion.class, "ml-mlflow-get-model-version.json")));

        final GitLabMlMlflowGetModelVersion result =
                call(api -> api.updateMlMlflowApiMlflowModelVersion("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetModelVersion());
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update");
        HTTP.verifyAbsentBody(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update");
    }

    @Test
    void updateMlMlflowApiMlflowModelVersionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.updateMlMlflowApiMlflowModelVersion("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/model-versions/update");
    }

    @Test
    void getMlMlflowApiMlflowMetricsGetHistory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowGetMetricHistory.class, "ml-mlflow-get-metric-history.json")));

        final GitLabMlMlflowGetMetricHistory result = call(api -> api.getMlMlflowApiMlflowMetricsGetHistory(
                "group/sub/project",
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter.of("run_id", "metric_key")));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetMetricHistory());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history",
                "run_id",
                "run_id");
        HTTP.verifyQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history",
                "metric_key",
                "metric_key");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history",
                "max_results");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history",
                "page_token");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history");
    }

    @Test
    void getMlMlflowApiMlflowMetricsGetHistory_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getMlMlflowApiMlflowMetricsGetHistory(
                "group/sub/project",
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter.of("run_id", "metric_key"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/metrics/get-history");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetExperiment.class, "ml-mlflow-get-experiment.json")));

        final GitLabMlMlflowGetExperiment result =
                call(api -> api.getMlMlflowApiMlflowExperimentsGet("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetExperiment());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get",
                "experiment_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.getMlMlflowApiMlflowExperimentsGet("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGetByName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get-by-name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowGetExperiment.class, "ml-mlflow-get-experiment.json")));

        final GitLabMlMlflowGetExperiment result =
                call(api -> api.getMlMlflowApiMlflowExperimentsGetByName("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowGetExperiment());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get-by-name");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get-by-name",
                "experiment_name");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get-by-name");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsGetByName_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get-by-name",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.getMlMlflowApiMlflowExperimentsGetByName("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/get-by-name");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowListExperiment.class, "ml-mlflow-list-experiment.json")));

        final GitLabMlMlflowListExperiment result =
                call(api -> api.getMlMlflowApiMlflowExperimentsList("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowListExperiment());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list", "max_results");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list", "page_token");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list");
    }

    @Test
    void getMlMlflowApiMlflowExperimentsList_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.getMlMlflowApiMlflowExperimentsList("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/list");
    }

    @Test
    void searchMlMlflowApiMlflowExperiment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowSearchExperiments.class, "ml-mlflow-search-experiments.json")));

        final GitLabMlMlflowSearchExperiments result = call(api -> api.searchMlMlflowApiMlflowExperiment(
                "group/sub/project", ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowSearchExperiments());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search",
                "Content-Type",
                "application/json");
    }

    @Test
    void searchMlMlflowApiMlflowExperiment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.searchMlMlflowApiMlflowExperiment(
                "group/sub/project", ProjectsCatalogFixtures.projectSearchMlMlflowApiMlflowExperimentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search");
    }

    @Test
    void searchMlMlflowApiMlflowExperimentWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabMlMlflowSearchExperiments.class, "ml-mlflow-search-experiments.json")));

        final GitLabMlMlflowSearchExperiments result =
                call(api -> api.searchMlMlflowApiMlflowExperiment("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowSearchExperiments());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search");
    }

    @Test
    void searchMlMlflowApiMlflowExperimentWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.searchMlMlflowApiMlflowExperiment("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/search");
    }

    @Test
    void createMlMlflowApiMlflowExperiment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/create",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabMlMlflowNewExperiment.class, "ml-mlflow-new-experiment.json")));

        final GitLabMlMlflowNewExperiment result = call(api -> api.createMlMlflowApiMlflowExperiment(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.mlMlflowNewExperiment());
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/create");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/create",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/create",
                "Content-Type",
                "application/json");
    }

    @Test
    void createMlMlflowApiMlflowExperiment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/create",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createMlMlflowApiMlflowExperiment(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/create");
    }

    @Test
    void setExperimentTagMlMlflowApiMlflowExperiment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/set-experiment-tag",
                GitLabApiStubSupport.noContent());

        run(api -> api.setExperimentTagMlMlflowApiMlflowExperiment(
                "group/sub/project",
                ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload()));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/set-experiment-tag");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/set-experiment-tag",
                GitLabApiStubSupport.json(
                        ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/set-experiment-tag",
                "Content-Type",
                "application/json");
    }

    @Test
    void setExperimentTagMlMlflowApiMlflowExperiment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/set-experiment-tag",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.setExperimentTagMlMlflowApiMlflowExperiment(
                "group/sub/project",
                ProjectsCatalogFixtures.projectSetExperimentTagMlMlflowApiMlflowExperimentPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/set-experiment-tag");
    }

    @Test
    void deleteMlMlflowApiMlflowExperiment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/delete",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteMlMlflowApiMlflowExperiment(
                "group/sub/project", ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload()));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/delete");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/delete",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/delete",
                "Content-Type",
                "application/json");
    }

    @Test
    void deleteMlMlflowApiMlflowExperiment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/delete",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.deleteMlMlflowApiMlflowExperiment(
                "group/sub/project", ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/ml/mlflow/api/2.0/mlflow/experiments/delete");
    }

    @Test
    void listRepositoryStorageMoves_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabProjectRepositoryStorageMove.class,
                                        "project-repository-storage-move.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabProjectRepositoryStorageMove.class, "project-repository-storage-move.json")
                        + "]"));

        final List<GitLabProjectRepositoryStorageMove> items =
                call(api -> api.listRepositoryStorageMoves("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.projectRepositoryStorageMove(),
                        CommonCatalogFixtures.projectRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves", 2);
    }

    @Test
    void createRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectRepositoryStorageMove.class, "project-repository-storage-move.json")));

        final GitLabProjectRepositoryStorageMove result = call(api -> api.createRepositoryStorageMove(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateRepositoryStorageMovePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectRepositoryStorageMove());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateRepositoryStorageMovePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryStorageMove_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createRepositoryStorageMove(
                "group/sub/project", ProjectsCatalogFixtures.projectCreateRepositoryStorageMovePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectRepositoryStorageMove.class, "project-repository-storage-move.json")));

        final GitLabProjectRepositoryStorageMove result =
                call(api -> api.createRepositoryStorageMove("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectRepositoryStorageMove());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.createRepositoryStorageMove("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void getRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectRepositoryStorageMove.class, "project-repository-storage-move.json")));

        final Optional<GitLabProjectRepositoryStorageMove> result =
                call(api -> api.getRepositoryStorageMove("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.projectRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
    }

    @Test
    void getRepositoryStorageMove_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectRepositoryStorageMove> result =
                call(api -> api.getRepositoryStorageMove("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
    }

    @Test
    void restore_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/restore",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.restore("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/restore");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/restore");
    }

    @Test
    void restore_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/restore", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.restore("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/restore");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabProjectWithAccess.class, "project-with-access.json") + "]")
                        .header("Link", "<" + base + "/api/v4/projects?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabProjectWithAccess.class, "project-with-access.json") + "]"));

        final List<GitLabProjectWithAccess> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(
                        ProjectsCatalogFixtures.projectWithAccess(), ProjectsCatalogFixtures.projectWithAccess());
        HTTP.verifyRequested(GET, "/api/v4/projects", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.create(ProjectsCatalogFixtures.projectCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects");
        HTTP.verifyBody(
                POST, "/api/v4/projects", GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.create(ProjectsCatalogFixtures.projectCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects");
    }

    @Test
    void createWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api ->
                api.create(MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects");
    }

    @Test
    void createWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api ->
                api.create(MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects");
    }

    @Test
    void createWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(GitLabProjectApi::create);

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects");
    }

    @Test
    void createWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = GitLabProjectApi::create;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects");
    }

    @Test
    void createUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/user/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result =
                call(api -> api.createUser(3_000_000_000L, ProjectsCatalogFixtures.projectCreateUserPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/user/3000000000");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/user/3000000000",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectCreateUserPayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/user/3000000000", "Content-Type", "application/json");
    }

    @Test
    void createUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/user/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.createUser(3_000_000_000L, ProjectsCatalogFixtures.projectCreateUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/user/3000000000");
    }

    @Test
    void createUserWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/user/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.createUser(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/user/3000000000");
    }

    @Test
    void createUserWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/user/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createUser(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/user/3000000000");
    }

    @Test
    void listShareLocations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/3000000000/share_locations",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final List<GitLabPublicGroupDetails> result = call(api -> api.listShareLocations(3_000_000_000L));

        assertThat(result).containsExactly(ProjectsCatalogFixtures.publicGroupDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/3000000000/share_locations");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/3000000000/share_locations", "search");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/3000000000/share_locations");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabProjectWithAccessAndCatalog.class, "project-with-access-and-catalog.json")));

        final Optional<GitLabProjectWithAccessAndCatalog> result = call(api -> api.get("group/sub/project"));

        assertThat(result).contains(ProjectsCatalogFixtures.projectWithAccessAndCatalog());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject", "statistics");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject", "with_custom_attributes");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject", "custom_attributes");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject", "license");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectWithAccessAndCatalog> result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectWithCatalog.class, "project-with-catalog.json")));

        final GitLabProjectWithCatalog result =
                call(api -> api.update("group/sub/project", ProjectsCatalogFixtures.projectUpdatePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectWithCatalog());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/projects/group%2Fsub%2Fproject", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.update("group/sub/project", ProjectsCatalogFixtures.projectUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectWithCatalog.class, "project-with-catalog.json")));

        final GitLabProjectWithCatalog result = call(api -> api.update(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectWithCatalog());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.update(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectWithCatalog.class, "project-with-catalog.json")));

        final GitLabProjectWithCatalog result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectWithCatalog());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.delete("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject");
    }

    @Test
    void callPagesAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages_access", GitLabApiStubSupport.noContent());

        run(api -> api.callPagesAccess("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages_access");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages_access");
    }

    @Test
    void callPagesAccess_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages_access", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.callPagesAccess("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/pages_access");
    }

    @Test
    void archive_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/archive",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.archive("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/archive");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/archive");
    }

    @Test
    void archive_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/archive", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.archive("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/archive");
    }

    @Test
    void unarchive_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/unarchive",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result = call(api -> api.unarchive("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/unarchive");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/unarchive");
    }

    @Test
    void unarchive_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/unarchive", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.unarchive("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/unarchive");
    }

    @Test
    void getLanguages_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/languages",
                GitLabApiStubSupport.okJson("{\"alpha\":1.5}"));

        final Map<String, Double> result = call(api -> api.getLanguages("group/sub/project"));

        assertThat(result).containsOnly(Map.entry("alpha", 1.5));
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/languages");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/languages");
    }

    @Test
    void getLanguages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/languages", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getLanguages("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/languages");
    }

    @Test
    void share_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/share",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectGroupLink.class, "project-group-link.json")));

        final GitLabProjectGroupLink result =
                call(api -> api.share("group/sub/project", ProjectsCatalogFixtures.projectSharePayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectGroupLink());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/share");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/share",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectSharePayload()));
        HTTP.verifyHeader(POST, "/api/v4/projects/group%2Fsub%2Fproject/share", "Content-Type", "application/json");
    }

    @Test
    void share_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/share", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.share("group/sub/project", ProjectsCatalogFixtures.projectSharePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/share");
    }

    @Test
    void deleteShare_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/share/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.deleteShare("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/share/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/share/3000000000");
    }

    @Test
    void deleteShare_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/share/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.deleteShare("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/share/3000000000");
    }

    @Test
    void createImportProjectMember_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import_project_members/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.createImportProjectMember("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/import_project_members/3000000000");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/import_project_members/3000000000");
    }

    @Test
    void createImportProjectMember_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/import_project_members/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request =
                api -> api.createImportProjectMember("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/import_project_members/3000000000");
    }

    @Test
    void listUsers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/users",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/users?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabUserBasic.class, "user-basic.json") + "]"));

        final List<GitLabUserBasic> items =
                call(api -> api.listUsers("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.userBasic(), CommonCatalogFixtures.userBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/users", 2);
    }

    @Test
    void listGroups_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/groups",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/groups?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final List<GitLabPublicGroupDetails> items =
                call(api -> api.listGroups("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectsCatalogFixtures.publicGroupDetails(), ProjectsCatalogFixtures.publicGroupDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/groups", 2);
    }

    @Test
    void listInvitedGroups_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/invited_groups",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/invited_groups?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final List<GitLabPublicGroupDetails> items =
                call(api -> api.listInvitedGroups("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectsCatalogFixtures.publicGroupDetails(), ProjectsCatalogFixtures.publicGroupDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/invited_groups", 2);
    }

    @Test
    void housekeeping_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping", GitLabApiStubSupport.noContent());

        run(api -> api.housekeeping("group/sub/project", ProjectsCatalogFixtures.projectHousekeepingPayload()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/housekeeping",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectHousekeepingPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping", "Content-Type", "application/json");
    }

    @Test
    void housekeeping_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request =
                api -> api.housekeeping("group/sub/project", ProjectsCatalogFixtures.projectHousekeepingPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping");
    }

    @Test
    void housekeepingWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping", GitLabApiStubSupport.noContent());

        run(api -> api.housekeeping("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping");
    }

    @Test
    void housekeepingWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.housekeeping("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/housekeeping");
    }

    @Test
    void repositorySize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_size", GitLabApiStubSupport.noContent());

        run(api -> api.repositorySize("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_size");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_size");
    }

    @Test
    void repositorySize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_size", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.repositorySize("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/repository_size");
    }

    @Test
    void getTransfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/transfer",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNamespaceTransferStatus.class, "namespace-transfer-status.json")));

        final GitLabNamespaceTransferStatus result = call(api -> api.getTransfer("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.namespaceTransferStatus());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/transfer");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void getTransfer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/transfer", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getTransfer("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void transfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/transfer",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabProject.class, "project.json")));

        final GitLabProject result =
                call(api -> api.transfer("group/sub/project", ProjectsCatalogFixtures.projectTransferPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/transfer");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/transfer",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectTransferPayload()));
        HTTP.verifyHeader(PUT, "/api/v4/projects/group%2Fsub%2Fproject/transfer", "Content-Type", "application/json");
    }

    @Test
    void transfer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/transfer", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.transfer("group/sub/project", ProjectsCatalogFixtures.projectTransferPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void listTransferLocations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/transfer_locations",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/transfer_locations?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPublicGroupDetails.class, "public-group-details.json") + "]"));

        final List<GitLabPublicGroupDetails> items =
                call(api -> api.listTransferLocations("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ProjectsCatalogFixtures.publicGroupDetails(), ProjectsCatalogFixtures.publicGroupDetails());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/transfer_locations", 2);
    }

    @Test
    void getStorage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/storage",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectRepositoryStorage.class, "project-repository-storage.json")));

        final GitLabProjectRepositoryStorage result = call(api -> api.getStorage("group/sub/project"));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectRepositoryStorage());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/storage");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/storage");
    }

    @Test
    void getStorage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/storage", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.getStorage("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/storage");
    }

    @Test
    void listAuditEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/audit_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/audit_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]"));

        final List<GitLabAuditEvent> items =
                call(api -> api.listAuditEvents("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.auditEvent(), CommonCatalogFixtures.auditEvent());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/audit_events", 2);
    }

    @Test
    void getAuditEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/audit_events/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAuditEvent.class, "audit-event.json")));

        final Optional<GitLabAuditEvent> result = call(api -> api.getAuditEvent("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.auditEvent());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/audit_events/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/audit_events/3000000000");
    }

    @Test
    void getAuditEvent_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/audit_events/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabAuditEvent> result = call(api -> api.getAuditEvent("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/audit_events/3000000000");
    }

    @Test
    void getSnapshot_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snapshot",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getSnapshot("group/sub/project", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/snapshot");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/snapshot", "wiki");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/snapshot");
        HTTP.verifyHeader(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/snapshot", "Accept", "application/x-tar, */*;q=0.1");
    }

    @Test
    void getSnapshot_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/snapshot",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getSnapshot("group/sub/project", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void remoteImport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/remote-import",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectImportStatus.class, "project-import-status.json")));

        final GitLabProjectImportStatus result = call(api -> api.remoteImport(
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportStatus());
        HTTP.verifyRequested(POST, "/api/v4/projects/remote-import");
    }

    @Test
    void remoteImport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/remote-import", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.remoteImport(
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/remote-import");
    }

    @Test
    void authorizeImportRelation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/import-relation/authorize", GitLabApiStubSupport.noContent());

        run(GitLabProjectApi::authorizeImportRelation);

        HTTP.verifyRequested(POST, "/api/v4/projects/import-relation/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/import-relation/authorize");
    }

    @Test
    void authorizeImportRelation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/import-relation/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = GitLabProjectApi::authorizeImportRelation;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/import-relation/authorize");
    }

    @Test
    void importRelation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/import-relation",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabRelationImportTracker.class, "relation-import-tracker.json")));

        final GitLabRelationImportTracker result = call(api -> api.importRelation(
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.relationImportTracker());
        HTTP.verifyRequested(POST, "/api/v4/projects/import-relation");
    }

    @Test
    void importRelation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/import-relation", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.importRelation(
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/import-relation");
    }

    @Test
    void listRelationImports_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/relation-imports",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabRelationImportTracker.class, "relation-import-tracker.json")
                                + "]"));

        final List<GitLabRelationImportTracker> result = call(api -> api.listRelationImports("group/sub/project"));

        assertThat(result).containsExactly(ProjectsCatalogFixtures.relationImportTracker());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/relation-imports");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/relation-imports");
    }

    @Test
    void remoteImportS3_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/remote-import-s3",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectImportStatus.class, "project-import-status.json")));

        final GitLabProjectImportStatus result = call(api -> api.remoteImportS3(
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.projectImportStatus());
        HTTP.verifyRequested(POST, "/api/v4/projects/remote-import-s3");
    }

    @Test
    void remoteImportS3_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/remote-import-s3", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.remoteImportS3(
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/remote-import-s3");
    }

    @Test
    void getAvatar_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/avatar",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getAvatar("group/sub/project", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/avatar");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/avatar");
        HTTP.verifyHeader(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/avatar", "Accept", "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getAvatar_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/avatar",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getAvatar("group/sub/project", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void createCiConfig_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/create_ci_config",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMergeRequest.class, "merge-request.json")));

        final GitLabMergeRequest result = call(api -> api.createCiConfig("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.mergeRequest());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/create_ci_config");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/create_ci_config");
    }

    @Test
    void createCiConfig_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/create_ci_config", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.createCiConfig("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/create_ci_config");
    }

    @Test
    void createGithubWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/3000000000/github/webhooks", GitLabApiStubSupport.noContent());

        run(api -> api.createGithubWebhook(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/projects/3000000000/github/webhooks");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/3000000000/github/webhooks");
    }

    @Test
    void createGithubWebhook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/3000000000/github/webhooks", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.createGithubWebhook(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/3000000000/github/webhooks");
    }

    @Test
    void pipelineTrigger_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/trigger/pipeline",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result = call(api ->
                api.pipelineTrigger("group/sub/project", ProjectsCatalogFixtures.projectPipelineTriggerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/trigger/pipeline");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/trigger/pipeline",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectPipelineTriggerPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/trigger/pipeline", "Content-Type", "application/json");
    }

    @Test
    void pipelineTrigger_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/trigger/pipeline", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api ->
                api.pipelineTrigger("group/sub/project", ProjectsCatalogFixtures.projectPipelineTriggerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/trigger/pipeline");
    }

    @Test
    void pipelineRefTrigger_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ref/ref/trigger/pipeline",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiPipeline.class, "ci-pipeline.json")));

        final GitLabCiPipeline result = call(api -> api.pipelineRefTrigger(
                "group/sub/project", "ref", ProjectsCatalogFixtures.projectPipelineRefTriggerPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciPipeline());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ref/ref/trigger/pipeline");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ref/ref/trigger/pipeline",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectPipelineRefTriggerPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ref/ref/trigger/pipeline",
                "Content-Type",
                "application/json");
    }

    @Test
    void pipelineRefTrigger_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/ref/ref/trigger/pipeline",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request = api -> api.pipelineRefTrigger(
                "group/sub/project", "ref", ProjectsCatalogFixtures.projectPipelineRefTriggerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/ref/ref/trigger/pipeline");
    }

    @Test
    void deleteArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/artifacts", GitLabApiStubSupport.noContent());

        run(api -> api.deleteArtifact("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/artifacts");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/artifacts");
    }

    @Test
    void deleteArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/artifacts", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectApi> request = api -> api.deleteArtifact("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/artifacts");
    }

    @Test
    void publishCatalog_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/catalog/publish",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabCiCatalogResourcesVersion.class, "ci-catalog-resources-version.json")));

        final GitLabCiCatalogResourcesVersion result = call(
                api -> api.publishCatalog("group/sub/project", ProjectsCatalogFixtures.projectPublishCatalogPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.ciCatalogResourcesVersion());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/catalog/publish");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/catalog/publish",
                GitLabApiStubSupport.json(ProjectsCatalogFixtures.projectPublishCatalogPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/catalog/publish", "Content-Type", "application/json");
    }

    @Test
    void publishCatalog_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/catalog/publish", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectApi, Object> request =
                api -> api.publishCatalog("group/sub/project", ProjectsCatalogFixtures.projectPublishCatalogPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/catalog/publish");
    }
}
