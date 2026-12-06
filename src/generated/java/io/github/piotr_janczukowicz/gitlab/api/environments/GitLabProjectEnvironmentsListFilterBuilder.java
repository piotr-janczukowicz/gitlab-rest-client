package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEnvironmentsListFilterBuilder {

    private String name;
    private String search;
    private GitLabProjectEnvironmentsListStates states;

    private GitLabProjectEnvironmentsListFilterBuilder() {}

    public static GitLabProjectEnvironmentsListFilterBuilder builder() {
        return new GitLabProjectEnvironmentsListFilterBuilder();
    }

    public static GitLabProjectEnvironmentsListFilterBuilder builder(final GitLabProjectEnvironmentsListFilter from) {
        return new GitLabProjectEnvironmentsListFilterBuilder()
                .name(from.name())
                .search(from.search())
                .states(from.states());
    }

    public GitLabProjectEnvironmentsListFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEnvironmentsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectEnvironmentsListFilterBuilder states(final GitLabProjectEnvironmentsListStates states) {
        this.states = states;
        return this;
    }

    public GitLabProjectEnvironmentsListFilter build() {
        return new GitLabProjectEnvironmentsListFilter(name, search, states);
    }
}
