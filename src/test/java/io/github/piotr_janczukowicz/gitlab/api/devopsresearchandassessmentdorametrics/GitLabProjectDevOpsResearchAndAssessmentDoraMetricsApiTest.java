package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi api() {
        return new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldRefuse_whenTheTierIsTooLow() {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi lowTier =
                new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi(
                        GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list(
                "group/sub/project",
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter.of(
                        GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY)));

        assertThat(thrown).isInstanceOf(GitLabTierException.class);
    }

    @Test
    void list_shouldSendNoRequest_whenTheTierIsTooLow() throws Exception {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi lowTier =
                new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi(
                        GitLabApiTestClients.caller(transport, GitLabTier.FREE));

        final Throwable thrown = catchThrowable(() -> lowTier.list(
                "group/sub/project",
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter.of(
                        GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY)));

        GitLabApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabDoraMetric.class, "dora-metric.json") + "]"));

        final List<GitLabDoraMetric> result = api().list(
                        "group/sub/project",
                        GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter.of(
                                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(DevOpsResearchAndAssessmentDoraMetricsCatalogFixtures.doraMetric());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/dora/metrics");
            softly.assertThat(request.uri()).hasParameter("metric", "deployment_frequency");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi api = api();
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter filter =
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter.of(
                        GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY);

        final Throwable thrown = catchThrowable(() -> api.list(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
