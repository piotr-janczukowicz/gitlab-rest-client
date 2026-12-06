package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupBadgesListFilter(@Nullable String name) {
    public static GitLabGroupBadgesListFilter empty() {
        return GitLabGroupBadgesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("name", name).build();
    }
}
