package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;

public final class LdapGroupLinksCatalogFixtures {

    private LdapGroupLinksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupLdapGroupLinksCreatePayload groupLdapGroupLinksCreatePayload() {
        return GitLabGroupLdapGroupLinksCreatePayloadBuilder.builder()
                .cn("cn")
                .groupAccess(GitLabAccessLevel.MINIMAL_ACCESS)
                .provider("provider")
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupLdapGroupLinksDeleteFilter groupLdapGroupLinksDeleteFilter() {
        return GitLabGroupLdapGroupLinksDeleteFilterBuilder.builder()
                .cn("cn")
                .filter("filter")
                .provider("provider")
                .build();
    }
}
