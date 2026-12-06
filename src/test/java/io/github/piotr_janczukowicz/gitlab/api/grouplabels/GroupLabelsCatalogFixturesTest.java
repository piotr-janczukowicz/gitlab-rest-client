package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupLabelsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelsCreatePayloadIsCopied() {
        final GitLabGroupLabelsCreatePayload fixture = GroupLabelsCatalogFixtures.groupLabelsCreatePayload();

        assertThat(GitLabGroupLabelsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelsDeleteFilterIsCopied() {
        final GitLabGroupLabelsDeleteFilter fixture = GroupLabelsCatalogFixtures.groupLabelsDeleteFilter();

        assertThat(GitLabGroupLabelsDeleteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelsGetFilterIsCopied() {
        final GitLabGroupLabelsGetFilter fixture = GroupLabelsCatalogFixtures.groupLabelsGetFilter();

        assertThat(GitLabGroupLabelsGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelsListFilterIsCopied() {
        final GitLabGroupLabelsListFilter fixture = GroupLabelsCatalogFixtures.groupLabelsListFilter();

        assertThat(GitLabGroupLabelsListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelsUpdateByNamePayloadIsCopied() {
        final GitLabGroupLabelsUpdateByNamePayload fixture =
                GroupLabelsCatalogFixtures.groupLabelsUpdateByNamePayload();

        assertThat(GitLabGroupLabelsUpdateByNamePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLabelsUpdatePayloadIsCopied() {
        final GitLabGroupLabelsUpdatePayload fixture = GroupLabelsCatalogFixtures.groupLabelsUpdatePayload();

        assertThat(GitLabGroupLabelsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
