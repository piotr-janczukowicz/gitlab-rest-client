package io.github.piotr_janczukowicz.gitlab.api.goproxy;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GoProxyCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGoModuleVersionIsCopied() {
        final GitLabGoModuleVersion fixture = GoProxyCatalogFixtures.goModuleVersion();

        assertThat(GitLabGoModuleVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
