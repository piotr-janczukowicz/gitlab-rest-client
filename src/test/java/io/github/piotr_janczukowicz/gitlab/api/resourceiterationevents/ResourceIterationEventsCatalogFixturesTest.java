package io.github.piotr_janczukowicz.gitlab.api.resourceiterationevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceIterationEventsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenResourceIterationEventIsCopied() {
        final GitLabResourceIterationEvent fixture = ResourceIterationEventsCatalogFixtures.resourceIterationEvent();

        assertThat(GitLabResourceIterationEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
