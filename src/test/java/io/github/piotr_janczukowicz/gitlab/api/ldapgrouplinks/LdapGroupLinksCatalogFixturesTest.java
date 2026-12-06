package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LdapGroupLinksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupLdapGroupLinksCreatePayloadIsCopied() {
        final GitLabGroupLdapGroupLinksCreatePayload fixture =
                LdapGroupLinksCatalogFixtures.groupLdapGroupLinksCreatePayload();

        assertThat(GitLabGroupLdapGroupLinksCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLdapGroupLinksDeleteFilterIsCopied() {
        final GitLabGroupLdapGroupLinksDeleteFilter fixture =
                LdapGroupLinksCatalogFixtures.groupLdapGroupLinksDeleteFilter();

        assertThat(GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
