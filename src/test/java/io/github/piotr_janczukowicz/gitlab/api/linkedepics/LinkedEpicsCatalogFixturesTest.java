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
    void builder_shouldEqualTheFixture_whenRelatedEpicLinkIsCopied() {
        final GitLabRelatedEpicLink fixture = LinkedEpicsCatalogFixtures.relatedEpicLink();

        assertThat(GitLabRelatedEpicLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
