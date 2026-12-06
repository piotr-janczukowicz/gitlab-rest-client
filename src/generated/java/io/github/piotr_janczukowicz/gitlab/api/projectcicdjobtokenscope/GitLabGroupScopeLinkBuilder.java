package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupScopeLinkBuilder {

    private Long sourceProjectId;
    private Long targetGroupId;

    private GitLabGroupScopeLinkBuilder() {}

    public static GitLabGroupScopeLinkBuilder builder() {
        return new GitLabGroupScopeLinkBuilder();
    }

    public static GitLabGroupScopeLinkBuilder builder(final GitLabGroupScopeLink from) {
        return new GitLabGroupScopeLinkBuilder()
                .sourceProjectId(from.sourceProjectId())
                .targetGroupId(from.targetGroupId());
    }

    public GitLabGroupScopeLinkBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabGroupScopeLinkBuilder targetGroupId(final Long targetGroupId) {
        this.targetGroupId = targetGroupId;
        return this;
    }

    public GitLabGroupScopeLink build() {
        return new GitLabGroupScopeLink(sourceProjectId, targetGroupId);
    }
}
