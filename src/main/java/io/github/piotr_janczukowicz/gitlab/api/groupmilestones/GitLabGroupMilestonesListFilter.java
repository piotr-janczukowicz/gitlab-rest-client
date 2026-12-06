package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupMilestonesListFilter(
        @Nullable GitLabGroupMilestonesListState state,
        @Nullable List<Long> iids,
        @Nullable String title,
        @Nullable String search,
        @Nullable String searchTitle,
        @Deprecated @Nullable Boolean includeParentMilestones,
        @Nullable Boolean includeAncestors,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant containingDate,
        @Nullable Instant startDate,
        @Nullable Instant endDate,
        @Nullable GitLabGroupMilestonesListSort sort,
        @Nullable Boolean includeDescendants) {
    public GitLabGroupMilestonesListFilter {
        iids = ListUtils.copy(iids);
    }

    public static GitLabGroupMilestonesListFilter empty() {
        return GitLabGroupMilestonesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("state", state, GitLabGroupMilestonesListState::value)
                .list("iids", iids)
                .text("title", title)
                .text("search", search)
                .text("search_title", searchTitle)
                .value("include_parent_milestones", includeParentMilestones)
                .value("include_ancestors", includeAncestors)
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .value("containing_date", containingDate)
                .value("start_date", startDate)
                .value("end_date", endDate)
                .value("sort", sort, GitLabGroupMilestonesListSort::value)
                .value("include_descendants", includeDescendants)
                .build();
    }
}
