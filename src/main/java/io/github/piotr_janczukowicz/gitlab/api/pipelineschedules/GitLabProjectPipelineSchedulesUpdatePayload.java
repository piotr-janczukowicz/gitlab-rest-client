package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineSchedulesUpdatePayload(
        @Nullable String description,
        @Nullable String ref,
        @Nullable String cron,
        @Nullable String cronTimezone,
        @Nullable Boolean active,
        @Nullable List<GitLabProjectPipelineSchedulesUpdateInput> inputs) {
    public GitLabProjectPipelineSchedulesUpdatePayload {
        inputs = ListUtils.copy(inputs);
    }
}
