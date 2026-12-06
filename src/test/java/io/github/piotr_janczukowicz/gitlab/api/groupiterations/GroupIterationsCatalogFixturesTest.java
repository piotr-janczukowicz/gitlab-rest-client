package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupIterationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupIterationsListFilterIsCopied() {
        final GitLabGroupIterationsListFilter fixture = GroupIterationsCatalogFixtures.groupIterationsListFilter();

        assertThat(GitLabGroupIterationsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
