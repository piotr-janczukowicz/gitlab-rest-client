package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVulnerability;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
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
class GitLabVulnerabilitiesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabVulnerabilitiesApi api() {
        return new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabVulnerabilitiesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createSecurityProjectsVulnerabilityExport_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityProjectsVulnerabilityExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityProjectsVulnerabilityExport_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityProjectsVulnerabilityExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityProjectsVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = api().createSecurityProjectsVulnerabilityExport(
                        "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"export_format\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSecurityProjectsVulnerabilityExport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSecurityProjectsVulnerabilityExport(
                        "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSecurityProjectsVulnerabilityExport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createSecurityProjectsVulnerabilityExport("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSecurityProjectsVulnerabilityExport_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVulnerabilitiesApi api = api();
        final GitLabProjectVulnerabilityExportPayload payload =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityExportPayload();

        final Throwable thrown = catchThrowable(() -> api.createSecurityProjectsVulnerabilityExport(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSecurityProjectsVulnerabilityExportWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.createSecurityProjectsVulnerabilityExport("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityProjectsVulnerabilityExportWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow()
            throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.createSecurityProjectsVulnerabilityExport("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityProjectsVulnerabilityExportWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = api().createSecurityProjectsVulnerabilityExport("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createSecurityProjectsVulnerabilityExportWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createSecurityProjectsVulnerabilityExport("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSecurityProjectsVulnerabilityExportWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSecurityProjectsVulnerabilityExport(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSecurityGroupsVulnerabilityExport_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityGroupsVulnerabilityExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityGroupsVulnerabilityExport_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityGroupsVulnerabilityExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityGroupsVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = api().createSecurityGroupsVulnerabilityExport(
                        "group/sub/project", VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"export_format\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSecurityGroupsVulnerabilityExport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSecurityGroupsVulnerabilityExport(
                        "group/sub/project", VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSecurityGroupsVulnerabilityExport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createSecurityGroupsVulnerabilityExport("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSecurityGroupsVulnerabilityExport_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVulnerabilitiesApi api = api();
        final GitLabGroupVulnerabilityExportPayload payload =
                VulnerabilitiesCatalogFixtures.groupVulnerabilityExportPayload();

        final Throwable thrown = catchThrowable(() -> api.createSecurityGroupsVulnerabilityExport(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSecurityGroupsVulnerabilityExportWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.createSecurityGroupsVulnerabilityExport("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityGroupsVulnerabilityExportWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown =
                catchThrowable(() -> lowTier.createSecurityGroupsVulnerabilityExport("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityGroupsVulnerabilityExportWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = api().createSecurityGroupsVulnerabilityExport("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/security/groups/group%2Fsub%2Fproject/vulnerability_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createSecurityGroupsVulnerabilityExportWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createSecurityGroupsVulnerabilityExport("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSecurityGroupsVulnerabilityExportWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSecurityGroupsVulnerabilityExport(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSecurityVulnerabilityExport_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.createSecurityVulnerabilityExport(VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityVulnerabilityExport_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.createSecurityVulnerabilityExport(VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result =
                api().createSecurityVulnerabilityExport(VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/security/vulnerability_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"export_format\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSecurityVulnerabilityExport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createSecurityVulnerabilityExport(VulnerabilitiesCatalogFixtures.vulnerabilityExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSecurityVulnerabilityExport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSecurityVulnerabilityExport(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSecurityVulnerabilityExportWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(lowTier::createSecurityVulnerabilityExport);

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityVulnerabilityExportWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(lowTier::createSecurityVulnerabilityExport);

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityVulnerabilityExportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final GitLabVulnerabilityExport result = api().createSecurityVulnerabilityExport();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/security/vulnerability_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createSecurityVulnerabilityExportWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSecurityVulnerabilityExport());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getSecurityVulnerabilityExport_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getSecurityVulnerabilityExport(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getSecurityVulnerabilityExport_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getSecurityVulnerabilityExport(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSecurityVulnerabilityExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabVulnerabilityExport.class, "vulnerability-export.json")));

        final Optional<GitLabVulnerabilityExport> result = api().getSecurityVulnerabilityExport(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(VulnerabilitiesCatalogFixtures.vulnerabilityExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/security/vulnerability_exports/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSecurityVulnerabilityExport_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabVulnerabilityExport> result = api().getSecurityVulnerabilityExport(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getSecurityVulnerabilityExportsDownload_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.getSecurityVulnerabilityExportsDownload(3_000_000_000L, OutputStream.nullOutputStream()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getSecurityVulnerabilityExportsDownload_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(
                () -> lowTier.getSecurityVulnerabilityExportsDownload(3_000_000_000L, OutputStream.nullOutputStream()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSecurityVulnerabilityExportsDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getSecurityVulnerabilityExportsDownload(3_000_000_000L, out);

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
    void getSecurityVulnerabilityExportsDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getSecurityVulnerabilityExportsDownload(3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void createSecurityProjectsVulnerabilityArchiveExport_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityProjectsVulnerabilityArchiveExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createSecurityProjectsVulnerabilityArchiveExport_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createSecurityProjectsVulnerabilityArchiveExport(
                "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createSecurityProjectsVulnerabilityArchiveExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabVulnerabilityArchiveExport.class, "vulnerability-archive-export.json")));

        final GitLabVulnerabilityArchiveExport result = api().createSecurityProjectsVulnerabilityArchiveExport(
                        "group/sub/project", VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityArchiveExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/security/projects/group%2Fsub%2Fproject/vulnerability_archive_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"start_date\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSecurityProjectsVulnerabilityArchiveExport_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSecurityProjectsVulnerabilityArchiveExport(
                        "group/sub/project",
                        VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createSecurityProjectsVulnerabilityArchiveExport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createSecurityProjectsVulnerabilityArchiveExport("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSecurityProjectsVulnerabilityArchiveExport_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabVulnerabilitiesApi api = api();
        final GitLabProjectVulnerabilityArchiveExportPayload payload =
                VulnerabilitiesCatalogFixtures.projectVulnerabilityArchiveExportPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createSecurityProjectsVulnerabilityArchiveExport(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSecurityVulnerabilityArchiveExport_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getSecurityVulnerabilityArchiveExport(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getSecurityVulnerabilityArchiveExport_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getSecurityVulnerabilityArchiveExport(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSecurityVulnerabilityArchiveExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabVulnerabilityArchiveExport.class, "vulnerability-archive-export.json")));

        final Optional<GitLabVulnerabilityArchiveExport> result =
                api().getSecurityVulnerabilityArchiveExport(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(VulnerabilitiesCatalogFixtures.vulnerabilityArchiveExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/security/vulnerability_archive_exports/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSecurityVulnerabilityArchiveExport_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabVulnerabilityArchiveExport> result =
                api().getSecurityVulnerabilityArchiveExport(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getSecurityVulnerabilityArchiveExportsDownload_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getSecurityVulnerabilityArchiveExportsDownload(
                3_000_000_000L, OutputStream.nullOutputStream()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void getSecurityVulnerabilityArchiveExportsDownload_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.getSecurityVulnerabilityArchiveExportsDownload(
                3_000_000_000L, OutputStream.nullOutputStream()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSecurityVulnerabilityArchiveExportsDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getSecurityVulnerabilityArchiveExportsDownload(3_000_000_000L, out);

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
    void getSecurityVulnerabilityArchiveExportsDownload_shouldWriteTheFile_whenTheTargetIsAPath(
            @TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getSecurityVulnerabilityArchiveExportsDownload(3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void listIssueLinks_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listIssueLinks(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void listIssueLinks_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.listIssueLinks(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listIssueLinks_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabVulnerabilityRelatedIssue.class, "vulnerability-related-issue.json")
                                + "]"));

        final List<GitLabVulnerabilityRelatedIssue> result = api().listIssueLinks(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(VulnerabilitiesCatalogFixtures.vulnerabilityRelatedIssue());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/vulnerabilities/3000000000/issue_links");
        });
    }

    @Test
    void createIssueLink_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createIssueLink(
                3_000_000_000L, VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createIssueLink_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createIssueLink(
                3_000_000_000L, VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createIssueLink_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabVulnerabilityIssueLink.class, "vulnerability-issue-link.json")));

        final GitLabVulnerabilityIssueLink result = api().createIssueLink(
                        3_000_000_000L, VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(VulnerabilitiesCatalogFixtures.vulnerabilityIssueLink());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/3000000000/issue_links");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"target_issue_iid\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssueLink_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createIssueLink(
                        3_000_000_000L, VulnerabilitiesCatalogFixtures.vulnerabilitiesCreateIssueLinkPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createIssueLink_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createIssueLink(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssueLink_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.deleteIssueLink(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void deleteIssueLink_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.deleteIssueLink(3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteIssueLink_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitLabVulnerabilityIssueLink.class, "vulnerability-issue-link.json")));

        final Optional<GitLabVulnerabilityIssueLink> result = api().deleteIssueLink(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(VulnerabilitiesCatalogFixtures.vulnerabilityIssueLink());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/vulnerabilities/3000000000/issue_links/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssueLink_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteIssueLink(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void deleteIssueLink_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitLabVulnerabilityIssueLink> result = api().deleteIssueLink(3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void aiDetectionFlag_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.aiDetectionFlag(
                "vulnerability_id", VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void aiDetectionFlag_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.aiDetectionFlag(
                "vulnerability_id", VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void aiDetectionFlag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().aiDetectionFlag(
                        "vulnerability_id", VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/vulnerability_id/flags/ai_detection");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"confidence_score\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void aiDetectionFlag_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().aiDetectionFlag(
                        "vulnerability_id", VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void aiDetectionFlag_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.aiDetectionFlag("vulnerability_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void aiDetectionFlag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();
        final GitLabVulnerabilitiesAiDetectionFlagPayload payload =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload();

        final Throwable thrown = catchThrowable(() -> api.aiDetectionFlag(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("vulnerabilityId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void get_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final Optional<GitLabVulnerability> result = api().get("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/vulnerabilities/group%2Fsub%2Fproject");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabVulnerability> result = api().get("group/sub/project");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resolve_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.resolve("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void resolve_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.resolve("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void resolve_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result =
                api().resolve("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"comment\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void resolve_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().resolve("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void resolve_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.resolve("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void resolve_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();
        final GitLabVulnerabilitiesResolvePayload payload =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload();

        final Throwable thrown = catchThrowable(() -> api.resolve(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resolveWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.resolve("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void resolveWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.resolve("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void resolveWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = api().resolve("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/group%2Fsub%2Fproject/resolve");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void resolveWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().resolve("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void resolveWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.resolve(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void dismiss_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.dismiss("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void dismiss_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.dismiss("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void dismiss_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = api().dismiss("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/group%2Fsub%2Fproject/dismiss");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void dismiss_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().dismiss("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void dismiss_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.dismiss(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void confirm_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.confirm("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void confirm_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.confirm("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void confirm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result =
                api().confirm("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"comment\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void confirm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().confirm("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void confirm_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.confirm("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void confirm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();
        final GitLabVulnerabilitiesConfirmPayload payload =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesConfirmPayload();

        final Throwable thrown = catchThrowable(() -> api.confirm(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void confirmWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.confirm("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void confirmWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.confirm("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void confirmWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = api().confirm("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/group%2Fsub%2Fproject/confirm");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void confirmWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().confirm("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void confirmWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.confirm(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revert_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.revert("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void revert_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() ->
                lowTier.revert("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result =
                api().revert("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/group%2Fsub%2Fproject/revert");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"comment\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revert_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().revert("group/sub/project", VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void revert_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revert("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();
        final GitLabVulnerabilitiesRevertPayload payload =
                VulnerabilitiesCatalogFixtures.vulnerabilitiesRevertPayload();

        final Throwable thrown = catchThrowable(() -> api.revert(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revertWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.revert("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void revertWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabVulnerabilitiesApi lowTier =
                new GitLabVulnerabilitiesApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.revert("group/sub/project"));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revertWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = api().revert("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/vulnerabilities/group%2Fsub%2Fproject/revert");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revertWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revert("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revertWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabVulnerabilitiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revert(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
