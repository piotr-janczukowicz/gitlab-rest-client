package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import java.time.Instant;

@Generated
public final class GitLabProjectPipelineSchedulesListPipelinesFilterBuilder {

    private GitLabProjectPipelineSchedulesListPipelinesScope scope;
    private GitLabPipelineStatus status;
    private Instant updatedBefore;
    private Instant updatedAfter;
    private Instant createdBefore;
    private Instant createdAfter;
    private GitLabProjectPipelineSchedulesListPipelinesSort sort;

    private GitLabProjectPipelineSchedulesListPipelinesFilterBuilder() {}

    public static GitLabProjectPipelineSchedulesListPipelinesFilterBuilder builder() {
        return new GitLabProjectPipelineSchedulesListPipelinesFilterBuilder();
    }

    public static GitLabProjectPipelineSchedulesListPipelinesFilterBuilder builder(final GitLabProjectPipelineSchedulesListPipelinesFilter from) {
        return new GitLabProjectPipelineSchedulesListPipelinesFilterBuilder()
                .scope(from.scope())
                .status(from.status())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .sort(from.sort());
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilterBuilder scope(final GitLabProjectPipelineSchedulesListPipelinesScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilterBuilder status(final GitLabPipelineStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilterBuilder sort(final GitLabProjectPipelineSchedulesListPipelinesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPipelineSchedulesListPipelinesFilter build() {
        return new GitLabProjectPipelineSchedulesListPipelinesFilter(scope, status, updatedBefore, updatedAfter, createdBefore, createdAfter, sort);
    }
}
