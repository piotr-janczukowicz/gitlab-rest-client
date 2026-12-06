package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineSchedulesUpdateInputBuilder {

    private String name;
    private Boolean destroy;
    private GitLabProjectPipelineSchedulesUpdateInputValue value;

    private GitLabProjectPipelineSchedulesUpdateInputBuilder() {}

    public static GitLabProjectPipelineSchedulesUpdateInputBuilder builder() {
        return new GitLabProjectPipelineSchedulesUpdateInputBuilder();
    }

    public static GitLabProjectPipelineSchedulesUpdateInputBuilder builder(final GitLabProjectPipelineSchedulesUpdateInput from) {
        return new GitLabProjectPipelineSchedulesUpdateInputBuilder()
                .name(from.name())
                .destroy(from.destroy())
                .value(from.value());
    }

    public GitLabProjectPipelineSchedulesUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdateInputBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdateInputBuilder value(final GitLabProjectPipelineSchedulesUpdateInputValue value) {
        this.value = value;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdateInput build() {
        return new GitLabProjectPipelineSchedulesUpdateInput(name, destroy, value);
    }
}
