package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineSchedulesListFilterBuilder {

    private GitLabProjectPipelineSchedulesListScope scope;

    private GitLabProjectPipelineSchedulesListFilterBuilder() {}

    public static GitLabProjectPipelineSchedulesListFilterBuilder builder() {
        return new GitLabProjectPipelineSchedulesListFilterBuilder();
    }

    public static GitLabProjectPipelineSchedulesListFilterBuilder builder(final GitLabProjectPipelineSchedulesListFilter from) {
        return new GitLabProjectPipelineSchedulesListFilterBuilder()
                .scope(from.scope());
    }

    public GitLabProjectPipelineSchedulesListFilterBuilder scope(final GitLabProjectPipelineSchedulesListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectPipelineSchedulesListFilter build() {
        return new GitLabProjectPipelineSchedulesListFilter(scope);
    }
}
