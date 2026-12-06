package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectModelRegistryCallFileByPathFilter(
        @Nullable GitLabProjectModelRegistryCallFileByPathStatus status) {
    public static GitLabProjectModelRegistryCallFileByPathFilter empty() {
        return GitLabProjectModelRegistryCallFileByPathFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("status", status, GitLabProjectModelRegistryCallFileByPathStatus::value)
                .build();
    }
}
