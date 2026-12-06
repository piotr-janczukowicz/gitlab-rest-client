package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeTrainsListFilter(
        @Nullable GitLabProjectMergeTrainsListScope scope,
        @Nullable GitLabProjectMergeTrainsListSort sort) {
    public static GitLabProjectMergeTrainsListFilter empty() {
        return GitLabProjectMergeTrainsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabProjectMergeTrainsListScope::value)
                .value("sort", sort, GitLabProjectMergeTrainsListSort::value)
                .build();
    }
}
