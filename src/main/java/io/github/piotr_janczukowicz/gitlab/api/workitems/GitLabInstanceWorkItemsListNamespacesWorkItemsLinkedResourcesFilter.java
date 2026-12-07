package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter(
        @Nullable String cursor) {
    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter empty() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("cursor", cursor).build();
    }
}
