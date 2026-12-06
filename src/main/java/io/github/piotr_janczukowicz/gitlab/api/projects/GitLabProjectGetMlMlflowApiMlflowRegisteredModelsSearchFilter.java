package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter(
        @Nullable String filter,
        @Nullable Integer maxResults,

        @Nullable List<String> orderBy,
        @Nullable String pageToken) {
    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter {
        orderBy = ListUtils.copy(orderBy);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter[filter=" + filter + ", maxResults="
                + maxResults + ", orderBy=" + orderBy + ", pageToken=<redacted>]";
    }

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter empty() {
        return GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("filter", filter)
                .value("max_results", maxResults)
                .list("order_by", orderBy)
                .text("page_token", pageToken)
                .build();
    }
}
