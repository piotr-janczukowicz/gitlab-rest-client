package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectScopeLinkBuilder {

    private Long sourceProjectId;
    private Long targetProjectId;

    private GitLabProjectScopeLinkBuilder() {}

    public static GitLabProjectScopeLinkBuilder builder() {
        return new GitLabProjectScopeLinkBuilder();
    }

    public static GitLabProjectScopeLinkBuilder builder(final GitLabProjectScopeLink from) {
        return new GitLabProjectScopeLinkBuilder()
                .sourceProjectId(from.sourceProjectId())
                .targetProjectId(from.targetProjectId());
    }

    public GitLabProjectScopeLinkBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabProjectScopeLinkBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabProjectScopeLink build() {
        return new GitLabProjectScopeLink(sourceProjectId, targetProjectId);
    }
}
