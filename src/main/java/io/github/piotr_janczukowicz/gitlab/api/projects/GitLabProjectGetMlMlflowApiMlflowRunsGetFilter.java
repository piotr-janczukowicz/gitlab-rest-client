package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowRunsGetFilter(
        String runId, @Nullable String runUuid) {
    public GitLabProjectGetMlMlflowApiMlflowRunsGetFilter {
        requireNotBlank(runId, "runId");
    }

    public static GitLabProjectGetMlMlflowApiMlflowRunsGetFilter of(final String runId) {
        return GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder()
                .runId(runId)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("run_id", runId)
                .text("run_uuid", runUuid)
                .build();
    }
}
