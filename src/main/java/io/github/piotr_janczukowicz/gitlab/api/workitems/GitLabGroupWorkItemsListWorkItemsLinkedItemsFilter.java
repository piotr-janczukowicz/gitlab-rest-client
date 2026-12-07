package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter(
        @Nullable String fields,
        @Nullable String features,
        @Nullable GitLabGroupWorkItemsListWorkItemsLinkedItemsState state,
        @Nullable GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType linkType,
        @Nullable String cursor) {
    public GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter empty() {
        return GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("fields", fields)
                .text("features", features)
                .value("state", state, GitLabGroupWorkItemsListWorkItemsLinkedItemsState::value)
                .value("link_type", linkType, GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType::value)
                .text("cursor", cursor)
                .build();
    }
}
