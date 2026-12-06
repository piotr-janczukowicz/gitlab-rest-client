package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespacesListFilterBuilder {

    private String search;
    private Boolean ownedOnly;
    private Boolean topLevelOnly;
    private Boolean fullPathSearch;
    private String requestedHostedPlan;

    private GitLabNamespacesListFilterBuilder() {}

    public static GitLabNamespacesListFilterBuilder builder() {
        return new GitLabNamespacesListFilterBuilder();
    }

    public static GitLabNamespacesListFilterBuilder builder(final GitLabNamespacesListFilter from) {
        return new GitLabNamespacesListFilterBuilder()
                .search(from.search())
                .ownedOnly(from.ownedOnly())
                .topLevelOnly(from.topLevelOnly())
                .fullPathSearch(from.fullPathSearch())
                .requestedHostedPlan(from.requestedHostedPlan());
    }

    public GitLabNamespacesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespacesListFilterBuilder ownedOnly(final Boolean ownedOnly) {
        this.ownedOnly = ownedOnly;
        return this;
    }

    public GitLabNamespacesListFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabNamespacesListFilterBuilder fullPathSearch(final Boolean fullPathSearch) {
        this.fullPathSearch = fullPathSearch;
        return this;
    }

    public GitLabNamespacesListFilterBuilder requestedHostedPlan(final String requestedHostedPlan) {
        this.requestedHostedPlan = requestedHostedPlan;
        return this;
    }

    public GitLabNamespacesListFilter build() {
        return new GitLabNamespacesListFilter(search, ownedOnly, topLevelOnly, fullPathSearch, requestedHostedPlan);
    }
}
