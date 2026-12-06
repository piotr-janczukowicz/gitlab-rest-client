package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelinesListFilter(
        @Nullable GitLabProjectPipelinesListSource source,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable GitLabProjectPipelinesListOrderBy orderBy,
        @Nullable GitLabProjectPipelinesListSort sort,
        @Nullable String cursor) {
    public static GitLabProjectPipelinesListFilter empty() {
        return GitLabProjectPipelinesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("source", source, GitLabProjectPipelinesListSource::value)
                .value("created_before", createdBefore)
                .value("created_after", createdAfter)
                .value("order_by", orderBy, GitLabProjectPipelinesListOrderBy::value)
                .value("sort", sort, GitLabProjectPipelinesListSort::value)
                .text("cursor", cursor)
                .build();
    }
}
