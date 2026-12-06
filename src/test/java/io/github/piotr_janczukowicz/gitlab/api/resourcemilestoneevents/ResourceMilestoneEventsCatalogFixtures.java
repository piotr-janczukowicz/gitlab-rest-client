package io.github.piotr_janczukowicz.gitlab.api.resourcemilestoneevents;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ResourceMilestoneEventsCatalogFixtures {

    private ResourceMilestoneEventsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabResourceMilestoneEvent resourceMilestoneEvent() {
        return GitLabResourceMilestoneEventBuilder.builder()
                .id(3_000_000_000L)
                .user(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resourceType("Issue")
                .resourceId(3_000_000_000L)
                .milestone(CommonCatalogFixtures.milestone())
                .action("add")
                .state("active")
                .build();
    }
}
