package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineSchedulesCreatePayload(
        String description,
        String ref,
        String cron,
        @Nullable String cronTimezone,
        @Nullable Boolean active,
        @Nullable List<GitLabProjectPipelineSchedulesCreateInput> inputs) {
    public GitLabProjectPipelineSchedulesCreatePayload {
        requireNonNull(description, "description");
        requireNonNull(ref, "ref");
        requireMinLength(ref, 1, "ref");
        requireNonNull(cron, "cron");
        inputs = ListUtils.copy(inputs);
    }
}
