package io.github.piotr_janczukowicz.gitlab.api.appearance;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AppearanceCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAppearanceIsCopied() {
        final GitLabAppearance fixture = AppearanceCatalogFixtures.appearance();

        assertThat(GitLabAppearanceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
