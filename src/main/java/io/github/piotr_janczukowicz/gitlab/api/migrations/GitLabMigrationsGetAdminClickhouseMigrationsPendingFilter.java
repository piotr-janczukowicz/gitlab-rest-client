package io.github.piotr_janczukowicz.gitlab.api.migrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter(
        @Nullable GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase database) {
    public static GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter empty() {
        return GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("database", database, GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase::value)
                .build();
    }
}
