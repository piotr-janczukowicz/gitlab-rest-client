package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineSchedulesCreateInput(
        String name, GitLabProjectPipelineSchedulesCreateInputValue value) {
    public GitLabProjectPipelineSchedulesCreateInput {
        requireNonNull(name, "name");
        requireNonNull(value, "value");
    }
}
