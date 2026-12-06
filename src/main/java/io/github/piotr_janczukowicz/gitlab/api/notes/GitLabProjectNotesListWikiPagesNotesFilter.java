package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNotesListWikiPagesNotesFilter(
        @Nullable GitLabProjectNotesListWikiPagesNotesOrderBy orderBy,
        @Nullable GitLabProjectNotesListWikiPagesNotesSort sort,
        @Nullable GitLabProjectNotesListWikiPagesNotesActivityFilter activityFilter) {
    public static GitLabProjectNotesListWikiPagesNotesFilter empty() {
        return GitLabProjectNotesListWikiPagesNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectNotesListWikiPagesNotesOrderBy::value)
                .value("sort", sort, GitLabProjectNotesListWikiPagesNotesSort::value)
                .value("activity_filter", activityFilter, GitLabProjectNotesListWikiPagesNotesActivityFilter::value)
                .build();
    }
}
