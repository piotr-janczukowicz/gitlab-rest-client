package io.github.piotr_janczukowicz.gitlab.api.ldap;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LdapCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenLdapGroupIsCopied() {
        final GitLabLdapGroup fixture = LdapCatalogFixtures.ldapGroup();

        assertThat(GitLabLdapGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapListByProviderFilterIsCopied() {
        final GitLabLdapListByProviderFilter fixture = LdapCatalogFixtures.ldapListByProviderFilter();

        assertThat(GitLabLdapListByProviderFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLdapListFilterIsCopied() {
        final GitLabLdapListFilter fixture = LdapCatalogFixtures.ldapListFilter();

        assertThat(GitLabLdapListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
