package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsListWorkItemsChildrenFilter(
        @Nullable String fields,
        @Nullable String features,
        @Nullable GitLabGroupWorkItemsListWorkItemsChildrenState state,
        @Nullable String cursor) {
    public GitLabGroupWorkItemsListWorkItemsChildrenFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabGroupWorkItemsListWorkItemsChildrenFilter empty() {
        return GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("fields", fields)
                .text("features", features)
                .value("state", state, GitLabGroupWorkItemsListWorkItemsChildrenState::value)
                .text("cursor", cursor)
                .build();
    }
}
