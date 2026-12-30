package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LinkedEpicsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupLinkedEpicsCreatePayloadIsCopied() {
        final GitLabGroupLinkedEpicsCreatePayload fixture = LinkedEpicsCatalogFixtures.groupLinkedEpicsCreatePayload();

        assertThat(GitLabGroupLinkedEpicsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRelatedEpicIsCopied() {
        final GitLabRelatedEpic fixture = LinkedEpicsCatalogFixtures.relatedEpic();

        assertThat(GitLabRelatedEpicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRelatedEpicLinksIsCopied() {
        final GitLabRelatedEpicLinks fixture = LinkedEpicsCatalogFixtures.relatedEpicLinks();

        assertThat(GitLabRelatedEpicLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
