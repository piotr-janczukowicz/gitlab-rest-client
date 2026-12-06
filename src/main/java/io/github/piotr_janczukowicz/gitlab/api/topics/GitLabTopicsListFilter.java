package io.github.piotr_janczukowicz.gitlab.api.topics;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTopicsListFilter(
        @Nullable String search,
        @Nullable Boolean withoutProjects,
        @Nullable Long organizationId) {
    public static GitLabTopicsListFilter empty() {
        return GitLabTopicsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("search", search)
                .value("without_projects", withoutProjects)
                .value("organization_id", organizationId)
                .build();
    }
}
