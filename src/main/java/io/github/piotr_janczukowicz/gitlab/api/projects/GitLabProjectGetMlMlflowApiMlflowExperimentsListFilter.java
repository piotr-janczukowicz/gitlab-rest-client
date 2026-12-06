package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter(
        @Nullable Integer maxResults, @Nullable String pageToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter[maxResults=" + maxResults
                + ", pageToken=<redacted>]";
    }

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter empty() {
        return GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("max_results", maxResults)
                .text("page_token", pageToken)
                .build();
    }
}
