package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectJobsListPipelinesJobsFilterBuilder {

    private Boolean includeRetried;
    private List<String> scope;

    private GitLabProjectJobsListPipelinesJobsFilterBuilder() {}

    public static GitLabProjectJobsListPipelinesJobsFilterBuilder builder() {
        return new GitLabProjectJobsListPipelinesJobsFilterBuilder();
    }

    public static GitLabProjectJobsListPipelinesJobsFilterBuilder builder(final GitLabProjectJobsListPipelinesJobsFilter from) {
        return new GitLabProjectJobsListPipelinesJobsFilterBuilder()
                .includeRetried(from.includeRetried())
                .scope(from.scope());
    }

    public GitLabProjectJobsListPipelinesJobsFilterBuilder includeRetried(final Boolean includeRetried) {
        this.includeRetried = includeRetried;
        return this;
    }

    public GitLabProjectJobsListPipelinesJobsFilterBuilder scope(final List<String> scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectJobsListPipelinesJobsFilter build() {
        return new GitLabProjectJobsListPipelinesJobsFilter(includeRetried, scope);
    }
}
