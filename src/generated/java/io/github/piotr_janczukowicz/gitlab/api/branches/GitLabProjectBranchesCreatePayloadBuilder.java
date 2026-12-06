package io.github.piotr_janczukowicz.gitlab.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBranchesCreatePayloadBuilder {

    private String branch;
    private String ref;

    private GitLabProjectBranchesCreatePayloadBuilder() {}

    public static GitLabProjectBranchesCreatePayloadBuilder builder() {
        return new GitLabProjectBranchesCreatePayloadBuilder();
    }

    public static GitLabProjectBranchesCreatePayloadBuilder builder(final GitLabProjectBranchesCreatePayload from) {
        return new GitLabProjectBranchesCreatePayloadBuilder()
                .branch(from.branch())
                .ref(from.ref());
    }

    public GitLabProjectBranchesCreatePayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectBranchesCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectBranchesCreatePayload build() {
        return new GitLabProjectBranchesCreatePayload(branch, ref);
    }
}
