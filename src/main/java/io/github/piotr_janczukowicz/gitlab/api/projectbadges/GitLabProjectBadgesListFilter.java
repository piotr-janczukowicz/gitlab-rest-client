package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectBadgesListFilter(@Nullable String name) {
    public static GitLabProjectBadgesListFilter empty() {
        return GitLabProjectBadgesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("name", name).build();
    }
}
