package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireWholeMillis;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.EpochInstant;
import io.github.piotr_janczukowicz.json.EpochUnit;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectUpdateMlMlflowApiMlflowRunPayload(
        String runId,
        @Nullable GitLabProjectUpdateMlMlflowApiMlflowRunStatus status,

        @EpochInstant(EpochUnit.MILLIS) @Nullable Instant endTime) {
    public GitLabProjectUpdateMlMlflowApiMlflowRunPayload {
        requireNonNull(runId, "runId");
        requireWholeMillis(endTime, "endTime");
    }
}
