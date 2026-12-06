package io.github.piotr_janczukowicz.gitlab.api.projectlevelsecurefiles;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectLevelSecureFilesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiSecureFileIsCopied() {
        final GitLabCiSecureFile fixture = ProjectLevelSecureFilesCatalogFixtures.ciSecureFile();

        assertThat(GitLabCiSecureFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
