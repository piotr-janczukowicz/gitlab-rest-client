package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectBadgesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectBadgesCreatePayloadIsCopied() {
        final GitLabProjectBadgesCreatePayload fixture = ProjectBadgesCatalogFixtures.projectBadgesCreatePayload();

        assertThat(GitLabProjectBadgesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBadgesGetRenderFilterIsCopied() {
        final GitLabProjectBadgesGetRenderFilter fixture = ProjectBadgesCatalogFixtures.projectBadgesGetRenderFilter();

        assertThat(GitLabProjectBadgesGetRenderFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBadgesListFilterIsCopied() {
        final GitLabProjectBadgesListFilter fixture = ProjectBadgesCatalogFixtures.projectBadgesListFilter();

        assertThat(GitLabProjectBadgesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBadgesUpdatePayloadIsCopied() {
        final GitLabProjectBadgesUpdatePayload fixture = ProjectBadgesCatalogFixtures.projectBadgesUpdatePayload();

        assertThat(GitLabProjectBadgesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
