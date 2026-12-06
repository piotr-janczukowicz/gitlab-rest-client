package io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SidekiqQueuesAdministrationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSidekiqQueuesAdministrationDeleteFilterIsCopied() {
        final GitLabSidekiqQueuesAdministrationDeleteFilter fixture =
                SidekiqQueuesAdministrationCatalogFixtures.sidekiqQueuesAdministrationDeleteFilter();

        assertThat(GitLabSidekiqQueuesAdministrationDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
