package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class MembersCatalogFixtures {

    private MembersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabBillableMembership billableMembership() {
        return GitLabBillableMembershipBuilder.builder()
                .id(3_000_000_000L)
                .sourceId(3_000_000_000L)
                .sourceFullName("source_full_name")
                .sourceMembersUrl("source_members_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(LocalDate.parse("2026-01-01"))
                .accessLevel(billableMembershipAccessLevel())
                .build();
    }

    public static GitLabBillableMembershipAccessLevel billableMembershipAccessLevel() {
        return GitLabBillableMembershipAccessLevelBuilder.builder()
                .stringValue("string_value")
                .integerValue(1)
                .customRole(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupMembersCreatePayload groupMembersCreatePayload() {
        return GitLabGroupMembersCreatePayloadBuilder.builder()
                .accessLevel(GitLabAccessLevel.GUEST)
                .userId(GitLabGroupMembersCreateUserId.of(2L))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .inviteSource("invite_source")
                .build();
    }

    public static GitLabGroupMembersDeleteFilter groupMembersDeleteFilter() {
        return GitLabGroupMembersDeleteFilterBuilder.builder()
                .skipSubresources(true)
                .unassignIssuables(true)
                .build();
    }

    public static GitLabGroupMembersListAllFilter groupMembersListAllFilter() {
        return GitLabGroupMembersListAllFilterBuilder.builder()
                .query("query")
                .userIds(List.of(3_000_000_000L))
                .showSeatInfo(true)
                .state(GitLabGroupMembersListAllState.AWAITING)
                .build();
    }

    public static GitLabGroupMembersListFilter groupMembersListFilter() {
        return GitLabGroupMembersListFilterBuilder.builder()
                .query("query")
                .userIds(List.of(3_000_000_000L))
                .skipUsers(List.of(1))
                .showSeatInfo(true)
                .withSamlIdentity(true)
                .build();
    }

    public static GitLabGroupMembersStatePayload groupMembersStatePayload() {
        return GitLabGroupMembersStatePayloadBuilder.builder()
                .state(GitLabGroupMembersState.AWAITING)
                .build();
    }

    public static GitLabGroupMembersUpdatePayload groupMembersUpdatePayload() {
        return GitLabGroupMembersUpdatePayloadBuilder.builder()
                .accessLevel(GitLabAccessLevel.GUEST)
                .expiresAt(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .memberRoleId(OptionalNull.of(3_000_000_000L))
                .build();
    }

    public static GitLabPendingMember pendingMember() {
        return GitLabPendingMemberBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .username("username")
                .email("email")
                .webUrl("web_url")
                .invited(true)
                .avatarUrl("avatar_url")
                .approved(true)
                .build();
    }

    public static GitLabProjectMembersCreatePayload projectMembersCreatePayload() {
        return GitLabProjectMembersCreatePayloadBuilder.builder()
                .accessLevel(GitLabAccessLevel.GUEST)
                .userId(GitLabProjectMembersCreateUserId.of(2L))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .inviteSource("invite_source")
                .build();
    }

    public static GitLabProjectMembersDeleteFilter projectMembersDeleteFilter() {
        return GitLabProjectMembersDeleteFilterBuilder.builder()
                .skipSubresources(true)
                .unassignIssuables(true)
                .build();
    }

    public static GitLabProjectMembersListAllFilter projectMembersListAllFilter() {
        return GitLabProjectMembersListAllFilterBuilder.builder()
                .query("query")
                .userIds(List.of(3_000_000_000L))
                .showSeatInfo(true)
                .state(GitLabProjectMembersListAllState.AWAITING)
                .build();
    }

    public static GitLabProjectMembersListFilter projectMembersListFilter() {
        return GitLabProjectMembersListFilterBuilder.builder()
                .query("query")
                .userIds(List.of(3_000_000_000L))
                .skipUsers(List.of(1))
                .showSeatInfo(true)
                .withSamlIdentity(true)
                .build();
    }

    public static GitLabProjectMembersUpdatePayload projectMembersUpdatePayload() {
        return GitLabProjectMembersUpdatePayloadBuilder.builder()
                .accessLevel(GitLabAccessLevel.GUEST)
                .expiresAt(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .memberRoleId(OptionalNull.of(3_000_000_000L))
                .build();
    }
}
