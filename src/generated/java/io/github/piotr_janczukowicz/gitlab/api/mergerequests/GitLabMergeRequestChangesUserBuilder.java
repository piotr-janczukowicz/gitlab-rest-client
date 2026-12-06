package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestChangesUserBuilder {

    private Boolean canMerge;

    private GitLabMergeRequestChangesUserBuilder() {}

    public static GitLabMergeRequestChangesUserBuilder builder() {
        return new GitLabMergeRequestChangesUserBuilder();
    }

    public static GitLabMergeRequestChangesUserBuilder builder(final GitLabMergeRequestChangesUser from) {
        return new GitLabMergeRequestChangesUserBuilder()
                .canMerge(from.canMerge());
    }

    public GitLabMergeRequestChangesUserBuilder canMerge(final Boolean canMerge) {
        this.canMerge = canMerge;
        return this;
    }

    public GitLabMergeRequestChangesUser build() {
        return new GitLabMergeRequestChangesUser(canMerge);
    }
}
