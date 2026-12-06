package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeTrainsListByTargetBranchFilter(
        @Nullable GitLabProjectMergeTrainsListByTargetBranchScope scope,
        @Nullable GitLabProjectMergeTrainsListByTargetBranchSort sort) {
    public static GitLabProjectMergeTrainsListByTargetBranchFilter empty() {
        return GitLabProjectMergeTrainsListByTargetBranchFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabProjectMergeTrainsListByTargetBranchScope::value)
                .value("sort", sort, GitLabProjectMergeTrainsListByTargetBranchSort::value)
                .build();
    }
}
