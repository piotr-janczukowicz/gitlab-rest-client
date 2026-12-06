package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDraftNotesUpdatePayload(
        @Nullable String note, @Nullable GitLabProjectDraftNotesUpdatePosition position) {
    public GitLabProjectDraftNotesUpdatePayload {
        requireMinLength(note, 1, "note");
    }
}
