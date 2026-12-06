package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import java.time.Instant;

public final class ContainerRegistryCatalogFixtures {

    private ContainerRegistryCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabContainerRegistryTagDetails containerRegistryTagDetails() {
        return GitLabContainerRegistryTagDetailsBuilder.builder()
                .name("latest")
                .path("namespace1/project1/test_image_1:latest")
                .location("registry.dev/namespace1/project1/test_image_1:latest")
                .revision("tagrevision")
                .shortRevision("shortrevison")
                .digest("shadigest")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .totalSize(3_000_000_000L)
                .build();
    }

    public static GitLabProjectContainerRegistryDeleteTagFilter projectContainerRegistryDeleteTagFilter() {
        return GitLabProjectContainerRegistryDeleteTagFilterBuilder.builder()
                .nameRegexDelete("name_regex_delete")
                .nameRegex("name_regex")
                .nameRegexKeep("name_regex_keep")
                .keepN(1)
                .olderThan("older_than")
                .build();
    }

    public static GitLabProjectContainerRegistryGetFilter projectContainerRegistryGetFilter() {
        return GitLabProjectContainerRegistryGetFilterBuilder.builder()
                .tags(true)
                .tagsCount(true)
                .size(true)
                .build();
    }

    public static GitLabProjectContainerRegistryListFilter projectContainerRegistryListFilter() {
        return GitLabProjectContainerRegistryListFilterBuilder.builder()
                .tags(true)
                .tagsCount(true)
                .build();
    }
}
