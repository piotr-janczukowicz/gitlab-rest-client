package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVulnerability;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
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
class GitLabVulnerabilitiesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabVulnerabilitiesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabVulnerabilitiesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabVulnerabilitiesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabVulnerabilitiesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createSecurityProjectsVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = call(api -> api.createSecurityProjectsVulnerabilityExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload()));

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
        HTTP.verifyRequested(POST, "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSecurityProjectsVulnerabilityExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.createSecurityProjectsVulnerabilityExport(
                        "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports");
    }

    @Test
    void createSecurityProjectsVulnerabilityExportWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result =
                call(api -> api.createSecurityProjectsVulnerabilityExport("group/sub/project"));

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
        HTTP.verifyRequested(POST, "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports");
        HTTP.verifyAbsentBody(POST, "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports");
    }

    @Test
    void createSecurityProjectsVulnerabilityExportWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.createSecurityProjectsVulnerabilityExport("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports");
    }

    @Test
    void createSecurityGroupsVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = call(api -> api.createSecurityGroupsVulnerabilityExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload()));

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
        HTTP.verifyRequested(POST, "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSecurityGroupsVulnerabilityExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request = api -> api.createSecurityGroupsVulnerabilityExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports");
    }

    @Test
    void createSecurityGroupsVulnerabilityExportWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result =
                call(api -> api.createSecurityGroupsVulnerabilityExport("group/sub/project"));

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
        HTTP.verifyRequested(POST, "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports");
        HTTP.verifyAbsentBody(POST, "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports");
    }

    @Test
    void createSecurityGroupsVulnerabilityExportWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.createSecurityGroupsVulnerabilityExport("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports");
    }

    @Test
    void createSecurityVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/security/vulnerability_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = call(api ->
                api.createSecurityVulnerabilityExport(VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload()));

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
        HTTP.verifyRequested(POST, "/api/v4/security/vulnerability_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/security/vulnerability_exports",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload()));
        HTTP.verifyHeader(POST, "/api/v4/security/vulnerability_exports", "Content-Type", "application/json");
    }

    @Test
    void createSecurityVulnerabilityExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/security/vulnerability_exports", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request = api ->
                api.createSecurityVulnerabilityExport(VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/security/vulnerability_exports");
    }

    @Test
    void createSecurityVulnerabilityExportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/security/vulnerability_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = call(GitLabVulnerabilitiesApi::createSecurityVulnerabilityExport);

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
        HTTP.verifyRequested(POST, "/api/v4/security/vulnerability_exports");
        HTTP.verifyAbsentBody(POST, "/api/v4/security/vulnerability_exports");
    }

    @Test
    void createSecurityVulnerabilityExportWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/security/vulnerability_exports", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                GitLabVulnerabilitiesApi::createSecurityVulnerabilityExport;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/security/vulnerability_exports");
    }

    @Test
    void getSecurityVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/security/vulnerability_exports/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final Optional<GitLabVulnerabilityExport> result =
                call(api -> api.getSecurityVulnerabilityExport(3_000_000_000L));

        assertThat(result).contains(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
        HTTP.verifyRequested(GET, "/api/v4/security/vulnerability_exports/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/security/vulnerability_exports/3000000000");
    }

    @Test
    void getSecurityVulnerabilityExport_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/security/vulnerability_exports/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabVulnerabilityExport> result =
                call(api -> api.getSecurityVulnerabilityExport(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/security/vulnerability_exports/3000000000");
    }

    @Test
    void getSecurityVulnerabilityExportsDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/security/vulnerability_exports/3000000000/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getSecurityVulnerabilityExportsDownload(3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/security/vulnerability_exports/3000000000/download");
        HTTP.verifyAbsentBody(GET, "/api/v4/security/vulnerability_exports/3000000000/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/security/vulnerability_exports/3000000000/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getSecurityVulnerabilityExportsDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/security/vulnerability_exports/3000000000/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getSecurityVulnerabilityExportsDownload(3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void createSecurityProjectsVulnerabilityArchiveExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_archive_exports",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabVulnerabilityArchiveExport.class, "vulnerability-archive-export.json")));

        final GitLabVulnerabilityArchiveExport result =
                call(api -> api.createSecurityProjectsVulnerabilityArchiveExport(
                        "group/sub/project",
                        VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload()));

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityArchiveExport());
        HTTP.verifyRequested(POST, "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_archive_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_archive_exports",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_archive_exports",
                "Content-Type",
                "application/json");
    }

    @Test
    void createSecurityProjectsVulnerabilityArchiveExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_archive_exports",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.createSecurityProjectsVulnerabilityArchiveExport(
                        "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_archive_exports");
    }

    @Test
    void getSecurityVulnerabilityArchiveExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/security/vulnerability_archive_exports/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabVulnerabilityArchiveExport.class, "vulnerability-archive-export.json")));

        final Optional<GitLabVulnerabilityArchiveExport> result =
                call(api -> api.getSecurityVulnerabilityArchiveExport(3_000_000_000L));

        assertThat(result).contains(VulnerabilitiesCatalogFixtures.vulnerabilityArchiveExport());
        HTTP.verifyRequested(GET, "/api/v4/security/vulnerability_archive_exports/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/security/vulnerability_archive_exports/3000000000");
    }

    @Test
    void getSecurityVulnerabilityArchiveExport_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/security/vulnerability_archive_exports/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabVulnerabilityArchiveExport> result =
                call(api -> api.getSecurityVulnerabilityArchiveExport(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/security/vulnerability_archive_exports/3000000000");
    }

    @Test
    void getSecurityVulnerabilityArchiveExportsDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/security/vulnerability_archive_exports/3000000000/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getSecurityVulnerabilityArchiveExportsDownload(3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/security/vulnerability_archive_exports/3000000000/download");
        HTTP.verifyAbsentBody(GET, "/api/v4/security/vulnerability_archive_exports/3000000000/download");
        HTTP.verifyHeader(
                GET,
                "/api/v4/security/vulnerability_archive_exports/3000000000/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getSecurityVulnerabilityArchiveExportsDownload_shouldWriteTheFile_whenTheTargetIsAPath(
            @TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/security/vulnerability_archive_exports/3000000000/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getSecurityVulnerabilityArchiveExportsDownload(3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void listIssueLinks_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vulnerabilities/3000000000/issue_links",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabVulnerabilityRelatedIssue.class, "vulnerability-related-issue.json")
                        + "]"));

        final List<GitLabVulnerabilityRelatedIssue> result = call(api -> api.listIssueLinks(3_000_000_000L));

        assertThat(result).containsExactly(VulnerabilitiesCatalogFixtures.vulnerabilityRelatedIssue());
        HTTP.verifyRequested(GET, "/api/v4/vulnerabilities/3000000000/issue_links");
        HTTP.verifyAbsentBody(GET, "/api/v4/vulnerabilities/3000000000/issue_links");
    }

    @Test
    void createIssueLink_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/3000000000/issue_links",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityIssueLink.class, "vulnerability-issue-link.json")));

        final GitLabVulnerabilityIssueLink result = call(api -> api.createIssueLink(
                3_000_000_000L, VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload()));

        assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityIssueLink());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/3000000000/issue_links");
        HTTP.verifyBody(
                POST,
                "/api/v4/vulnerabilities/3000000000/issue_links",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload()));
        HTTP.verifyHeader(POST, "/api/v4/vulnerabilities/3000000000/issue_links", "Content-Type", "application/json");
    }

    @Test
    void createIssueLink_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/3000000000/issue_links", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request = api -> api.createIssueLink(
                3_000_000_000L, VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/3000000000/issue_links");
    }

    @Test
    void deleteIssueLink_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/vulnerabilities/3000000000/issue_links/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabVulnerabilityIssueLink.class, "vulnerability-issue-link.json")));

        final Optional<GitLabVulnerabilityIssueLink> result =
                call(api -> api.deleteIssueLink(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(VulnerabilitiesCatalogFixtures.vulnerabilityIssueLink());
        HTTP.verifyRequested(DELETE, "/api/v4/vulnerabilities/3000000000/issue_links/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/vulnerabilities/3000000000/issue_links/3000000000");
    }

    @Test
    void deleteIssueLink_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/vulnerabilities/3000000000/issue_links/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.deleteIssueLink(3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/vulnerabilities/3000000000/issue_links/3000000000");
    }

    @Test
    void deleteIssueLink_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/vulnerabilities/3000000000/issue_links/3000000000", GitLabApiStubSupport.noContent());

        final Optional<GitLabVulnerabilityIssueLink> result =
                call(api -> api.deleteIssueLink(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/vulnerabilities/3000000000/issue_links/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/vulnerabilities/3000000000/issue_links/3000000000");
    }

    @Test
    void aiDetectionFlag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/api/v4/vulnerabilities/vulnerability_id/flags/ai_detection", GitLabApiStubSupport.noContent());

        run(api -> api.aiDetectionFlag(
                "vulnerability_id", VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload()));

        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/vulnerability_id/flags/ai_detection");
        HTTP.verifyBody(
                POST,
                "/api/v4/vulnerabilities/vulnerability_id/flags/ai_detection",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/vulnerabilities/vulnerability_id/flags/ai_detection",
                "Content-Type",
                "application/json");
    }

    @Test
    void aiDetectionFlag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/vulnerability_id/flags/ai_detection", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabVulnerabilitiesApi> request = api -> api.aiDetectionFlag(
                "vulnerability_id", VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/vulnerability_id/flags/ai_detection");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final Optional<GitLabVulnerability> result = call(api -> api.get("group/sub/project"));

        assertThat(result).contains(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(GET, "/api/v4/vulnerabilities/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(GET, "/api/v4/vulnerabilities/group%2Fsub%2Fproject");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/vulnerabilities/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());

        final Optional<GitLabVulnerability> result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/vulnerabilities/group%2Fsub%2Fproject");
    }

    @Test
    void resolve_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(api ->
                api.resolve("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve");
        HTTP.verifyBody(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve", "Content-Type", "application/json");
    }

    @Test
    void resolve_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.resolve("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve");
    }

    @Test
    void resolveWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(api -> api.resolve("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve");
        HTTP.verifyAbsentBody(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve");
    }

    @Test
    void resolveWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request = api -> api.resolve("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve");
    }

    @Test
    void dismiss_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/dismiss",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(api -> api.dismiss("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/dismiss");
        HTTP.verifyAbsentBody(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/dismiss");
    }

    @Test
    void dismiss_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/dismiss", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request = api -> api.dismiss("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/dismiss");
    }

    @Test
    void confirm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(api ->
                api.confirm("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm");
        HTTP.verifyBody(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm", "Content-Type", "application/json");
    }

    @Test
    void confirm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.confirm("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm");
    }

    @Test
    void confirmWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(api -> api.confirm("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm");
        HTTP.verifyAbsentBody(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm");
    }

    @Test
    void confirmWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request = api -> api.confirm("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm");
    }

    @Test
    void revert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(
                api -> api.revert("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert");
        HTTP.verifyBody(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert",
                GitLabApiStubSupport.json(VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert", "Content-Type", "application/json");
    }

    @Test
    void revert_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request =
                api -> api.revert("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert");
    }

    @Test
    void revertWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(api -> api.revert("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert");
        HTTP.verifyAbsentBody(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert");
    }

    @Test
    void revertWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabVulnerabilitiesApi, Object> request = api -> api.revert("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/vulnerabilities/group%2Fsub%2Fproject/revert");
    }
}
