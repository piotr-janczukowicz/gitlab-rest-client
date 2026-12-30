package io.github.piotr_janczukowicz.gitlab.api.organizations;

import java.time.Instant;
import java.util.List;

public final class OrganizationsCatalogFixtures {

    private OrganizationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabOrganization organization() {
        return GitLabOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .uuid("0192f8c2-1a2b-7cde-89ab-0123456789ab")
                .name("GitLab")
                .path("gitlab")
                .description("My description")
                .visibility("public")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("https://example.com/o/gitlab/-/overview")
                .avatarUrl("https://example.com/uploads/-/system/organizations/organization_detail/avatar/1/avatar.png")
                .build();
    }

    public static GitLabOrganizationUser organizationUser() {
        return GitLabOrganizationUserBuilder.builder()
                .userId(3_000_000_000L)
                .username("jane_doe")
                .bot(true)
                .accessLevel("owner")
                .build();
    }

    public static GitLabOrganizationsCreatePayload organizationsCreatePayload() {
        return GitLabOrganizationsCreatePayloadBuilder.builder()
                .name("name")
                .path("path")
                .description("description")
                .visibility(GitLabOrganizationsCreateVisibility.PRIVATE)
                .build();
    }

    public static GitLabOrganizationsCreateTransferUserPayload organizationsCreateTransferUserPayload() {
        return GitLabOrganizationsCreateTransferUserPayloadBuilder.builder()
                .userIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabOrganizationsCreateUserPayload organizationsCreateUserPayload() {
        return GitLabOrganizationsCreateUserPayloadBuilder.builder()
                .userId(3_000_000_000L)
                .accessLevel(GitLabOrganizationsCreateUserAccessLevel.DEFAULT)
                .build();
    }

    public static GitLabOrganizationsListUsersFilter organizationsListUsersFilter() {
        return GitLabOrganizationsListUsersFilterBuilder.builder()
                .cursor("cursor")
                .orderBy(GitLabOrganizationsListUsersOrderBy.USER_ID)
                .sort(GitLabOrganizationsListUsersSort.ASC)
                .build();
    }

    public static GitLabOrganizationsUpdateUserPayload organizationsUpdateUserPayload() {
        return GitLabOrganizationsUpdateUserPayloadBuilder.builder()
                .accessLevel(GitLabOrganizationsUpdateUserAccessLevel.DEFAULT)
                .build();
    }
}
