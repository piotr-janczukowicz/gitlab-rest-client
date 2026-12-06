package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi, R> request)
            throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabDoraMetric.class, "dora-metric.json") + "]"));

        final List<GitLabDoraMetric> result = call(api -> api.list(
                "group/sub/project",
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter.of(
                        GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY)));

        assertThat(result).containsExactly(DevOpsResearchAndAssessmentDoraMetricsCatalogFixtures.doraMetric());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics");
        HTTP.verifyQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics", "metric", "deployment_frequency");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics", "start_date");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics", "end_date");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics", "interval");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics", "environment_tiers");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/dora/metrics");
    }
}
