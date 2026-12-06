package io.github.piotr_janczukowicz.gitlab.api.accessrequests;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.Instant;
import java.util.List;

public final class AccessRequestsCatalogFixtures {

    private AccessRequestsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAccessRequester accessRequester() {
        return GitLabAccessRequesterBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .requestedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupAccessRequestsApprovePayload groupAccessRequestsApprovePayload() {
        return GitLabGroupAccessRequestsApprovePayloadBuilder.builder()
                .accessLevel(GitLabAccessLevel.GUEST)
                .build();
    }

    public static GitLabProjectAccessRequestsApprovePayload projectAccessRequestsApprovePayload() {
        return GitLabProjectAccessRequestsApprovePayloadBuilder.builder()
                .accessLevel(GitLabAccessLevel.GUEST)
                .build();
    }
}
