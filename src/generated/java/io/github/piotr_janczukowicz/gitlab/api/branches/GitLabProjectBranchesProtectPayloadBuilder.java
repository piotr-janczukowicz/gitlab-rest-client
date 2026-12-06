package io.github.piotr_janczukowicz.gitlab.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBranchesProtectPayloadBuilder {

    private Boolean developersCanPush;
    private Boolean developersCanMerge;

    private GitLabProjectBranchesProtectPayloadBuilder() {}

    public static GitLabProjectBranchesProtectPayloadBuilder builder() {
        return new GitLabProjectBranchesProtectPayloadBuilder();
    }

    public static GitLabProjectBranchesProtectPayloadBuilder builder(final GitLabProjectBranchesProtectPayload from) {
        return new GitLabProjectBranchesProtectPayloadBuilder()
                .developersCanPush(from.developersCanPush())
                .developersCanMerge(from.developersCanMerge());
    }

    public GitLabProjectBranchesProtectPayloadBuilder developersCanPush(final Boolean developersCanPush) {
        this.developersCanPush = developersCanPush;
        return this;
    }

    public GitLabProjectBranchesProtectPayloadBuilder developersCanMerge(final Boolean developersCanMerge) {
        this.developersCanMerge = developersCanMerge;
        return this;
    }

    public GitLabProjectBranchesProtectPayload build() {
        return new GitLabProjectBranchesProtectPayload(developersCanPush, developersCanMerge);
    }
}
