package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineSchedulesUpdateInput(
        String name, @Nullable Boolean destroy, GitLabProjectPipelineSchedulesUpdateInputValue value) {
    public GitLabProjectPipelineSchedulesUpdateInput {
        requireNonNull(name, "name");
        requireNonNull(value, "value");
    }
}
