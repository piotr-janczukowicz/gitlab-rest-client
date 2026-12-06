package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBadgesListFilterBuilder {

    private String name;

    private GitLabProjectBadgesListFilterBuilder() {}

    public static GitLabProjectBadgesListFilterBuilder builder() {
        return new GitLabProjectBadgesListFilterBuilder();
    }

    public static GitLabProjectBadgesListFilterBuilder builder(final GitLabProjectBadgesListFilter from) {
        return new GitLabProjectBadgesListFilterBuilder()
                .name(from.name());
    }

    public GitLabProjectBadgesListFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectBadgesListFilter build() {
        return new GitLabProjectBadgesListFilter(name);
    }
}
