package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EpicLinksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicLinksCreatePayloadIsCopied() {
        final GitLabGroupEpicLinksCreatePayload fixture = EpicLinksCatalogFixtures.groupEpicLinksCreatePayload();

        assertThat(GitLabGroupEpicLinksCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupEpicLinksUpdatePayloadIsCopied() {
        final GitLabGroupEpicLinksUpdatePayload fixture = EpicLinksCatalogFixtures.groupEpicLinksUpdatePayload();

        assertThat(GitLabGroupEpicLinksUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkedEpicIsCopied() {
        final GitLabLinkedEpic fixture = EpicLinksCatalogFixtures.linkedEpic();

        assertThat(GitLabLinkedEpicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
