package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectVulnerabilitiesCreateNotePayload(
        String body,
        @Deprecated @Nullable Boolean confidential,
        @Nullable Boolean internal,

        @Nullable Instant createdAt,
        @Nullable String mergeRequestDiffHeadSha) {
    public GitLabProjectVulnerabilitiesCreateNotePayload {
        requireNonNull(body, "body");
    }
}
