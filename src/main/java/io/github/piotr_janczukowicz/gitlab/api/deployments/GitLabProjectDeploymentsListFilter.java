package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeploymentsListFilter(
        @Nullable GitLabProjectDeploymentsListOrderBy orderBy,
        @Nullable GitLabProjectDeploymentsListSort sort,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Nullable Instant finishedAfter,
        @Nullable Instant finishedBefore,
        @Nullable String environment,
        @Nullable GitLabDeploymentStatus status) {
    public static GitLabProjectDeploymentsListFilter empty() {
        return GitLabProjectDeploymentsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectDeploymentsListOrderBy::value)
                .value("sort", sort, GitLabProjectDeploymentsListSort::value)
                .value("updated_after", updatedAfter)
                .value("updated_before", updatedBefore)
                .value("finished_after", finishedAfter)
                .value("finished_before", finishedBefore)
                .text("environment", environment)
                .value("status", status, GitLabDeploymentStatus::value)
                .build();
    }
}
