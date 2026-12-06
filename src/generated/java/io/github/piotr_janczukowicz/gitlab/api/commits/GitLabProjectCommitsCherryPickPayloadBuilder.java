package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsCherryPickPayloadBuilder {

    private String branch;
    private Boolean dryRun;
    private String message;

    private GitLabProjectCommitsCherryPickPayloadBuilder() {}

    public static GitLabProjectCommitsCherryPickPayloadBuilder builder() {
        return new GitLabProjectCommitsCherryPickPayloadBuilder();
    }

    public static GitLabProjectCommitsCherryPickPayloadBuilder builder(final GitLabProjectCommitsCherryPickPayload from) {
        return new GitLabProjectCommitsCherryPickPayloadBuilder()
                .branch(from.branch())
                .dryRun(from.dryRun())
                .message(from.message());
    }

    public GitLabProjectCommitsCherryPickPayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectCommitsCherryPickPayloadBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitLabProjectCommitsCherryPickPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabProjectCommitsCherryPickPayload build() {
        return new GitLabProjectCommitsCherryPickPayload(branch, dryRun, message);
    }
}
