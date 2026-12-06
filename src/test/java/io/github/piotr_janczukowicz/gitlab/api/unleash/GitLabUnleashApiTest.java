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
    void callFeatures_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callFeatures("project_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/feature_flags/unleash/project_id/features");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callFeatures_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callFeatures("project_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callFeatures_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callFeatures("project_id", UnleashCatalogFixtures.unleashCallFeaturesFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("instance_id", "instance_id");
    }

    @Test
    void callFeatures_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callFeatures("project_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callFeatures_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callFeatures(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callClientFeatures_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callClientFeatures("project_id");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/feature_flags/unleash/project_id/client/features");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callClientFeatures_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callClientFeatures("project_id"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void callClientFeatures_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callClientFeatures("project_id", UnleashCatalogFixtures.unleashCallClientFeaturesFilter());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("instance_id", "instance_id");
    }

    @Test
    void callClientFeatures_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callClientFeatures("project_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callClientFeatures_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabUnleashApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callClientFeatures(value));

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
