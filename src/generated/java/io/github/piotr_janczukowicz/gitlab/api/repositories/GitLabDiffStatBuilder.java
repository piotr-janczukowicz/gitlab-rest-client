package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDiffStatBuilder {

    private String path;
    private String oldPath;
    private Integer additions;
    private Integer deletions;

    private GitLabDiffStatBuilder() {}

    public static GitLabDiffStatBuilder builder() {
        return new GitLabDiffStatBuilder();
    }

    public static GitLabDiffStatBuilder builder(final GitLabDiffStat from) {
        return new GitLabDiffStatBuilder()
                .path(from.path())
                .oldPath(from.oldPath())
                .additions(from.additions())
                .deletions(from.deletions());
    }

    public GitLabDiffStatBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabDiffStatBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabDiffStatBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitLabDiffStatBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitLabDiffStat build() {
        return new GitLabDiffStat(path, oldPath, additions, deletions);
    }
}
