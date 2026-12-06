package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;

@Generated
public final class GitLabInstanceRunnersListJobsFilterBuilder {

    private String systemId;
    private GitLabJobStatus status;
    private String cursor;

    private GitLabInstanceRunnersListJobsFilterBuilder() {}

    public static GitLabInstanceRunnersListJobsFilterBuilder builder() {
        return new GitLabInstanceRunnersListJobsFilterBuilder();
    }

    public static GitLabInstanceRunnersListJobsFilterBuilder builder(final GitLabInstanceRunnersListJobsFilter from) {
        return new GitLabInstanceRunnersListJobsFilterBuilder()
                .systemId(from.systemId())
                .status(from.status())
                .cursor(from.cursor());
    }

    public GitLabInstanceRunnersListJobsFilterBuilder systemId(final String systemId) {
        this.systemId = systemId;
        return this;
    }

    public GitLabInstanceRunnersListJobsFilterBuilder status(final GitLabJobStatus status) {
        this.status = status;
        return this;
    }

    public GitLabInstanceRunnersListJobsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceRunnersListJobsFilter build() {
        return new GitLabInstanceRunnersListJobsFilter(systemId, status, cursor);
    }
}
