package io.github.piotr_janczukowicz.gitlab.api.labels;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLabelsListFilter(
        @Nullable Boolean withCounts,
        @Nullable Boolean includeAncestorGroups,
        @Nullable String search,
        @Nullable Boolean archived) {
    public static GitLabProjectLabelsListFilter empty() {
        return GitLabProjectLabelsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("with_counts", withCounts)
                .value("include_ancestor_groups", includeAncestorGroups)
                .text("search", search)
                .value("archived", archived)
                .build();
    }
}
