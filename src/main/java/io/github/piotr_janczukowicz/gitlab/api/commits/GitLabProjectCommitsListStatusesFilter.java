package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsListStatusesFilter(
        @Nullable String ref,
        @Nullable String stage,
        @Nullable String name,
        @Nullable Long pipelineId,
        @Nullable Boolean all,
        @Nullable GitLabProjectCommitsListStatusesOrderBy orderBy,
        @Nullable GitLabProjectCommitsListStatusesSort sort) {
    public static GitLabProjectCommitsListStatusesFilter empty() {
        return GitLabProjectCommitsListStatusesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .text("stage", stage)
                .text("name", name)
                .value("pipeline_id", pipelineId)
                .value("all", all)
                .value("order_by", orderBy, GitLabProjectCommitsListStatusesOrderBy::value)
                .value("sort", sort, GitLabProjectCommitsListStatusesSort::value)
                .build();
    }
}
