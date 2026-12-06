package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter(
        String runId,
        String metricKey,
        @Nullable Integer maxResults,
        @Nullable String pageToken) {
    public GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter {
        requireNotBlank(runId, "runId");
        requireNotBlank(metricKey, "metricKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter[runId=" + runId + ", metricKey=" + metricKey
                + ", maxResults=" + maxResults + ", pageToken=<redacted>]";
    }

    public static GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilter of(
            final String runId, final String metricKey) {
        return GitLabProjectGetMlMlflowApiMlflowMetricsGetHistoryFilterBuilder.builder()
                .runId(runId)
                .metricKey(metricKey)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("run_id", runId)
                .text("metric_key", metricKey)
                .value("max_results", maxResults)
                .text("page_token", pageToken)
                .build();
    }
}
