package io.github.piotr_janczukowicz.gitlab.api.sidekiqmetrics;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabSidekiqMetricsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabSidekiqMetricsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabSidekiqMetricsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callQueueMetrics_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/sidekiq/queue_metrics", GitLabApiStubSupport.noContent());

        run(GitLabSidekiqMetricsApi::callQueueMetrics);

        HTTP.verifyRequested(GET, "/api/v4/sidekiq/queue_metrics");
        HTTP.verifyAbsentBody(GET, "/api/v4/sidekiq/queue_metrics");
    }

    @Test
    void callQueueMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/sidekiq/queue_metrics", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSidekiqMetricsApi> request = GitLabSidekiqMetricsApi::callQueueMetrics;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/sidekiq/queue_metrics");
    }

    @Test
    void callProcessMetrics_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/sidekiq/process_metrics", GitLabApiStubSupport.noContent());

        run(GitLabSidekiqMetricsApi::callProcessMetrics);

        HTTP.verifyRequested(GET, "/api/v4/sidekiq/process_metrics");
        HTTP.verifyAbsentBody(GET, "/api/v4/sidekiq/process_metrics");
    }

    @Test
    void callProcessMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/sidekiq/process_metrics", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSidekiqMetricsApi> request = GitLabSidekiqMetricsApi::callProcessMetrics;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/sidekiq/process_metrics");
    }

    @Test
    void callJobStats_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/sidekiq/job_stats", GitLabApiStubSupport.noContent());

        run(GitLabSidekiqMetricsApi::callJobStats);

        HTTP.verifyRequested(GET, "/api/v4/sidekiq/job_stats");
        HTTP.verifyAbsentBody(GET, "/api/v4/sidekiq/job_stats");
    }

    @Test
    void callJobStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/sidekiq/job_stats", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSidekiqMetricsApi> request = GitLabSidekiqMetricsApi::callJobStats;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/sidekiq/job_stats");
    }

    @Test
    void callCompoundMetrics_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/sidekiq/compound_metrics", GitLabApiStubSupport.noContent());

        run(GitLabSidekiqMetricsApi::callCompoundMetrics);

        HTTP.verifyRequested(GET, "/api/v4/sidekiq/compound_metrics");
        HTTP.verifyAbsentBody(GET, "/api/v4/sidekiq/compound_metrics");
    }

    @Test
    void callCompoundMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/sidekiq/compound_metrics", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabSidekiqMetricsApi> request = GitLabSidekiqMetricsApi::callCompoundMetrics;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/sidekiq/compound_metrics");
    }
}
