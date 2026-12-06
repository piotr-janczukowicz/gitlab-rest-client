package io.github.piotr_janczukowicz.gitlab.api.labels;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLabelsGetFilter(@Nullable Boolean includeAncestorGroups) {
    public static GitLabProjectLabelsGetFilter empty() {
        return GitLabProjectLabelsGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("include_ancestor_groups", includeAncestorGroups)
                .build();
    }
}
