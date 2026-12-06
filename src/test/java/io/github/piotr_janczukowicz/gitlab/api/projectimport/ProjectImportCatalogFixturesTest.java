package io.github.piotr_janczukowicz.gitlab.api.projectimport;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectImportCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportCreatePayloadIsCopied() {
        final GitLabProjectImportCreatePayload fixture = ProjectImportCatalogFixtures.projectImportCreatePayload();

        assertThat(GitLabProjectImportCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
