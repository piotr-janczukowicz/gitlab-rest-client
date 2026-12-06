package io.github.piotr_janczukowicz.gitlab.api.dependencylistexports;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependencyListExportsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDependencyListExportsCreatePayloadIsCopied() {
        final GitLabDependencyListExportsCreatePayload fixture =
                DependencyListExportsCatalogFixtures.dependencyListExportsCreatePayload();

        assertThat(GitLabDependencyListExportsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
