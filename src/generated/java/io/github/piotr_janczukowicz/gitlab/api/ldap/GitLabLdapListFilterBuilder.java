package io.github.piotr_janczukowicz.gitlab.api.ldap;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLdapListFilterBuilder {

    private String search;

    private GitLabLdapListFilterBuilder() {}

    public static GitLabLdapListFilterBuilder builder() {
        return new GitLabLdapListFilterBuilder();
    }

    public static GitLabLdapListFilterBuilder builder(final GitLabLdapListFilter from) {
        return new GitLabLdapListFilterBuilder()
                .search(from.search());
    }

    public GitLabLdapListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabLdapListFilter build() {
        return new GitLabLdapListFilter(search);
    }
}
