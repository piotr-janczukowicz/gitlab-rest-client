package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNotesListSnippetsNotesFilter(
        @Nullable GitLabProjectNotesListSnippetsNotesOrderBy orderBy,
        @Nullable GitLabProjectNotesListSnippetsNotesSort sort,
        @Nullable GitLabProjectNotesListSnippetsNotesActivityFilter activityFilter) {
    public static GitLabProjectNotesListSnippetsNotesFilter empty() {
        return GitLabProjectNotesListSnippetsNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectNotesListSnippetsNotesOrderBy::value)
                .value("sort", sort, GitLabProjectNotesListSnippetsNotesSort::value)
                .value("activity_filter", activityFilter, GitLabProjectNotesListSnippetsNotesActivityFilter::value)
                .build();
    }
}
