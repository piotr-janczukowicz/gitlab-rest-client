package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIterationsListFilter(
        @Nullable GitLabGroupIterationsListState state,
        @Nullable String search,
        @Nullable List<GitLabGroupIterationsListIn> in,
        @Nullable Boolean includeAncestors,
        @Nullable Boolean includeDescendants,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter) {
    public GitLabGroupIterationsListFilter {
        in = ListUtils.copy(in);
    }

    public static GitLabGroupIterationsListFilter empty() {
        return GitLabGroupIterationsListFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("state", state, GitLabGroupIterationsListState::value)
                .text("search", search)
                .repeated("in[]", in, GitLabGroupIterationsListIn::value)
                .value("include_ancestors", includeAncestors)
                .value("include_descendants", includeDescendants)
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .buildValues();
    }
}
