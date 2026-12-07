package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter(
        @Nullable String fields,
        @Nullable String features,
        @Nullable GitLabProjectWorkItemsListWorkItemsLinkedItemsState state,
        @Nullable GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType linkType,
        @Nullable String cursor) {
    public GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter empty() {
        return GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("fields", fields)
                .text("features", features)
                .value("state", state, GitLabProjectWorkItemsListWorkItemsLinkedItemsState::value)
                .value("link_type", linkType, GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType::value)
                .text("cursor", cursor)
                .build();
    }
}
