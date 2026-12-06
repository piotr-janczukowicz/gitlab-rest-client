package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload(
        @Nullable String body, @Nullable Boolean resolved) {
    public GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload {
        if ((body == null && resolved == null) || (body != null && resolved != null)) {
            throw new IllegalArgumentException("exactly one of body or resolved is required");
        }
    }
}
