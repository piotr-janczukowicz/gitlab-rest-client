package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MembersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBillableMembershipIsCopied() {
        final GitLabBillableMembership fixture = MembersCatalogFixtures.billableMembership();

        assertThat(GitLabBillableMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillableMembershipAccessLevelIsCopied() {
        final GitLabBillableMembershipAccessLevel fixture = MembersCatalogFixtures.billableMembershipAccessLevel();

        assertThat(GitLabBillableMembershipAccessLevelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMembersCreatePayloadIsCopied() {
        final GitLabGroupMembersCreatePayload fixture = MembersCatalogFixtures.groupMembersCreatePayload();

        assertThat(GitLabGroupMembersCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMembersDeleteFilterIsCopied() {
        final GitLabGroupMembersDeleteFilter fixture = MembersCatalogFixtures.groupMembersDeleteFilter();

        assertThat(GitLabGroupMembersDeleteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMembersListAllFilterIsCopied() {
        final GitLabGroupMembersListAllFilter fixture = MembersCatalogFixtures.groupMembersListAllFilter();

        assertThat(GitLabGroupMembersListAllFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMembersListFilterIsCopied() {
        final GitLabGroupMembersListFilter fixture = MembersCatalogFixtures.groupMembersListFilter();

        assertThat(GitLabGroupMembersListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMembersStatePayloadIsCopied() {
        final GitLabGroupMembersStatePayload fixture = MembersCatalogFixtures.groupMembersStatePayload();

        assertThat(GitLabGroupMembersStatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMembersUpdatePayloadIsCopied() {
        final GitLabGroupMembersUpdatePayload fixture = MembersCatalogFixtures.groupMembersUpdatePayload();

        assertThat(GitLabGroupMembersUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPendingMemberIsCopied() {
        final GitLabPendingMember fixture = MembersCatalogFixtures.pendingMember();

        assertThat(GitLabPendingMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMembersCreatePayloadIsCopied() {
        final GitLabProjectMembersCreatePayload fixture = MembersCatalogFixtures.projectMembersCreatePayload();

        assertThat(GitLabProjectMembersCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMembersDeleteFilterIsCopied() {
        final GitLabProjectMembersDeleteFilter fixture = MembersCatalogFixtures.projectMembersDeleteFilter();

        assertThat(GitLabProjectMembersDeleteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMembersListAllFilterIsCopied() {
        final GitLabProjectMembersListAllFilter fixture = MembersCatalogFixtures.projectMembersListAllFilter();

        assertThat(GitLabProjectMembersListAllFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMembersListFilterIsCopied() {
        final GitLabProjectMembersListFilter fixture = MembersCatalogFixtures.projectMembersListFilter();

        assertThat(GitLabProjectMembersListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMembersUpdatePayloadIsCopied() {
        final GitLabProjectMembersUpdatePayload fixture = MembersCatalogFixtures.projectMembersUpdatePayload();

        assertThat(GitLabProjectMembersUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
