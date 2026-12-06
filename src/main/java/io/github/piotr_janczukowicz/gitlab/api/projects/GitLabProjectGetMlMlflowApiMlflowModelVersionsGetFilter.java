package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter(String name, String version) {
    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter {
        requireNotBlank(name, "name");
        requireNotBlank(version, "version");
    }

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilter of(final String name, final String version) {
        return GitLabProjectGetMlMlflowApiMlflowModelVersionsGetFilterBuilder.builder()
                .name(name)
                .version(version)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("name", name)
                .text("version", version)
                .build();
    }
}
