package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import java.time.Instant;

public final class ResourceGroupCatalogFixtures {

    private ResourceGroupCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiResourceGroup ciResourceGroup() {
        return GitLabCiResourceGroupBuilder.builder()
                .id(3_000_000_000L)
                .key("production")
                .processMode("unordered")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectResourceGroupUpdatePayload projectResourceGroupUpdatePayload() {
        return GitLabProjectResourceGroupUpdatePayloadBuilder.builder()
                .processMode(GitLabProjectResourceGroupUpdateProcessMode.UNORDERED)
                .build();
    }
}
