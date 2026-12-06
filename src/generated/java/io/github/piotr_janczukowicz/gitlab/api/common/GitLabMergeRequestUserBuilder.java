package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestUserBuilder {

    private Boolean canMerge;

    private GitLabMergeRequestUserBuilder() {}

    public static GitLabMergeRequestUserBuilder builder() {
        return new GitLabMergeRequestUserBuilder();
    }

    public static GitLabMergeRequestUserBuilder builder(final GitLabMergeRequestUser from) {
        return new GitLabMergeRequestUserBuilder()
                .canMerge(from.canMerge());
    }

    public GitLabMergeRequestUserBuilder canMerge(final Boolean canMerge) {
        this.canMerge = canMerge;
        return this;
    }

    public GitLabMergeRequestUser build() {
        return new GitLabMergeRequestUser(canMerge);
    }
}
