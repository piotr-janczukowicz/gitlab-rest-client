package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter(
        @Nullable String name, @Nullable String alias) {
    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter empty() {
        return GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("name", name).text("alias", alias).build();
    }
}
