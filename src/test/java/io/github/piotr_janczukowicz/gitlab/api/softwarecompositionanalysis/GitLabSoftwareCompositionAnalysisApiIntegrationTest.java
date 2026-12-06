package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.time.Duration;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabSoftwareCompositionAnalysisApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabSoftwareCompositionAnalysisApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabSoftwareCompositionAnalysisApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabSoftwareCompositionAnalysisApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabSoftwareCompositionAnalysisApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize", GitLabApiStubSupport.noContent());

        run(api -> api.authorize(
                3_000_000_000L,
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload()));

        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize");
        HTTP.verifyBody(
                POST,
                "/api/v4/jobs/3000000000/sbom_scans/authorize",
                GitLabApiStubSupport.json(
                        SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload()));
        HTTP.verifyHeader(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize", "Content-Type", "application/json");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSoftwareCompositionAnalysisApi> request = api -> api.authorize(
                3_000_000_000L,
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize");
    }

    @Test
    void authorizeWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize", GitLabApiStubSupport.noContent());

        run(api -> api.authorize(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize");
    }

    @Test
    void authorizeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSoftwareCompositionAnalysisApi> request = api -> api.authorize(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans/authorize");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/jobs/3000000000/sbom_scans",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSecurityVulnerabilityScanningSbomScan.class,
                        "security-vulnerability-scanning-sbom-scan.json")));

        final GitLabSecurityVulnerabilityScanningSbomScan result = call(api -> api.create(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result)
                .isEqualTo(SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan());
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/sbom_scans", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSoftwareCompositionAnalysisApi, Object> request = api -> api.create(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans");
    }

    @Test
    void get_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/jobs/3000000000/sbom_scans/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSecurityVulnerabilityScanningSbomScan.class,
                        "security-vulnerability-scanning-sbom-scan.json")));

        final Optional<GitLabSecurityVulnerabilityScanningSbomScan> result =
                call(api -> api.get(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan());
        HTTP.verifyRequested(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
    }

    @Test
    void get_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        HTTP.stub(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000", StubHttpServer.status(202));

        final Optional<GitLabSecurityVulnerabilityScanningSbomScan> result =
                call(api -> api.get(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
    }

    @Test
    void get_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/jobs/3000000000/sbom_scans/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSecurityVulnerabilityScanningSbomScan.class,
                        "security-vulnerability-scanning-sbom-scan.json")));

        final HttpComputed<GitLabSecurityVulnerabilityScanningSbomScan> result =
                call(api -> api.get(3_000_000_000L, 3_000_000_000L, new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result)
                .isEqualTo(new HttpComputed.Ready<>(
                        SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan()));
        HTTP.verifyRequested(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
    }

    @Test
    void get_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        HTTP.stub(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000", StubHttpServer.status(202));

        final HttpComputed<GitLabSecurityVulnerabilityScanningSbomScan> result =
                call(api -> api.get(3_000_000_000L, 3_000_000_000L, new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
        HTTP.verifyRequested(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/jobs/3000000000/sbom_scans/3000000000");
    }

    @Test
    void createBySbomDigest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/jobs/3000000000/sbom_scans/sbom_digest",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabSecurityVulnerabilityScanningSbomScan.class,
                        "security-vulnerability-scanning-sbom-scan.json")));

        final GitLabSecurityVulnerabilityScanningSbomScan result = call(api -> api.createBySbomDigest(
                3_000_000_000L,
                "sbom_digest",
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisCreateBySbomDigestPayload()));

        assertThat(result)
                .isEqualTo(SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan());
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans/sbom_digest");
        HTTP.verifyBody(
                POST,
                "/api/v4/jobs/3000000000/sbom_scans/sbom_digest",
                GitLabApiStubSupport.json(
                        SoftwareCompositionAnalysisCatalogFixtures
                                .softwareCompositionAnalysisCreateBySbomDigestPayload()));
        HTTP.verifyHeader(POST, "/api/v4/jobs/3000000000/sbom_scans/sbom_digest", "Content-Type", "application/json");
    }

    @Test
    void createBySbomDigest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/jobs/3000000000/sbom_scans/sbom_digest", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabSoftwareCompositionAnalysisApi, Object> request = api -> api.createBySbomDigest(
                3_000_000_000L,
                "sbom_digest",
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisCreateBySbomDigestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/jobs/3000000000/sbom_scans/sbom_digest");
    }
}
