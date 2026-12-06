package io.github.piotr_janczukowicz.gitlab.api.epics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EpicsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicsCreateAwardEmojiPayloadIsCopied() {
        final GitLabGroupEpicsCreateAwardEmojiPayload fixture =
                EpicsCatalogFixtures.groupEpicsCreateAwardEmojiPayload();

        assertThat(GitLabGroupEpicsCreateAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicsCreatePayloadIsCopied() {
        final GitLabGroupEpicsCreatePayload fixture = EpicsCatalogFixtures.groupEpicsCreatePayload();

        assertThat(GitLabGroupEpicsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicsListDashedFilterIsCopied() {
        final GitLabGroupEpicsListDashedFilter fixture = EpicsCatalogFixtures.groupEpicsListDashedFilter();

        assertThat(GitLabGroupEpicsListDashedFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicsListFilterIsCopied() {
        final GitLabGroupEpicsListFilter fixture = EpicsCatalogFixtures.groupEpicsListFilter();

        assertThat(GitLabGroupEpicsListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicsListRelatedEpicLinksFilterIsCopied() {
        final GitLabGroupEpicsListRelatedEpicLinksFilter fixture =
                EpicsCatalogFixtures.groupEpicsListRelatedEpicLinksFilter();

        assertThat(GitLabGroupEpicsListRelatedEpicLinksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicsUpdatePayloadIsCopied() {
        final GitLabGroupEpicsUpdatePayload fixture = EpicsCatalogFixtures.groupEpicsUpdatePayload();

        assertThat(GitLabGroupEpicsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
