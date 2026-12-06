package io.github.piotr_janczukowicz.gitlab.api.migrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMigrationsCallPendingFilter(@Nullable GitLabMigrationsCallPendingDatabase database) {
    public static GitLabMigrationsCallPendingFilter empty() {
        return GitLabMigrationsCallPendingFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("database", database, GitLabMigrationsCallPendingDatabase::value)
                .build();
    }
}
