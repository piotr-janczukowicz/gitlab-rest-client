package io.github.piotr_janczukowicz.gitlab.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectBranchesListFilter(
        @Nullable String search,
        @Nullable String regex,
        @Nullable GitLabProjectBranchesListSort sort,
        @Nullable String pageToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectBranchesListFilter[search=" + search + ", regex=" + regex + ", sort=" + sort
                + ", pageToken=<redacted>]";
    }

    public static GitLabProjectBranchesListFilter empty() {
        return GitLabProjectBranchesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("search", search)
                .text("regex", regex)
                .value("sort", sort, GitLabProjectBranchesListSort::value)
                .text("page_token", pageToken)
                .build();
    }
}
