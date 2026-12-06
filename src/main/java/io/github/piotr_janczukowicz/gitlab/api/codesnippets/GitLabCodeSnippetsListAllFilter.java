package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSnippetsListAllFilter(
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable String repositoryStorage) {
    public static GitLabCodeSnippetsListAllFilter empty() {
        return GitLabCodeSnippetsListAllFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .text("repository_storage", repositoryStorage)
                .build();
    }
}
