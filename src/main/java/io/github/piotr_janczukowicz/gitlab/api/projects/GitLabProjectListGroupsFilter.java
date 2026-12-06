package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectListGroupsFilter(
        @Nullable String search,
        @Nullable List<Integer> skipGroups,
        @Nullable Boolean withShared,
        @Nullable Boolean sharedVisibleOnly,
        @Nullable GitLabProjectListGroupsSharedMinAccessLevel sharedMinAccessLevel) {
    public GitLabProjectListGroupsFilter {
        skipGroups = ListUtils.copy(skipGroups);
    }

    public static GitLabProjectListGroupsFilter empty() {
        return GitLabProjectListGroupsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("search", search)
                .list("skip_groups", skipGroups)
                .value("with_shared", withShared)
                .value("shared_visible_only", sharedVisibleOnly)
                .value(
                        "shared_min_access_level",
                        sharedMinAccessLevel,
                        GitLabProjectListGroupsSharedMinAccessLevel::value)
                .build();
    }
}
