package io.github.piotr_janczukowicz.gitlab.api.tags;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTagsListFilter(
        @Nullable GitLabProjectTagsListSort sort,
        @Nullable GitLabProjectTagsListOrderBy orderBy,
        @Nullable String search,
        @Nullable String pageToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectTagsListFilter[sort=" + sort + ", orderBy=" + orderBy + ", search=" + search
                + ", pageToken=<redacted>]";
    }

    public static GitLabProjectTagsListFilter empty() {
        return GitLabProjectTagsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabProjectTagsListSort::value)
                .value("order_by", orderBy, GitLabProjectTagsListOrderBy::value)
                .text("search", search)
                .text("page_token", pageToken)
                .build();
    }
}
