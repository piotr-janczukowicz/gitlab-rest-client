package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectLevelVariablesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectLevelVariablesCreatePayloadIsCopied() {
        final GitLabProjectLevelVariablesCreatePayload fixture =
                ProjectLevelVariablesCatalogFixtures.projectLevelVariablesCreatePayload();

        assertThat(GitLabProjectLevelVariablesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLevelVariablesDeleteFilterIsCopied() {
        final GitLabProjectLevelVariablesDeleteFilter fixture =
                ProjectLevelVariablesCatalogFixtures.projectLevelVariablesDeleteFilter();

        assertThat(GitLabProjectLevelVariablesDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLevelVariablesGetFilterIsCopied() {
        final GitLabProjectLevelVariablesGetFilter fixture =
                ProjectLevelVariablesCatalogFixtures.projectLevelVariablesGetFilter();

        assertThat(GitLabProjectLevelVariablesGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLevelVariablesUpdateFilterIsCopied() {
        final GitLabProjectLevelVariablesUpdateFilter fixture =
                ProjectLevelVariablesCatalogFixtures.projectLevelVariablesUpdateFilter();

        assertThat(GitLabProjectLevelVariablesUpdateFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLevelVariablesUpdatePayloadIsCopied() {
        final GitLabProjectLevelVariablesUpdatePayload fixture =
                ProjectLevelVariablesCatalogFixtures.projectLevelVariablesUpdatePayload();

        assertThat(GitLabProjectLevelVariablesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
