package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupNotesListWikiPagesNotesFilter(
        @Nullable GitLabGroupNotesListWikiPagesNotesOrderBy orderBy,
        @Nullable GitLabGroupNotesListWikiPagesNotesSort sort,
        @Nullable GitLabGroupNotesListWikiPagesNotesActivityFilter activityFilter) {
    public static GitLabGroupNotesListWikiPagesNotesFilter empty() {
        return GitLabGroupNotesListWikiPagesNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabGroupNotesListWikiPagesNotesOrderBy::value)
                .value("sort", sort, GitLabGroupNotesListWikiPagesNotesSort::value)
                .value("activity_filter", activityFilter, GitLabGroupNotesListWikiPagesNotesActivityFilter::value)
                .build();
    }
}
