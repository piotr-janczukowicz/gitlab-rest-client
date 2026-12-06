package io.github.piotr_janczukowicz.gitlab.api.resourcestateevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceStateEventsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenResourceStateEventIsCopied() {
        final GitLabResourceStateEvent fixture = ResourceStateEventsCatalogFixtures.resourceStateEvent();

        assertThat(GitLabResourceStateEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
