package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsGetFilterBuilder {

    private Boolean stats;

    private GitLabProjectCommitsGetFilterBuilder() {}

    public static GitLabProjectCommitsGetFilterBuilder builder() {
        return new GitLabProjectCommitsGetFilterBuilder();
    }

    public static GitLabProjectCommitsGetFilterBuilder builder(final GitLabProjectCommitsGetFilter from) {
        return new GitLabProjectCommitsGetFilterBuilder()
                .stats(from.stats());
    }

    public GitLabProjectCommitsGetFilterBuilder stats(final Boolean stats) {
        this.stats = stats;
        return this;
    }

    public GitLabProjectCommitsGetFilter build() {
        return new GitLabProjectCommitsGetFilter(stats);
    }
}
