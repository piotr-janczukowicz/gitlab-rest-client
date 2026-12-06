package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesListChangedPathsFilterBuilder {

    private String from;
    private String to;
    private Boolean findRenames;

    private GitLabProjectRepositoriesListChangedPathsFilterBuilder() {}

    public static GitLabProjectRepositoriesListChangedPathsFilterBuilder builder() {
        return new GitLabProjectRepositoriesListChangedPathsFilterBuilder();
    }

    public static GitLabProjectRepositoriesListChangedPathsFilterBuilder builder(final GitLabProjectRepositoriesListChangedPathsFilter source) {
        return new GitLabProjectRepositoriesListChangedPathsFilterBuilder()
                .from(source.from())
                .to(source.to())
                .findRenames(source.findRenames());
    }

    public GitLabProjectRepositoriesListChangedPathsFilterBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitLabProjectRepositoriesListChangedPathsFilterBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitLabProjectRepositoriesListChangedPathsFilterBuilder findRenames(final Boolean findRenames) {
        this.findRenames = findRenames;
        return this;
    }

    public GitLabProjectRepositoriesListChangedPathsFilter build() {
        return new GitLabProjectRepositoriesListChangedPathsFilter(from, to, findRenames);
    }
}
