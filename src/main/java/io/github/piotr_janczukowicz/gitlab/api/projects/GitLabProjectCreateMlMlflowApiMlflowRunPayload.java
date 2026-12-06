package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireWholeMillis;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.EpochInstant;
import io.github.piotr_janczukowicz.json.EpochUnit;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateMlMlflowApiMlflowRunPayload(
        long experimentId,

        @EpochInstant(EpochUnit.MILLIS) @Nullable Instant startTime,
        @Nullable String userId,
        @Nullable List<GitLabProjectCreateMlMlflowApiMlflowRunTag> tags,
        @Nullable String runName) {
    public GitLabProjectCreateMlMlflowApiMlflowRunPayload {
        requireWholeMillis(startTime, "startTime");
        tags = ListUtils.copy(tags);
    }
}
