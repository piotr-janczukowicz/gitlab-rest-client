package io.github.piotr_janczukowicz.gitlab.api.resourcelabelevents;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ResourceLabelEventsCatalogFixtures {

    private ResourceLabelEventsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabResourceLabelEvent resourceLabelEvent() {
        return GitLabResourceLabelEventBuilder.builder()
                .id(3_000_000_000L)
                .user(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resourceType("Issue")
                .resourceId(3_000_000_000L)
                .label(CommonCatalogFixtures.labelBasic())
                .action("add")
                .build();
    }
}
