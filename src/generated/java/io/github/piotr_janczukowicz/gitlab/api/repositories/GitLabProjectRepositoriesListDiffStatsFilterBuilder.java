package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesListDiffStatsFilterBuilder {

    private String from;
    private String to;

    private GitLabProjectRepositoriesListDiffStatsFilterBuilder() {}

    public static GitLabProjectRepositoriesListDiffStatsFilterBuilder builder() {
        return new GitLabProjectRepositoriesListDiffStatsFilterBuilder();
    }

    public static GitLabProjectRepositoriesListDiffStatsFilterBuilder builder(final GitLabProjectRepositoriesListDiffStatsFilter source) {
        return new GitLabProjectRepositoriesListDiffStatsFilterBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitLabProjectRepositoriesListDiffStatsFilterBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitLabProjectRepositoriesListDiffStatsFilterBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitLabProjectRepositoriesListDiffStatsFilter build() {
        return new GitLabProjectRepositoriesListDiffStatsFilter(from, to);
    }
}
