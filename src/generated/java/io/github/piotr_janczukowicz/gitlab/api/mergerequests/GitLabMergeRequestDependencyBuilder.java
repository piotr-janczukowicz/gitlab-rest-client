package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;

@Generated
public final class GitLabMergeRequestDependencyBuilder {

    private Long id;
    private GitLabMergeRequestBasic blockingMergeRequest;
    private GitLabMergeRequestBasic blockedMergeRequest;
    private Long projectId;

    private GitLabMergeRequestDependencyBuilder() {}

    public static GitLabMergeRequestDependencyBuilder builder() {
        return new GitLabMergeRequestDependencyBuilder();
    }

    public static GitLabMergeRequestDependencyBuilder builder(final GitLabMergeRequestDependency from) {
        return new GitLabMergeRequestDependencyBuilder()
                .id(from.id())
                .blockingMergeRequest(from.blockingMergeRequest())
                .blockedMergeRequest(from.blockedMergeRequest())
                .projectId(from.projectId());
    }

    public GitLabMergeRequestDependencyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestDependencyBuilder blockingMergeRequest(final GitLabMergeRequestBasic blockingMergeRequest) {
        this.blockingMergeRequest = blockingMergeRequest;
        return this;
    }

    public GitLabMergeRequestDependencyBuilder blockedMergeRequest(final GitLabMergeRequestBasic blockedMergeRequest) {
        this.blockedMergeRequest = blockedMergeRequest;
        return this;
    }

    public GitLabMergeRequestDependencyBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestDependency build() {
        return new GitLabMergeRequestDependency(id, blockingMergeRequest, blockedMergeRequest, projectId);
    }
}
