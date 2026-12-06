package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDraftNotesCreatePayload(
        String note,
        @Nullable String inReplyToDiscussionId,
        @Nullable String commitId,
        @Nullable Boolean resolveDiscussion,
        @Nullable GitLabProjectDraftNotesCreatePosition position) {
    public GitLabProjectDraftNotesCreatePayload {
        requireNonNull(note, "note");
    }
}
