package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilter(
        @Nullable String experimentName) {
    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilter empty() {
        return GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("experiment_name", experimentName).build();
    }
}
