package io.github.piotr_janczukowicz.gitlab.api.repositorysubmodules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositorySubmodulesUpdatePayloadBuilder {

    private String commitSha;
    private String branch;
    private String commitMessage;

    private GitLabProjectRepositorySubmodulesUpdatePayloadBuilder() {}

    public static GitLabProjectRepositorySubmodulesUpdatePayloadBuilder builder() {
        return new GitLabProjectRepositorySubmodulesUpdatePayloadBuilder();
    }

    public static GitLabProjectRepositorySubmodulesUpdatePayloadBuilder builder(final GitLabProjectRepositorySubmodulesUpdatePayload from) {
        return new GitLabProjectRepositorySubmodulesUpdatePayloadBuilder()
                .commitSha(from.commitSha())
                .branch(from.branch())
                .commitMessage(from.commitMessage());
    }

    public GitLabProjectRepositorySubmodulesUpdatePayloadBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitLabProjectRepositorySubmodulesUpdatePayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectRepositorySubmodulesUpdatePayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabProjectRepositorySubmodulesUpdatePayload build() {
        return new GitLabProjectRepositorySubmodulesUpdatePayload(commitSha, branch, commitMessage);
    }
}
