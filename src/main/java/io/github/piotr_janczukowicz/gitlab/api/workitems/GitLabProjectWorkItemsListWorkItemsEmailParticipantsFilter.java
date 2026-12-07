package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter(
        @Nullable String fields, @Nullable String cursor) {
    public GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter empty() {
        return GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("fields", fields)
                .text("cursor", cursor)
                .build();
    }
}
