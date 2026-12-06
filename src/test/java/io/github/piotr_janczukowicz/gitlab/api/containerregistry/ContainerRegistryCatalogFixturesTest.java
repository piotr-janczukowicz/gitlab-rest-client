package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ContainerRegistryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenContainerRegistryTagDetailsIsCopied() {
        final GitLabContainerRegistryTagDetails fixture =
                ContainerRegistryCatalogFixtures.containerRegistryTagDetails();

        assertThat(GitLabContainerRegistryTagDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectContainerRegistryDeleteTagFilterIsCopied() {
        final GitLabProjectContainerRegistryDeleteTagFilter fixture =
                ContainerRegistryCatalogFixtures.projectContainerRegistryDeleteTagFilter();

        assertThat(GitLabProjectContainerRegistryDeleteTagFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectContainerRegistryGetFilterIsCopied() {
        final GitLabProjectContainerRegistryGetFilter fixture =
                ContainerRegistryCatalogFixtures.projectContainerRegistryGetFilter();

        assertThat(GitLabProjectContainerRegistryGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectContainerRegistryListFilterIsCopied() {
        final GitLabProjectContainerRegistryListFilter fixture =
                ContainerRegistryCatalogFixtures.projectContainerRegistryListFilter();

        assertThat(GitLabProjectContainerRegistryListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
