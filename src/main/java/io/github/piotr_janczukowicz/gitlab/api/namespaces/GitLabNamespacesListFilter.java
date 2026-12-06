package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespacesListFilter(
        @Nullable String search,
        @Nullable Boolean ownedOnly,
        @Nullable Boolean topLevelOnly,
        @Nullable Boolean fullPathSearch,
        @Nullable String requestedHostedPlan) {
    public static GitLabNamespacesListFilter empty() {
        return GitLabNamespacesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("search", search)
                .value("owned_only", ownedOnly)
                .value("top_level_only", topLevelOnly)
                .value("full_path_search", fullPathSearch)
                .text("requested_hosted_plan", requestedHostedPlan)
                .build();
    }
}
