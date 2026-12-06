package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter(String name, int version) {
    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter {
        requireNotBlank(name, "name");
    }

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter of(
            final String name, final int version) {
        return GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder.builder()
                .name(name)
                .version(version)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("name", name)
                .value("version", version)
                .build();
    }
}
