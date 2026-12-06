package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsListRefsFilterBuilder {

    private GitLabProjectCommitsListRefsType type;

    private GitLabProjectCommitsListRefsFilterBuilder() {}

    public static GitLabProjectCommitsListRefsFilterBuilder builder() {
        return new GitLabProjectCommitsListRefsFilterBuilder();
    }

    public static GitLabProjectCommitsListRefsFilterBuilder builder(final GitLabProjectCommitsListRefsFilter from) {
        return new GitLabProjectCommitsListRefsFilterBuilder()
                .type(from.type());
    }

    public GitLabProjectCommitsListRefsFilterBuilder type(final GitLabProjectCommitsListRefsType type) {
        this.type = type;
        return this;
    }

    public GitLabProjectCommitsListRefsFilter build() {
        return new GitLabProjectCommitsListRefsFilter(type);
    }
}
