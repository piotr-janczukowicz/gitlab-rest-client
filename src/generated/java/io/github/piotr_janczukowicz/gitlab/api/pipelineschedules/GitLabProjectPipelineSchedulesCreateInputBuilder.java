package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineSchedulesCreateInputBuilder {

    private String name;
    private GitLabProjectPipelineSchedulesCreateInputValue value;

    private GitLabProjectPipelineSchedulesCreateInputBuilder() {}

    public static GitLabProjectPipelineSchedulesCreateInputBuilder builder() {
        return new GitLabProjectPipelineSchedulesCreateInputBuilder();
    }

    public static GitLabProjectPipelineSchedulesCreateInputBuilder builder(final GitLabProjectPipelineSchedulesCreateInput from) {
        return new GitLabProjectPipelineSchedulesCreateInputBuilder()
                .name(from.name())
                .value(from.value());
    }

    public GitLabProjectPipelineSchedulesCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreateInputBuilder value(final GitLabProjectPipelineSchedulesCreateInputValue value) {
        this.value = value;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreateInput build() {
        return new GitLabProjectPipelineSchedulesCreateInput(name, value);
    }
}
