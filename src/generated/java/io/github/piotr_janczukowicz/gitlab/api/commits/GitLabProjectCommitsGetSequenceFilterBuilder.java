package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsGetSequenceFilterBuilder {

    private Boolean firstParent;

    private GitLabProjectCommitsGetSequenceFilterBuilder() {}

    public static GitLabProjectCommitsGetSequenceFilterBuilder builder() {
        return new GitLabProjectCommitsGetSequenceFilterBuilder();
    }

    public static GitLabProjectCommitsGetSequenceFilterBuilder builder(final GitLabProjectCommitsGetSequenceFilter from) {
        return new GitLabProjectCommitsGetSequenceFilterBuilder()
                .firstParent(from.firstParent());
    }

    public GitLabProjectCommitsGetSequenceFilterBuilder firstParent(final Boolean firstParent) {
        this.firstParent = firstParent;
        return this;
    }

    public GitLabProjectCommitsGetSequenceFilter build() {
        return new GitLabProjectCommitsGetSequenceFilter(firstParent);
    }
}
