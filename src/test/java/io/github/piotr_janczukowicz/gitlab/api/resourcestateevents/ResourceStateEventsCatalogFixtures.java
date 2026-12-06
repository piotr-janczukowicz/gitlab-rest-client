package io.github.piotr_janczukowicz.gitlab.api.resourcestateevents;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ResourceStateEventsCatalogFixtures {

    private ResourceStateEventsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabResourceStateEvent resourceStateEvent() {
        return GitLabResourceStateEventBuilder.builder()
                .id(3_000_000_000L)
                .user(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resourceType("Issue")
                .resourceId(3_000_000_000L)
                .sourceCommit("7b09ce7e6f80347baf0316c8c94cdba9a0a7e91d")
                .sourceMergeRequestId(3_000_000_000L)
                .state("opened")
                .build();
    }
}
