package io.github.piotr_janczukowicz.gitlab.api.servicedata;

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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabServiceDataApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabServiceDataApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabServiceDataApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabServiceDataApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabServiceDataApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callQueries_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/usage_data/queries", GitLabApiStubSupport.noContent());

        run(GitLabServiceDataApi::callQueries);

        HTTP.verifyRequested(GET, "/api/v4/usage_data/queries");
        HTTP.verifyAbsentBody(GET, "/api/v4/usage_data/queries");
    }

    @Test
    void callQueries_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/usage_data/queries", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabServiceDataApi> request = GitLabServiceDataApi::callQueries;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/usage_data/queries");
    }

    @Test
    void callNonSqlMetrics_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/usage_data/non_sql_metrics", GitLabApiStubSupport.noContent());

        run(GitLabServiceDataApi::callNonSqlMetrics);

        HTTP.verifyRequested(GET, "/api/v4/usage_data/non_sql_metrics");
        HTTP.verifyAbsentBody(GET, "/api/v4/usage_data/non_sql_metrics");
    }

    @Test
    void callNonSqlMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/usage_data/non_sql_metrics", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabServiceDataApi> request = GitLabServiceDataApi::callNonSqlMetrics;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/usage_data/non_sql_metrics");
    }

    @Test
    void incrementCounter_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/usage_data/increment_counter", GitLabApiStubSupport.noContent());

        run(api -> api.incrementCounter(ServiceDataCatalogFixtures.serviceDataIncrementCounterPayload()));

        HTTP.verifyRequested(POST, "/api/v4/usage_data/increment_counter");
        HTTP.verifyBody(
                POST,
                "/api/v4/usage_data/increment_counter",
                GitLabApiStubSupport.json(ServiceDataCatalogFixtures.serviceDataIncrementCounterPayload()));
        HTTP.verifyHeader(POST, "/api/v4/usage_data/increment_counter", "Content-Type", "application/json");
    }

    @Test
    void incrementCounter_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/usage_data/increment_counter", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabServiceDataApi> request =
                api -> api.incrementCounter(ServiceDataCatalogFixtures.serviceDataIncrementCounterPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/usage_data/increment_counter");
    }

    @Test
    void createIncrementUniqueUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/usage_data/increment_unique_users", GitLabApiStubSupport.noContent());

        run(api -> api.createIncrementUniqueUser(
                ServiceDataCatalogFixtures.serviceDataCreateIncrementUniqueUserPayload()));

        HTTP.verifyRequested(POST, "/api/v4/usage_data/increment_unique_users");
        HTTP.verifyBody(
                POST,
                "/api/v4/usage_data/increment_unique_users",
                GitLabApiStubSupport.json(ServiceDataCatalogFixtures.serviceDataCreateIncrementUniqueUserPayload()));
        HTTP.verifyHeader(POST, "/api/v4/usage_data/increment_unique_users", "Content-Type", "application/json");
    }

    @Test
    void createIncrementUniqueUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/usage_data/increment_unique_users", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabServiceDataApi> request = api ->
                api.createIncrementUniqueUser(ServiceDataCatalogFixtures.serviceDataCreateIncrementUniqueUserPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/usage_data/increment_unique_users");
    }

    @Test
    void createTrackEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/usage_data/track_events", GitLabApiStubSupport.noContent());

        run(api -> api.createTrackEvent(ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload()));

        HTTP.verifyRequested(POST, "/api/v4/usage_data/track_events");
        HTTP.verifyBody(
                POST,
                "/api/v4/usage_data/track_events",
                GitLabApiStubSupport.json(ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload()));
        HTTP.verifyHeader(POST, "/api/v4/usage_data/track_events", "Content-Type", "application/json");
    }

    @Test
    void createTrackEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/usage_data/track_events", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabServiceDataApi> request =
                api -> api.createTrackEvent(ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/usage_data/track_events");
    }

    @Test
    void getMetricDefinitions_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/api/v4/usage_data/metric_definitions", GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(GitLabServiceDataApi::getMetricDefinitions);

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/usage_data/metric_definitions");
        HTTP.verifyNoQueryParam(GET, "/api/v4/usage_data/metric_definitions", "include_paths");
        HTTP.verifyAbsentBody(GET, "/api/v4/usage_data/metric_definitions");
        HTTP.verifyHeader(GET, "/api/v4/usage_data/metric_definitions", "Accept", "application/yaml, */*;q=0.1");
    }

    @Test
    void trackEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/usage_data/track_event", GitLabApiStubSupport.noContent());

        run(api -> api.trackEvent(ServiceDataCatalogFixtures.serviceDataTrackEventPayload()));

        HTTP.verifyRequested(POST, "/api/v4/usage_data/track_event");
        HTTP.verifyBody(
                POST,
                "/api/v4/usage_data/track_event",
                GitLabApiStubSupport.json(ServiceDataCatalogFixtures.serviceDataTrackEventPayload()));
        HTTP.verifyHeader(POST, "/api/v4/usage_data/track_event", "Content-Type", "application/json");
    }

    @Test
    void trackEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/usage_data/track_event", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabServiceDataApi> request =
                api -> api.trackEvent(ServiceDataCatalogFixtures.serviceDataTrackEventPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/usage_data/track_event");
    }

    @Test
    void callServicePing_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/usage_data/service_ping", GitLabApiStubSupport.noContent());

        run(GitLabServiceDataApi::callServicePing);

        HTTP.verifyRequested(GET, "/api/v4/usage_data/service_ping");
        HTTP.verifyAbsentBody(GET, "/api/v4/usage_data/service_ping");
    }

    @Test
    void callServicePing_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/usage_data/service_ping", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabServiceDataApi> request = GitLabServiceDataApi::callServicePing;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/usage_data/service_ping");
    }
}
