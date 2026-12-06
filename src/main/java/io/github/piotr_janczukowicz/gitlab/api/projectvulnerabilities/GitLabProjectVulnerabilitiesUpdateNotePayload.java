package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectVulnerabilitiesUpdateNotePayload(
        @Nullable String body, @Deprecated @Nullable Boolean confidential) {
    public GitLabProjectVulnerabilitiesUpdateNotePayload {
        requireMinLength(body, 1, "body");
    }
}
