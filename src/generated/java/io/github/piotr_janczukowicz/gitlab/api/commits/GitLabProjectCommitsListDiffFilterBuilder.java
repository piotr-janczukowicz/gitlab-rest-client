package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsListDiffFilterBuilder {

    private Boolean unidiff;

    private GitLabProjectCommitsListDiffFilterBuilder() {}

    public static GitLabProjectCommitsListDiffFilterBuilder builder() {
        return new GitLabProjectCommitsListDiffFilterBuilder();
    }

    public static GitLabProjectCommitsListDiffFilterBuilder builder(final GitLabProjectCommitsListDiffFilter from) {
        return new GitLabProjectCommitsListDiffFilterBuilder()
                .unidiff(from.unidiff());
    }

    public GitLabProjectCommitsListDiffFilterBuilder unidiff(final Boolean unidiff) {
        this.unidiff = unidiff;
        return this;
    }

    public GitLabProjectCommitsListDiffFilter build() {
        return new GitLabProjectCommitsListDiffFilter(unidiff);
    }
}
