package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter(
        @Nullable String experimentId) {
    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter empty() {
        return GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("experiment_id", experimentId).build();
    }
}
