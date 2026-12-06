package io.github.piotr_janczukowicz.gitlab.api.ldap;

public final class LdapCatalogFixtures {

    private LdapCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabLdapGroup ldapGroup() {
        return GitLabLdapGroupBuilder.builder().cn("ldap-group-1").build();
    }

    public static GitLabLdapListByProviderFilter ldapListByProviderFilter() {
        return GitLabLdapListByProviderFilterBuilder.builder().search("search").build();
    }

    public static GitLabLdapListFilter ldapListFilter() {
        return GitLabLdapListFilterBuilder.builder().search("search").build();
    }
}
