package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter(
        @Nullable String path) {
    public static GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter empty() {
        return GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("path", path).build();
    }
}
