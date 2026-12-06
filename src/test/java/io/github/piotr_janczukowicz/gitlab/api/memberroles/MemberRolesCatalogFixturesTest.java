package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MemberRolesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupMemberRolesCreateAdminMemberRolePayloadIsCopied() {
        final GitLabGroupMemberRolesCreateAdminMemberRolePayload fixture =
                MemberRolesCatalogFixtures.groupMemberRolesCreateAdminMemberRolePayload();

        assertThat(GitLabGroupMemberRolesCreateAdminMemberRolePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMemberRolesCreateGroupPayloadIsCopied() {
        final GitLabGroupMemberRolesCreateGroupPayload fixture =
                MemberRolesCatalogFixtures.groupMemberRolesCreateGroupPayload();

        assertThat(GitLabGroupMemberRolesCreateGroupPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMemberRolesCreatePayloadIsCopied() {
        final GitLabGroupMemberRolesCreatePayload fixture = MemberRolesCatalogFixtures.groupMemberRolesCreatePayload();

        assertThat(GitLabGroupMemberRolesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
