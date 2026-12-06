package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder {

    private String from;
    private String to;
    private Integer maxCount;

    private GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder() {}

    public static GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder() {
        return new GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder();
    }

    public static GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder(final GitLabProjectRepositoriesGetDivergingCommitsFilter source) {
        return new GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder()
                .from(source.from())
                .to(source.to())
                .maxCount(source.maxCount());
    }

    public GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder maxCount(final Integer maxCount) {
        this.maxCount = maxCount;
        return this;
    }

    public GitLabProjectRepositoriesGetDivergingCommitsFilter build() {
        return new GitLabProjectRepositoriesGetDivergingCommitsFilter(from, to, maxCount);
    }
}
