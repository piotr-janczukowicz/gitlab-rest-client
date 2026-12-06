package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBatchedBackgroundMigrationsGetFilter(
        @Nullable GitLabBatchedBackgroundMigrationsGetDatabase database) {
    public static GitLabBatchedBackgroundMigrationsGetFilter empty() {
        return GitLabBatchedBackgroundMigrationsGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("database", database, GitLabBatchedBackgroundMigrationsGetDatabase::value)
                .build();
    }
}
