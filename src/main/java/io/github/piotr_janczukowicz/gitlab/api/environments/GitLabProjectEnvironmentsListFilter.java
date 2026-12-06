package io.github.piotr_janczukowicz.gitlab.api.environments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEnvironmentsListFilter(
        @Nullable String name,
        @Nullable String search,
        @Nullable GitLabProjectEnvironmentsListStates states) {
    public GitLabProjectEnvironmentsListFilter {
        requireMinLength(search, 3, "search");
    }

    public static GitLabProjectEnvironmentsListFilter empty() {
        return GitLabProjectEnvironmentsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("name", name)
                .text("search", search)
                .value("states", states, GitLabProjectEnvironmentsListStates::value)
                .build();
    }
}
