package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDivergingCommitCountBuilder {

    private Integer behind;
    private Integer ahead;

    private GitLabDivergingCommitCountBuilder() {}

    public static GitLabDivergingCommitCountBuilder builder() {
        return new GitLabDivergingCommitCountBuilder();
    }

    public static GitLabDivergingCommitCountBuilder builder(final GitLabDivergingCommitCount from) {
        return new GitLabDivergingCommitCountBuilder()
                .behind(from.behind())
                .ahead(from.ahead());
    }

    public GitLabDivergingCommitCountBuilder behind(final Integer behind) {
        this.behind = behind;
        return this;
    }

    public GitLabDivergingCommitCountBuilder ahead(final Integer ahead) {
        this.ahead = ahead;
        return this;
    }

    public GitLabDivergingCommitCount build() {
        return new GitLabDivergingCommitCount(behind, ahead);
    }
}
