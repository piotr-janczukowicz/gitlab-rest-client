package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectContainerRegistryDeleteTagFilter(
        @Nullable String nameRegexDelete,
        @Deprecated @Nullable String nameRegex,
        @Nullable String nameRegexKeep,
        @Nullable Integer keepN,
        @Nullable String olderThan) {
    public static GitLabProjectContainerRegistryDeleteTagFilter empty() {
        return GitLabProjectContainerRegistryDeleteTagFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("name_regex_delete", nameRegexDelete)
                .text("name_regex", nameRegex)
                .text("name_regex_keep", nameRegexKeep)
                .value("keep_n", keepN)
                .text("older_than", olderThan)
                .build();
    }
}
