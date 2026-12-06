package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectListInvitedGroupsFilter(
        @Nullable List<GitLabProjectListInvitedGroupsRelation> relation,
        @Nullable String search,
        @Nullable GitLabProjectListInvitedGroupsMinAccessLevel minAccessLevel,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes) {
    public GitLabProjectListInvitedGroupsFilter {
        relation = ListUtils.copy(relation);
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabProjectListInvitedGroupsFilter empty() {
        return GitLabProjectListInvitedGroupsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .list("relation", relation, GitLabProjectListInvitedGroupsRelation::value)
                .text("search", search)
                .value("min_access_level", minAccessLevel, GitLabProjectListInvitedGroupsMinAccessLevel::value)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .build();
    }
}
