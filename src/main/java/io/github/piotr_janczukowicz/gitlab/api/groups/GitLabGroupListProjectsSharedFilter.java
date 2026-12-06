package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListProjectsSharedFilter(
        @Nullable Boolean archived,
        @Nullable GitLabVisibility visibility,
        @Nullable String search,
        @Nullable GitLabGroupListProjectsSharedOrderBy orderBy,
        @Nullable GitLabGroupListProjectsSharedSort sort,
        @Nullable Boolean simple,
        @Nullable Boolean starred,
        @Nullable Boolean withIssuesEnabled,
        @Nullable Boolean withMergeRequestsEnabled,
        @Nullable GitLabGroupListProjectsSharedMinAccessLevel minAccessLevel,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes) {
    public GitLabGroupListProjectsSharedFilter {
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabGroupListProjectsSharedFilter empty() {
        return GitLabGroupListProjectsSharedFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("archived", archived)
                .value("visibility", visibility, GitLabVisibility::value)
                .text("search", search)
                .value("order_by", orderBy, GitLabGroupListProjectsSharedOrderBy::value)
                .value("sort", sort, GitLabGroupListProjectsSharedSort::value)
                .value("simple", simple)
                .value("starred", starred)
                .value("with_issues_enabled", withIssuesEnabled)
                .value("with_merge_requests_enabled", withMergeRequestsEnabled)
                .value("min_access_level", minAccessLevel, GitLabGroupListProjectsSharedMinAccessLevel::value)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .build();
    }
}
