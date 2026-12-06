package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesGetHealthFilterBuilder {

    private Boolean generate;

    private GitLabProjectRepositoriesGetHealthFilterBuilder() {}

    public static GitLabProjectRepositoriesGetHealthFilterBuilder builder() {
        return new GitLabProjectRepositoriesGetHealthFilterBuilder();
    }

    public static GitLabProjectRepositoriesGetHealthFilterBuilder builder(final GitLabProjectRepositoriesGetHealthFilter from) {
        return new GitLabProjectRepositoriesGetHealthFilterBuilder()
                .generate(from.generate());
    }

    public GitLabProjectRepositoriesGetHealthFilterBuilder generate(final Boolean generate) {
        this.generate = generate;
        return this;
    }

    public GitLabProjectRepositoriesGetHealthFilter build() {
        return new GitLabProjectRepositoriesGetHealthFilter(generate);
    }
}
