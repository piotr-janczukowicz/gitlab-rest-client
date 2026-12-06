package io.github.piotr_janczukowicz.gitlab.api.resourcemilestoneevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ResourceMilestoneEventsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenResourceMilestoneEventIsCopied() {
        final GitLabResourceMilestoneEvent fixture = ResourceMilestoneEventsCatalogFixtures.resourceMilestoneEvent();

        assertThat(GitLabResourceMilestoneEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
