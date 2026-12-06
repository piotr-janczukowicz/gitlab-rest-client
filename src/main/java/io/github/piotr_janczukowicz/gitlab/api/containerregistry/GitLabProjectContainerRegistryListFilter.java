package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectContainerRegistryListFilter(
        @Nullable Boolean tags, @Nullable Boolean tagsCount) {
    public static GitLabProjectContainerRegistryListFilter empty() {
        return GitLabProjectContainerRegistryListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("tags", tags)
                .value("tags_count", tagsCount)
                .build();
    }
}
