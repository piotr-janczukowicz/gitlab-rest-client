package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupBadgesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupBadgesCreatePayloadIsCopied() {
        final GitLabGroupBadgesCreatePayload fixture = GroupBadgesCatalogFixtures.groupBadgesCreatePayload();

        assertThat(GitLabGroupBadgesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupBadgesGetRenderFilterIsCopied() {
        final GitLabGroupBadgesGetRenderFilter fixture = GroupBadgesCatalogFixtures.groupBadgesGetRenderFilter();

        assertThat(GitLabGroupBadgesGetRenderFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupBadgesListFilterIsCopied() {
        final GitLabGroupBadgesListFilter fixture = GroupBadgesCatalogFixtures.groupBadgesListFilter();

        assertThat(GitLabGroupBadgesListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupBadgesUpdatePayloadIsCopied() {
        final GitLabGroupBadgesUpdatePayload fixture = GroupBadgesCatalogFixtures.groupBadgesUpdatePayload();

        assertThat(GitLabGroupBadgesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
