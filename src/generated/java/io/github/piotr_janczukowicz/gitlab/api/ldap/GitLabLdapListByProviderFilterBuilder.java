package io.github.piotr_janczukowicz.gitlab.api.ldap;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLdapListByProviderFilterBuilder {

    private String search;

    private GitLabLdapListByProviderFilterBuilder() {}

    public static GitLabLdapListByProviderFilterBuilder builder() {
        return new GitLabLdapListByProviderFilterBuilder();
    }

    public static GitLabLdapListByProviderFilterBuilder builder(final GitLabLdapListByProviderFilter from) {
        return new GitLabLdapListByProviderFilterBuilder()
                .search(from.search());
    }

    public GitLabLdapListByProviderFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabLdapListByProviderFilter build() {
        return new GitLabLdapListByProviderFilter(search);
    }
}
