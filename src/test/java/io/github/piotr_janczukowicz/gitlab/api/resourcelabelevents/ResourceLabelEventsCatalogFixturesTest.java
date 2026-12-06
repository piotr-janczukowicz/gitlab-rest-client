package io.github.piotr_janczukowicz.gitlab.api.resourcelabelevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceLabelEventsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenResourceLabelEventIsCopied() {
        final GitLabResourceLabelEvent fixture = ResourceLabelEventsCatalogFixtures.resourceLabelEvent();

        assertThat(GitLabResourceLabelEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
