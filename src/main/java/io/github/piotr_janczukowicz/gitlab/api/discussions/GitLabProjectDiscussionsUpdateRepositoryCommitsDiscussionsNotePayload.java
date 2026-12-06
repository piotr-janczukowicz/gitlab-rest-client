package io.github.piotr_janczukowicz.gitlab.api.discussions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload(
        @Nullable String body, @Nullable Boolean resolved) {
    public GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload {
        if ((body == null && resolved == null) || (body != null && resolved != null)) {
            throw new IllegalArgumentException("exactly one of body or resolved is required");
        }
    }
}
