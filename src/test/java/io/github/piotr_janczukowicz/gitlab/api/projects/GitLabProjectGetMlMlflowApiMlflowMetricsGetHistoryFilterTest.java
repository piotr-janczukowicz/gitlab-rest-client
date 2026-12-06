package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenRunIdIsNull() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                                        .runId("run_id")
                                        .metricKey("metric_key")
                                        .maxResults(1)
                                        .pageToken("page_token")
                                        .build())
                        .runId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runId");
    }

    @Test
    void constructor_shouldRefuseBlank_whenRunIdIsBlank() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                                        .runId("run_id")
                                        .metricKey("metric_key")
                                        .maxResults(1)
                                        .pageToken("page_token")
                                        .build())
                        .runId(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("runId");
    }

    @Test
    void constructor_shouldRefuseNull_whenMetricKeyIsNull() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                                        .runId("run_id")
                                        .metricKey("metric_key")
                                        .maxResults(1)
                                        .pageToken("page_token")
                                        .build())
                        .metricKey(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("metricKey");
    }

    @Test
    void constructor_shouldRefuseBlank_whenMetricKeyIsBlank() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                                        .runId("run_id")
                                        .metricKey("metric_key")
                                        .maxResults(1)
                                        .pageToken("page_token")
                                        .build())
                        .metricKey(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("metricKey");
    }

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter value =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                                        .runId("run_id")
                                        .metricKey("metric_key")
                                        .maxResults(1)
                                        .pageToken("page_token")
                                        .build())
                        .pageToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("pageToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.pageToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter filter =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                        .runId("run_id")
                        .metricKey("metric_key")
                        .maxResults(1)
                        .pageToken("page_token")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("run_id", "run_id"),
                        Map.entry("metric_key", "metric_key"),
                        Map.entry("max_results", "1"),
                        Map.entry("page_token", "page_token"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter filter =
                GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter.of("run_id", "metric_key");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("run_id", "run_id"), Map.entry("metric_key", "metric_key"));
    }
}
