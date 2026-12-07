package io.github.piotr_janczukowicz.gitlab.api.unleash;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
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
class GitLabUnleashApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabUnleashApi api() {
        return new GitLabUnleashApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabUnleashApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().call("project_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/feature_flags/unleash/project_id");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void call_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().call("project_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void call_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().call("project_id", UnleashCatalogFixtures.unleashCallFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("instance_id", "instance_id");
    }

    @Test
    void call_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.call("project_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void call_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.call(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getFeatures_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabUnleashClientFeatureFlags.class, "unleash-client-feature-flags.json")));

        final Optional<GitLabUnleashClientFeatureFlags> result = api().getFeatures("project_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(UnleashCatalogFixtures.unleashClientFeatureFlags());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/feature_flags/unleash/project_id/features");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getFeatures_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabUnleashClientFeatureFlags> result = api().getFeatures("project_id");

        assertThat(result).isEmpty();
    }

    @Test
    void getFeatures_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabUnleashClientFeatureFlags.class, "unleash-client-feature-flags.json")));

        api().getFeatures("project_id", UnleashCatalogFixtures.unleashGetFeaturesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("instance_id", "instance_id");
    }

    @Test
    void getFeatures_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getFeatures("project_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getFeatures_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getFeatures(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getClientFeatures_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabUnleashClientFeatureFlags.class, "unleash-client-feature-flags.json")));

        final Optional<GitLabUnleashClientFeatureFlags> result = api().getClientFeatures("project_id");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(UnleashCatalogFixtures.unleashClientFeatureFlags());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/feature_flags/unleash/project_id/client/features");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getClientFeatures_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabUnleashClientFeatureFlags> result = api().getClientFeatures("project_id");

        assertThat(result).isEmpty();
    }

    @Test
    void getClientFeatures_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabUnleashClientFeatureFlags.class, "unleash-client-feature-flags.json")));

        api().getClientFeatures("project_id", UnleashCatalogFixtures.unleashGetClientFeaturesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("instance_id", "instance_id");
    }

    @Test
    void getClientFeatures_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getClientFeatures("project_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getClientFeatures_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getClientFeatures(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void registerClient_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().registerClient("project_id", UnleashCatalogFixtures.unleashRegisterClientPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/feature_flags/unleash/project_id/client/register");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"instance_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void registerClient_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().registerClient("project_id", UnleashCatalogFixtures.unleashRegisterClientPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void registerClient_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.registerClient("project_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void registerClient_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();
        final GitLabUnleashRegisterClientPayload payload = UnleashCatalogFixtures.unleashRegisterClientPayload();

        final Throwable thrown = catchThrowable(() -> api.registerClient(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void registerClientWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().registerClient("project_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/feature_flags/unleash/project_id/client/register");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void registerClientWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().registerClient("project_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void registerClientWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.registerClient(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createClientMetric_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createClientMetric("project_id", UnleashCatalogFixtures.unleashCreateClientMetricPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/feature_flags/unleash/project_id/client/metrics");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"instance_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createClientMetric_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createClientMetric("project_id", UnleashCatalogFixtures.unleashCreateClientMetricPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createClientMetric_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createClientMetric("project_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createClientMetric_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();
        final GitLabUnleashCreateClientMetricPayload payload =
                UnleashCatalogFixtures.unleashCreateClientMetricPayload();

        final Throwable thrown = catchThrowable(() -> api.createClientMetric(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createClientMetricWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createClientMetric("project_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/feature_flags/unleash/project_id/client/metrics");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createClientMetricWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createClientMetric("project_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createClientMetricWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createClientMetric(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
