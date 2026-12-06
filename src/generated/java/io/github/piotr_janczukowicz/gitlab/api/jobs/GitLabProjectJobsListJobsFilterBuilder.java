package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import java.util.List;

@Generated
public final class GitLabProjectJobsListJobsFilterBuilder {

    private List<GitLabJobStatus> scope;
    private String ref;

    private GitLabProjectJobsListJobsFilterBuilder() {}

    public static GitLabProjectJobsListJobsFilterBuilder builder() {
        return new GitLabProjectJobsListJobsFilterBuilder();
    }

    public static GitLabProjectJobsListJobsFilterBuilder builder(final GitLabProjectJobsListJobsFilter from) {
        return new GitLabProjectJobsListJobsFilterBuilder()
                .scope(from.scope())
                .ref(from.ref());
    }

    public GitLabProjectJobsListJobsFilterBuilder scope(final List<GitLabJobStatus> scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectJobsListJobsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectJobsListJobsFilter build() {
        return new GitLabProjectJobsListJobsFilter(scope, ref);
    }
}
