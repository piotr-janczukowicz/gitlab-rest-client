package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectStarringListFilter(@Nullable String search) {
    public static GitLabProjectStarringListFilter empty() {
        return GitLabProjectStarringListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("search", search).build();
    }
}
