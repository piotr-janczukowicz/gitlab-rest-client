package io.github.piotr_janczukowicz.gitlab.api.resourceiterationevents;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ResourceIterationEventsCatalogFixtures {

    private ResourceIterationEventsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabResourceIterationEvent resourceIterationEvent() {
        return GitLabResourceIterationEventBuilder.builder()
                .id(3_000_000_000L)
                .user(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resourceType("Issue")
                .resourceId(3_000_000_000L)
                .iteration(CommonCatalogFixtures.iteration())
                .action("add")
                .build();
    }
}
