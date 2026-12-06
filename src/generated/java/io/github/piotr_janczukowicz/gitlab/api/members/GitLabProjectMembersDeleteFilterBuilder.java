package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMembersDeleteFilterBuilder {

    private Boolean skipSubresources;
    private Boolean unassignIssuables;

    private GitLabProjectMembersDeleteFilterBuilder() {}

    public static GitLabProjectMembersDeleteFilterBuilder builder() {
        return new GitLabProjectMembersDeleteFilterBuilder();
    }

    public static GitLabProjectMembersDeleteFilterBuilder builder(final GitLabProjectMembersDeleteFilter from) {
        return new GitLabProjectMembersDeleteFilterBuilder()
                .skipSubresources(from.skipSubresources())
                .unassignIssuables(from.unassignIssuables());
    }

    public GitLabProjectMembersDeleteFilterBuilder skipSubresources(final Boolean skipSubresources) {
        this.skipSubresources = skipSubresources;
        return this;
    }

    public GitLabProjectMembersDeleteFilterBuilder unassignIssuables(final Boolean unassignIssuables) {
        this.unassignIssuables = unassignIssuables;
        return this;
    }

    public GitLabProjectMembersDeleteFilter build() {
        return new GitLabProjectMembersDeleteFilter(skipSubresources, unassignIssuables);
    }
}
