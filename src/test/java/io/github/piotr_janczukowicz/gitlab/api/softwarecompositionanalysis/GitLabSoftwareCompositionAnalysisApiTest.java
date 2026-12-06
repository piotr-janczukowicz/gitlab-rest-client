package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.time.Duration;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabSoftwareCompositionAnalysisApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabSoftwareCompositionAnalysisApi api() {
        return new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabSoftwareCompositionAnalysisApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void authorize_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.authorize(
                3_000_000_000L,
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void authorize_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.authorize(
                3_000_000_000L,
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorize(
                        3_000_000_000L,
                        SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/jobs/3000000000/sbom_scans/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"filesize\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void authorize_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorize(
                        3_000_000_000L,
                        SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisAuthorizePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void authorize_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi api = api();

        final Throwable thrown = catchThrowable(() -> api.authorize(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void authorizeWithoutBody_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.authorize(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void authorizeWithoutBody_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.authorize(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void authorizeWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorize(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/jobs/3000000000/sbom_scans/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorizeWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorize(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void create_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.create(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void create_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.create(
                3_000_000_000L,
                MultipartFormData.builder().text("field", "value").build()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSecurityVulnerabilityScanningSbomScan.class,
                                "security-vulnerability-scanning-sbom-scan.json")));

        final GitLabSecurityVulnerabilityScanningSbomScan result = api().create(
                        3_000_000_000L,
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/jobs/3000000000/sbom_scans");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().create(
                        3_000_000_000L,
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void get_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get(3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void get_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.get(3_000_000_000L, 3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void get_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSecurityVulnerabilityScanningSbomScan.class,
                                "security-vulnerability-scanning-sbom-scan.json")));

        final Optional<GitLabSecurityVulnerabilityScanningSbomScan> result = api().get(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/jobs/3000000000/sbom_scans/3000000000");
        });
    }

    @Test
    void get_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final Optional<GitLabSecurityVulnerabilityScanningSbomScan> result = api().get(3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void get_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSecurityVulnerabilityScanningSbomScan.class,
                                "security-vulnerability-scanning-sbom-scan.json")));

        final HttpComputed<GitLabSecurityVulnerabilityScanningSbomScan> result =
                api().get(3_000_000_000L, 3_000_000_000L, new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result)
                .isEqualTo(new HttpComputed.Ready<>(
                        SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan()));
    }

    @Test
    void get_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final HttpComputed<GitLabSecurityVulnerabilityScanningSbomScan> result =
                api().get(3_000_000_000L, 3_000_000_000L, new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
    }

    @Test
    void get_shouldRefuseNull_whenPollingIsNull() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("polling");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createBySbomDigest_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createBySbomDigest(
                3_000_000_000L,
                "sbom_digest",
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisCreateBySbomDigestPayload()));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void createBySbomDigest_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi lowTier =
                new GitLabSoftwareCompositionAnalysisApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.createBySbomDigest(
                3_000_000_000L,
                "sbom_digest",
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisCreateBySbomDigestPayload()));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createBySbomDigest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabSecurityVulnerabilityScanningSbomScan.class,
                                "security-vulnerability-scanning-sbom-scan.json")));

        final GitLabSecurityVulnerabilityScanningSbomScan result = api().createBySbomDigest(
                        3_000_000_000L,
                        "sbom_digest",
                        SoftwareCompositionAnalysisCatalogFixtures
                                .softwareCompositionAnalysisCreateBySbomDigestPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SoftwareCompositionAnalysisCatalogFixtures.securityVulnerabilityScanningSbomScan());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/jobs/3000000000/sbom_scans/sbom_digest");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isNotEmpty();
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createBySbomDigest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createBySbomDigest(
                        3_000_000_000L,
                        "sbom_digest",
                        SoftwareCompositionAnalysisCatalogFixtures
                                .softwareCompositionAnalysisCreateBySbomDigestPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createBySbomDigest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabSoftwareCompositionAnalysisApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createBySbomDigest(3_000_000_000L, "sbom_digest", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createBySbomDigest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabSoftwareCompositionAnalysisApi api = api();
        final GitLabSoftwareCompositionAnalysisCreateBySbomDigestPayload payload =
                SoftwareCompositionAnalysisCatalogFixtures.softwareCompositionAnalysisCreateBySbomDigestPayload();

        final Throwable thrown = catchThrowable(() -> api.createBySbomDigest(3_000_000_000L, value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("sbomDigest");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
