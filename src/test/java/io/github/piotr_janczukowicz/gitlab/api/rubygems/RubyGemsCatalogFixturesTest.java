package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RubyGemsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectRubyGemsGetApiV1DependenciesFilterIsCopied() {
        final GitLabProjectRubyGemsGetApiV1DependenciesFilter fixture =
                RubyGemsCatalogFixtures.projectRubyGemsGetApiV1DependenciesFilter();

        assertThat(GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
