package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupBadgesListFilterBuilder {

    private String name;

    private GitLabGroupBadgesListFilterBuilder() {}

    public static GitLabGroupBadgesListFilterBuilder builder() {
        return new GitLabGroupBadgesListFilterBuilder();
    }

    public static GitLabGroupBadgesListFilterBuilder builder(final GitLabGroupBadgesListFilter from) {
        return new GitLabGroupBadgesListFilterBuilder()
                .name(from.name());
    }

    public GitLabGroupBadgesListFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupBadgesListFilter build() {
        return new GitLabGroupBadgesListFilter(name);
    }
}
