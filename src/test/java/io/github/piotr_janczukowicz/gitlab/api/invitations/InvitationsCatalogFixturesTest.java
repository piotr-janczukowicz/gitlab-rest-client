package io.github.piotr_janczukowicz.gitlab.api.invitations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InvitationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupInvitationsCreatePayloadIsCopied() {
        final GitLabGroupInvitationsCreatePayload fixture = InvitationsCatalogFixtures.groupInvitationsCreatePayload();

        assertThat(GitLabGroupInvitationsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupInvitationsListFilterIsCopied() {
        final GitLabGroupInvitationsListFilter fixture = InvitationsCatalogFixtures.groupInvitationsListFilter();

        assertThat(GitLabGroupInvitationsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupInvitationsUpdatePayloadIsCopied() {
        final GitLabGroupInvitationsUpdatePayload fixture = InvitationsCatalogFixtures.groupInvitationsUpdatePayload();

        assertThat(GitLabGroupInvitationsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInvitationIsCopied() {
        final GitLabInvitation fixture = InvitationsCatalogFixtures.invitation();

        assertThat(GitLabInvitationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectInvitationsCreatePayloadIsCopied() {
        final GitLabProjectInvitationsCreatePayload fixture =
                InvitationsCatalogFixtures.projectInvitationsCreatePayload();

        assertThat(GitLabProjectInvitationsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectInvitationsListFilterIsCopied() {
        final GitLabProjectInvitationsListFilter fixture = InvitationsCatalogFixtures.projectInvitationsListFilter();

        assertThat(GitLabProjectInvitationsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectInvitationsUpdatePayloadIsCopied() {
        final GitLabProjectInvitationsUpdatePayload fixture =
                InvitationsCatalogFixtures.projectInvitationsUpdatePayload();

        assertThat(GitLabProjectInvitationsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
