package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import java.time.Instant;

public final class FeatureFlagUserListsCatalogFixtures {

    private FeatureFlagUserListsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabFeatureFlagUserList featureFlagUserList() {
        return GitLabFeatureFlagUserListBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .name("user_list")
                .userXids("user1,user2")
                .projectId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .path("path")
                .editPath("edit_path")
                .build();
    }

    public static GitLabProjectFeatureFlagUserListsCreatePayload projectFeatureFlagUserListsCreatePayload() {
        return GitLabProjectFeatureFlagUserListsCreatePayloadBuilder.builder()
                .name("name")
                .userXids("user_xids")
                .build();
    }

    public static GitLabProjectFeatureFlagUserListsListFilter projectFeatureFlagUserListsListFilter() {
        return GitLabProjectFeatureFlagUserListsListFilterBuilder.builder()
                .search("search")
                .build();
    }

    public static GitLabProjectFeatureFlagUserListsUpdatePayload projectFeatureFlagUserListsUpdatePayload() {
        return GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder.builder()
                .name("name")
                .userXids("user_xids")
                .build();
    }
}
