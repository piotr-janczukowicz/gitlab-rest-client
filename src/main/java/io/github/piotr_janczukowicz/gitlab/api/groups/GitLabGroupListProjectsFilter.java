package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListProjectsFilter(
        @Nullable Boolean active,
        @Nullable Boolean archived,
        @Nullable GitLabVisibility visibility,
        @Nullable String search,
        @Nullable GitLabGroupListProjectsOrderBy orderBy,
        @Nullable GitLabGroupListProjectsSort sort,
        @Nullable Boolean simple,
        @Nullable Boolean owned,
        @Nullable Boolean starred,
        @Nullable Boolean withIssuesEnabled,
        @Nullable Boolean withMergeRequestsEnabled,
        @Nullable Boolean withShared,
        @Nullable Boolean includeSubgroups,
        @Nullable Boolean includeAncestorGroups,
        @Nullable GitLabGroupListProjectsMinAccessLevel minAccessLevel,
        @Nullable Integer idAfter,
        @Nullable Integer idBefore,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes,
        @Nullable Boolean withSecurityReports) {
    public GitLabGroupListProjectsFilter {
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabGroupListProjectsFilter empty() {
        return GitLabGroupListProjectsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("active", active)
                .value("archived", archived)
                .value("visibility", visibility, GitLabVisibility::value)
                .text("search", search)
                .value("order_by", orderBy, GitLabGroupListProjectsOrderBy::value)
                .value("sort", sort, GitLabGroupListProjectsSort::value)
                .value("simple", simple)
                .value("owned", owned)
                .value("starred", starred)
                .value("with_issues_enabled", withIssuesEnabled)
                .value("with_merge_requests_enabled", withMergeRequestsEnabled)
                .value("with_shared", withShared)
                .value("include_subgroups", includeSubgroups)
                .value("include_ancestor_groups", includeAncestorGroups)
                .value("min_access_level", minAccessLevel, GitLabGroupListProjectsMinAccessLevel::value)
                .value("id_after", idAfter)
                .value("id_before", idBefore)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .value("with_security_reports", withSecurityReports)
                .build();
    }
}
