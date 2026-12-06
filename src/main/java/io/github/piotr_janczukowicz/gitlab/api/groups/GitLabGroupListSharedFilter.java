package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListSharedFilter(
        @Nullable List<Integer> skipGroups,
        @Nullable GitLabVisibility visibility,
        @Nullable String search,
        @Nullable GitLabGroupListSharedMinAccessLevel minAccessLevel,
        @Nullable GitLabGroupListSharedOrderBy orderBy,
        @Nullable GitLabGroupListSharedSort sort,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes) {
    public GitLabGroupListSharedFilter {
        skipGroups = ListUtils.copy(skipGroups);
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabGroupListSharedFilter empty() {
        return GitLabGroupListSharedFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .list("skip_groups", skipGroups)
                .value("visibility", visibility, GitLabVisibility::value)
                .text("search", search)
                .value("min_access_level", minAccessLevel, GitLabGroupListSharedMinAccessLevel::value)
                .value("order_by", orderBy, GitLabGroupListSharedOrderBy::value)
                .value("sort", sort, GitLabGroupListSharedSort::value)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .build();
    }
}
