package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineTriggersCreatePayload(
        String description, @Nullable Instant expiresAt) {
    public GitLabProjectPipelineTriggersCreatePayload {
        requireNonNull(description, "description");
    }
}
