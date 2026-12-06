package io.github.piotr_janczukowicz.gitlab.api.labels;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LabelsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelIsCopied() {
        final GitLabProjectLabel fixture = LabelsCatalogFixtures.projectLabel();

        assertThat(GitLabProjectLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsCreatePayloadIsCopied() {
        final GitLabProjectLabelsCreatePayload fixture = LabelsCatalogFixtures.projectLabelsCreatePayload();

        assertThat(GitLabProjectLabelsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsDeleteFilterIsCopied() {
        final GitLabProjectLabelsDeleteFilter fixture = LabelsCatalogFixtures.projectLabelsDeleteFilter();

        assertThat(GitLabProjectLabelsDeleteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsGetFilterIsCopied() {
        final GitLabProjectLabelsGetFilter fixture = LabelsCatalogFixtures.projectLabelsGetFilter();

        assertThat(GitLabProjectLabelsGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsListFilterIsCopied() {
        final GitLabProjectLabelsListFilter fixture = LabelsCatalogFixtures.projectLabelsListFilter();

        assertThat(GitLabProjectLabelsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsPromotePayloadIsCopied() {
        final GitLabProjectLabelsPromotePayload fixture = LabelsCatalogFixtures.projectLabelsPromotePayload();

        assertThat(GitLabProjectLabelsPromotePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsUpdateByNamePayloadIsCopied() {
        final GitLabProjectLabelsUpdateByNamePayload fixture = LabelsCatalogFixtures.projectLabelsUpdateByNamePayload();

        assertThat(GitLabProjectLabelsUpdateByNamePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLabelsUpdatePayloadIsCopied() {
        final GitLabProjectLabelsUpdatePayload fixture = LabelsCatalogFixtures.projectLabelsUpdatePayload();

        assertThat(GitLabProjectLabelsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
