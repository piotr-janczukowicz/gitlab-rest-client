package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesGetHealthFilter(
        @Nullable Boolean generate) {
    public static GitLabProjectRepositoriesGetHealthFilter empty() {
        return GitLabProjectRepositoriesGetHealthFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("generate", generate).build();
    }
}
