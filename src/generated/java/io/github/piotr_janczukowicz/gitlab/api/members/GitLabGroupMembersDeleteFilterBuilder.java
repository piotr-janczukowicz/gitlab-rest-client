package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMembersDeleteFilterBuilder {

    private Boolean skipSubresources;
    private Boolean unassignIssuables;

    private GitLabGroupMembersDeleteFilterBuilder() {}

    public static GitLabGroupMembersDeleteFilterBuilder builder() {
        return new GitLabGroupMembersDeleteFilterBuilder();
    }

    public static GitLabGroupMembersDeleteFilterBuilder builder(final GitLabGroupMembersDeleteFilter from) {
        return new GitLabGroupMembersDeleteFilterBuilder()
                .skipSubresources(from.skipSubresources())
                .unassignIssuables(from.unassignIssuables());
    }

    public GitLabGroupMembersDeleteFilterBuilder skipSubresources(final Boolean skipSubresources) {
        this.skipSubresources = skipSubresources;
        return this;
    }

    public GitLabGroupMembersDeleteFilterBuilder unassignIssuables(final Boolean unassignIssuables) {
        this.unassignIssuables = unassignIssuables;
        return this;
    }

    public GitLabGroupMembersDeleteFilter build() {
        return new GitLabGroupMembersDeleteFilter(skipSubresources, unassignIssuables);
    }
}
