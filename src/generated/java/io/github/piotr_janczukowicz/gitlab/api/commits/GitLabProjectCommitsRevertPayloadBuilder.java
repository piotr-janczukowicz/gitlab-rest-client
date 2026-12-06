package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsRevertPayloadBuilder {

    private String branch;
    private Boolean dryRun;

    private GitLabProjectCommitsRevertPayloadBuilder() {}

    public static GitLabProjectCommitsRevertPayloadBuilder builder() {
        return new GitLabProjectCommitsRevertPayloadBuilder();
    }

    public static GitLabProjectCommitsRevertPayloadBuilder builder(final GitLabProjectCommitsRevertPayload from) {
        return new GitLabProjectCommitsRevertPayloadBuilder()
                .branch(from.branch())
                .dryRun(from.dryRun());
    }

    public GitLabProjectCommitsRevertPayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectCommitsRevertPayloadBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitLabProjectCommitsRevertPayload build() {
        return new GitLabProjectCommitsRevertPayload(branch, dryRun);
    }
}
