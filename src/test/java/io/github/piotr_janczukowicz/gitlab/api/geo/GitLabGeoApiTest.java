package io.github.piotr_janczukowicz.gitlab.api.geo;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGeoNodeStatus;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabGeoApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGeoApi api() {
        return new GitLabGeoApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGeoApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void callProxy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callProxy();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/geo/proxy");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callProxy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callProxy());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().call("replicable_name", 3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/geo/retrieve/replicable_name/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void call_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().call("replicable_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void call_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.call(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("replicableName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineRefs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoPipelineRefs.class, "geo-pipeline-refs.json")));

        final Optional<GitLabGeoPipelineRefs> result = api().getPipelineRefs("gl_repository");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GeoCatalogFixtures.geoPipelineRefs());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/geo/repositories/gl_repository/pipeline_refs");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPipelineRefs_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabGeoPipelineRefs> result = api().getPipelineRefs("gl_repository");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineRefs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPipelineRefs(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("glRepository");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final GitLabGeoNodeStatus result = api().createStatus(GeoCatalogFixtures.geoCreateStatusPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.geoNodeStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/geo/status");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"data\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createStatus(GeoCatalogFixtures.geoCreateStatusPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createStatus_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createStatus(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createStatusWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabGeoNodeStatus.class, "geo-node-status.json")));

        final GitLabGeoNodeStatus result = api().createStatus();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.geoNodeStatus());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/geo/status");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createStatusWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createStatus());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createFailures_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createFailures(GeoCatalogFixtures.geoCreateFailuresPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/geo/failures");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"geo_node_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createFailures_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createFailures(GeoCatalogFixtures.geoCreateFailuresPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createFailures_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createFailures(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void infoRefsUploadPack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().infoRefsUploadPack(GeoCatalogFixtures.geoInfoRefsUploadPackPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/geo/proxy_git_ssh/info_refs_upload_pack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"secret_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void infoRefsUploadPack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().infoRefsUploadPack(GeoCatalogFixtures.geoInfoRefsUploadPackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void infoRefsUploadPack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.infoRefsUploadPack(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void uploadPack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().uploadPack(GeoCatalogFixtures.geoUploadPackPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/geo/proxy_git_ssh/upload_pack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"secret_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void uploadPack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().uploadPack(GeoCatalogFixtures.geoUploadPackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void uploadPack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.uploadPack(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void infoRefsReceivePack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().infoRefsReceivePack(GeoCatalogFixtures.geoInfoRefsReceivePackPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/geo/proxy_git_ssh/info_refs_receive_pack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"secret_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void infoRefsReceivePack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().infoRefsReceivePack(GeoCatalogFixtures.geoInfoRefsReceivePackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void infoRefsReceivePack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.infoRefsReceivePack(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void receivePack_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().receivePack(GeoCatalogFixtures.geoReceivePackPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/geo/proxy_git_ssh/receive_pack");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"secret_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void receivePack_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().receivePack(GeoCatalogFixtures.geoReceivePackPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void receivePack_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGeoApi api = api();

        final Throwable thrown = catchThrowable(() -> api.receivePack(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void graphql_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabGeoApi lowTier = new GitLabGeoApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.graphql(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void graphql_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabGeoApi lowTier = new GitLabGeoApi(GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.graphql(3_000_000_000L));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void graphql_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().graphql(3_000_000_000L);

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/geo/node_proxy/3000000000/graphql");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void graphql_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().graphql(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }
}
