package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter(
        @Nullable String fields,
        @Nullable String features,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState state,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType linkType,
        @Nullable String cursor) {
    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter empty() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("fields", fields)
                .text("features", features)
                .value("state", state, GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState::value)
                .value("link_type", linkType, GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType::value)
                .text("cursor", cursor)
                .build();
    }
}
