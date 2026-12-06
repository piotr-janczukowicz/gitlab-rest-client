package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelinesListProjectFilter(
        @Nullable GitLabProjectPipelinesListProjectScope scope,
        @Nullable GitLabPipelineStatus status,
        @Nullable String ref,
        @Nullable String sha,
        @Nullable Boolean yamlErrors,
        @Nullable String username,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable GitLabProjectPipelinesListProjectOrderBy orderBy,
        @Nullable GitLabProjectPipelinesListProjectSort sort,
        @Nullable GitLabProjectPipelinesListProjectSource source,
        @Nullable String name,
        @Nullable List<Long> iids,
        @Nullable List<Long> ids) {
    public GitLabProjectPipelinesListProjectFilter {
        iids = ListUtils.copy(iids);
        ids = ListUtils.copy(ids);
    }

    public static GitLabProjectPipelinesListProjectFilter empty() {
        return GitLabProjectPipelinesListProjectFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabProjectPipelinesListProjectScope::value)
                .value("status", status, GitLabPipelineStatus::value)
                .text("ref", ref)
                .text("sha", sha)
                .value("yaml_errors", yamlErrors)
                .text("username", username)
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .value("created_before", createdBefore)
                .value("created_after", createdAfter)
                .value("order_by", orderBy, GitLabProjectPipelinesListProjectOrderBy::value)
                .value("sort", sort, GitLabProjectPipelinesListProjectSort::value)
                .value("source", source, GitLabProjectPipelinesListProjectSource::value)
                .text("name", name)
                .list("iids", iids)
                .list("ids", ids)
                .build();
    }
}
