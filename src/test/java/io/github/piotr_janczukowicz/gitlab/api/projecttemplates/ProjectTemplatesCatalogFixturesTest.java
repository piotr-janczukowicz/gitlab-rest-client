package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectTemplatesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectTemplatesGetFilterIsCopied() {
        final GitLabProjectTemplatesGetFilter fixture = ProjectTemplatesCatalogFixtures.projectTemplatesGetFilter();

        assertThat(GitLabProjectTemplatesGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
