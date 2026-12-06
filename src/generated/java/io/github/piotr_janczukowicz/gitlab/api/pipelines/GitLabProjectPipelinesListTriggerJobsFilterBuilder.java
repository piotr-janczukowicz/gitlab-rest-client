package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectPipelinesListTriggerJobsFilterBuilder {

    private List<String> scope;

    private GitLabProjectPipelinesListTriggerJobsFilterBuilder() {}

    public static GitLabProjectPipelinesListTriggerJobsFilterBuilder builder() {
        return new GitLabProjectPipelinesListTriggerJobsFilterBuilder();
    }

    public static GitLabProjectPipelinesListTriggerJobsFilterBuilder builder(final GitLabProjectPipelinesListTriggerJobsFilter from) {
        return new GitLabProjectPipelinesListTriggerJobsFilterBuilder()
                .scope(from.scope());
    }

    public GitLabProjectPipelinesListTriggerJobsFilterBuilder scope(final List<String> scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectPipelinesListTriggerJobsFilter build() {
        return new GitLabProjectPipelinesListTriggerJobsFilter(scope);
    }
}
