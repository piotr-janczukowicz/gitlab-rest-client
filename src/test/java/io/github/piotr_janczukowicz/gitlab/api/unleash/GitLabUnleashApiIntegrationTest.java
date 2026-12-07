package io.github.piotr_janczukowicz.gitlab.api.unleash;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabUnleashApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabUnleashApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabUnleashApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabUnleashApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabUnleashApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/feature_flags/unleash/project_id", GitLabApiStubSupport.noContent());

        run(api -> api.call("project_id"));

        HTTP.verifyRequested(GET, "/api/v4/feature_flags/unleash/project_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/feature_flags/unleash/project_id", "instance_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/feature_flags/unleash/project_id", "app_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/feature_flags/unleash/project_id");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/feature_flags/unleash/project_id", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUnleashApi> request = api -> api.call("project_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/feature_flags/unleash/project_id");
    }

    @Test
    void getFeatures_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/feature_flags/unleash/project_id/features",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabUnleashClientFeatureFlags.class, "unleash-client-feature-flags.json")));

        final Optional<GitLabUnleashClientFeatureFlags> result = call(api -> api.getFeatures("project_id"));

        assertThat(result).contains(UnleashCatalogFixtures.unleashClientFeatureFlags());
        HTTP.verifyRequested(GET, "/api/v4/feature_flags/unleash/project_id/features");
        HTTP.verifyNoQueryParam(GET, "/api/v4/feature_flags/unleash/project_id/features", "instance_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/feature_flags/unleash/project_id/features", "app_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/feature_flags/unleash/project_id/features");
    }

    @Test
    void getFeatures_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/feature_flags/unleash/project_id/features", GitLabApiStubSupport.notFound());

        final Optional<GitLabUnleashClientFeatureFlags> result = call(api -> api.getFeatures("project_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/feature_flags/unleash/project_id/features");
    }

    @Test
    void getClientFeatures_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/feature_flags/unleash/project_id/client/features",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabUnleashClientFeatureFlags.class, "unleash-client-feature-flags.json")));

        final Optional<GitLabUnleashClientFeatureFlags> result = call(api -> api.getClientFeatures("project_id"));

        assertThat(result).contains(UnleashCatalogFixtures.unleashClientFeatureFlags());
        HTTP.verifyRequested(GET, "/api/v4/feature_flags/unleash/project_id/client/features");
        HTTP.verifyNoQueryParam(GET, "/api/v4/feature_flags/unleash/project_id/client/features", "instance_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/feature_flags/unleash/project_id/client/features", "app_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/feature_flags/unleash/project_id/client/features");
    }

    @Test
    void getClientFeatures_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/feature_flags/unleash/project_id/client/features", GitLabApiStubSupport.notFound());

        final Optional<GitLabUnleashClientFeatureFlags> result = call(api -> api.getClientFeatures("project_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/feature_flags/unleash/project_id/client/features");
    }

    @Test
    void registerClient_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/register", GitLabApiStubSupport.noContent());

        run(api -> api.registerClient("project_id", UnleashCatalogFixtures.unleashRegisterClientPayload()));

        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/register");
        HTTP.verifyBody(
                POST,
                "/api/v4/feature_flags/unleash/project_id/client/register",
                GitLabApiStubSupport.json(UnleashCatalogFixtures.unleashRegisterClientPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/feature_flags/unleash/project_id/client/register", "Content-Type", "application/json");
    }

    @Test
    void registerClient_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/register", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUnleashApi> request =
                api -> api.registerClient("project_id", UnleashCatalogFixtures.unleashRegisterClientPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/register");
    }

    @Test
    void registerClientWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/register", GitLabApiStubSupport.noContent());

        run(api -> api.registerClient("project_id"));

        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/register");
        HTTP.verifyAbsentBody(POST, "/api/v4/feature_flags/unleash/project_id/client/register");
    }

    @Test
    void registerClientWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/register", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUnleashApi> request = api -> api.registerClient("project_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/register");
    }

    @Test
    void createClientMetric_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics", GitLabApiStubSupport.noContent());

        run(api -> api.createClientMetric("project_id", UnleashCatalogFixtures.unleashCreateClientMetricPayload()));

        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics");
        HTTP.verifyBody(
                POST,
                "/api/v4/feature_flags/unleash/project_id/client/metrics",
                GitLabApiStubSupport.json(UnleashCatalogFixtures.unleashCreateClientMetricPayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/feature_flags/unleash/project_id/client/metrics", "Content-Type", "application/json");
    }

    @Test
    void createClientMetric_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUnleashApi> request =
                api -> api.createClientMetric("project_id", UnleashCatalogFixtures.unleashCreateClientMetricPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics");
    }

    @Test
    void createClientMetricWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics", GitLabApiStubSupport.noContent());

        run(api -> api.createClientMetric("project_id"));

        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics");
        HTTP.verifyAbsentBody(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics");
    }

    @Test
    void createClientMetricWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUnleashApi> request = api -> api.createClientMetric("project_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/feature_flags/unleash/project_id/client/metrics");
    }
}
