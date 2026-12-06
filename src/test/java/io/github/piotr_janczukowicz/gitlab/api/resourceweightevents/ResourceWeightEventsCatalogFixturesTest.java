package io.github.piotr_janczukowicz.gitlab.api.resourceweightevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceWeightEventsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenResourceWeightEventIsCopied() {
        final GitLabResourceWeightEvent fixture = ResourceWeightEventsCatalogFixtures.resourceWeightEvent();

        assertThat(GitLabResourceWeightEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
