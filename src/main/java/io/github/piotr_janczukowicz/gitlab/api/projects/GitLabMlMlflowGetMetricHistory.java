package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowGetMetricHistory(
        @Nullable List<GitLabMlMlflowMetric> metrics,
        @Nullable String nextPageToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code nextPageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabMlMlflowGetMetricHistory[metrics=" + metrics + ", nextPageToken=<redacted>]";
    }
}
