package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLabelsGetFilter(
        @Nullable Boolean includeAncestorGroups,
        @Nullable Boolean includeDescendantGroups,
        @Nullable Boolean onlyGroupLabels) {
    public static GitLabGroupLabelsGetFilter empty() {
        return GitLabGroupLabelsGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("include_ancestor_groups", includeAncestorGroups)
                .value("include_descendant_groups", includeDescendantGroups)
                .value("only_group_labels", onlyGroupLabels)
                .build();
    }
}
