package io.github.piotr_janczukowicz.gitlab.api.notes;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNotesUpdateRequestsNotesPayload(
        @Nullable String body, @Deprecated @Nullable Boolean confidential) {
    public GitLabProjectNotesUpdateRequestsNotesPayload {
        requireMinLength(body, 1, "body");
    }
}
