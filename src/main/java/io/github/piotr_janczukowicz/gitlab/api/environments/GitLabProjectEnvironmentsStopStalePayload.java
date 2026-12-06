package io.github.piotr_janczukowicz.gitlab.api.environments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEnvironmentsStopStalePayload(Instant before) {
    public GitLabProjectEnvironmentsStopStalePayload {
        requireNonNull(before, "before");
    }
}
