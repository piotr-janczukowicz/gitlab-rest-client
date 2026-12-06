package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListGroupFilter(
        @Nullable Boolean statistics,
        @Nullable Boolean archived,
        @Nullable List<Integer> skipGroups,
        @Nullable Boolean allAvailable,
        @Nullable GitLabVisibility visibility,
        @Nullable String search,
        @Nullable Boolean owned,
        @Nullable GitLabGroupListGroupOrderBy orderBy,
        @Nullable GitLabGroupListGroupSort sort,
        @Nullable GitLabGroupListGroupMinAccessLevel minAccessLevel,
        @Nullable Boolean topLevelOnly,
        @Nullable LocalDate markedForDeletionOn,
        @Nullable Boolean active,
        @Nullable String repositoryStorage,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes) {
    public GitLabGroupListGroupFilter {
        skipGroups = ListUtils.copy(skipGroups);
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabGroupListGroupFilter empty() {
        return GitLabGroupListGroupFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("statistics", statistics)
                .value("archived", archived)
                .list("skip_groups", skipGroups)
                .value("all_available", allAvailable)
                .value("visibility", visibility, GitLabVisibility::value)
                .text("search", search)
                .value("owned", owned)
                .value("order_by", orderBy, GitLabGroupListGroupOrderBy::value)
                .value("sort", sort, GitLabGroupListGroupSort::value)
                .value("min_access_level", minAccessLevel, GitLabGroupListGroupMinAccessLevel::value)
                .value("top_level_only", topLevelOnly)
                .value("marked_for_deletion_on", markedForDeletionOn)
                .value("active", active)
                .text("repository_storage", repositoryStorage)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .build();
    }
}
