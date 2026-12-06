package io.github.piotr_janczukowicz.gitlab.api.invitations;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class InvitationsCatalogFixtures {

    private InvitationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupInvitationsCreatePayload groupInvitationsCreatePayload() {
        return GitLabGroupInvitationsCreatePayloadBuilder.builder()
                .accessLevel(GitLabGroupInvitationsCreateAccessLevel.GUEST)
                .email(List.of("email"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .inviteSource("invite_source")
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupInvitationsListFilter groupInvitationsListFilter() {
        return GitLabGroupInvitationsListFilterBuilder.builder().query("query").build();
    }

    public static GitLabGroupInvitationsUpdatePayload groupInvitationsUpdatePayload() {
        return GitLabGroupInvitationsUpdatePayloadBuilder.builder()
                .accessLevel(GitLabGroupInvitationsUpdateAccessLevel.GUEST)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabInvitation invitation() {
        return GitLabInvitationBuilder.builder()
                .accessLevel("access_level")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(LocalDate.parse("2026-01-01"))
                .inviteEmail("invite_email")
                .inviteToken("invite_token")
                .userName("user_name")
                .createdByName("created_by_name")
                .build();
    }

    public static GitLabProjectInvitationsCreatePayload projectInvitationsCreatePayload() {
        return GitLabProjectInvitationsCreatePayloadBuilder.builder()
                .accessLevel(GitLabProjectInvitationsCreateAccessLevel.GUEST)
                .email(List.of("email"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .inviteSource("invite_source")
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectInvitationsListFilter projectInvitationsListFilter() {
        return GitLabProjectInvitationsListFilterBuilder.builder()
                .query("query")
                .build();
    }

    public static GitLabProjectInvitationsUpdatePayload projectInvitationsUpdatePayload() {
        return GitLabProjectInvitationsUpdatePayloadBuilder.builder()
                .accessLevel(GitLabProjectInvitationsUpdateAccessLevel.GUEST)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .memberRoleId(3_000_000_000L)
                .build();
    }
}
