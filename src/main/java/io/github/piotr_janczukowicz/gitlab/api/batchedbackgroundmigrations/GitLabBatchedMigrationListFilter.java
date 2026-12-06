package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBatchedMigrationListFilter(
        @Nullable GitLabBatchedMigrationListDatabase database,
        @Nullable String jobClassName) {
    public static GitLabBatchedMigrationListFilter empty() {
        return GitLabBatchedMigrationListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("database", database, GitLabBatchedMigrationListDatabase::value)
                .text("job_class_name", jobClassName)
                .build();
    }
}
