package io.github.piotr_janczukowicz.gitlab.api.iterations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IterationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectIterationsListFilterIsCopied() {
        final GitLabProjectIterationsListFilter fixture = IterationsCatalogFixtures.projectIterationsListFilter();

        assertThat(GitLabProjectIterationsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
