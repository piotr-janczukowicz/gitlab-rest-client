package io.github.piotr_janczukowicz.gitlab.api.resourceweightevents;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ResourceWeightEventsCatalogFixtures {

    private ResourceWeightEventsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabResourceWeightEvent resourceWeightEvent() {
        return GitLabResourceWeightEventBuilder.builder()
                .id(3_000_000_000L)
                .user(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .issueId(3_000_000_000L)
                .weight(1)
                .build();
    }
}
