package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import java.time.Instant;

public final class GroupEnterpriseUsersCatalogFixtures {

    private GroupEnterpriseUsersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupEnterpriseUsersDeleteFilter groupEnterpriseUsersDeleteFilter() {
        return GitLabGroupEnterpriseUsersDeleteFilterBuilder.builder()
                .hardDelete(true)
                .build();
    }

    public static GitLabGroupEnterpriseUsersListFilter groupEnterpriseUsersListFilter() {
        return GitLabGroupEnterpriseUsersListFilterBuilder.builder()
                .username("username")
                .search("search")
                .active(true)
                .blocked(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .twoFactor("two_factor")
                .build();
    }

    public static GitLabGroupEnterpriseUsersUpdatePayload groupEnterpriseUsersUpdatePayload() {
        return GitLabGroupEnterpriseUsersUpdatePayloadBuilder.builder()
                .name("name")
                .email("email")
                .projectsLimit(1)
                .canCreateGroup(true)
                .build();
    }
}
