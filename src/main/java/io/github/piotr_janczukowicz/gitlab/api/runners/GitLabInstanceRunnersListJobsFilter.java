package io.github.piotr_janczukowicz.gitlab.api.runners;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersListJobsFilter(
        @Nullable String systemId,
        @Nullable GitLabJobStatus status,
        @Nullable String cursor) {
    public static GitLabInstanceRunnersListJobsFilter empty() {
        return GitLabInstanceRunnersListJobsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("system_id", systemId)
                .value("status", status, GitLabJobStatus::value)
                .text("cursor", cursor)
                .build();
    }
}
