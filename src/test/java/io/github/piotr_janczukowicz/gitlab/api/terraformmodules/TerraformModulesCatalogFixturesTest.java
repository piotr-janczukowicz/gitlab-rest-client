package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TerraformModulesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectTerraformModulesCallByModuleVersionFilterIsCopied() {
        final GitLabProjectTerraformModulesCallByModuleVersionFilter fixture =
                TerraformModulesCatalogFixtures.projectTerraformModulesCallByModuleVersionFilter();

        assertThat(GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTerraformModulesCallFilterIsCopied() {
        final GitLabProjectTerraformModulesCallFilter fixture =
                TerraformModulesCatalogFixtures.projectTerraformModulesCallFilter();

        assertThat(GitLabProjectTerraformModulesCallFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformModuleVersionIsCopied() {
        final GitLabTerraformModuleVersion fixture = TerraformModulesCatalogFixtures.terraformModuleVersion();

        assertThat(GitLabTerraformModuleVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformModuleVersionsIsCopied() {
        final GitLabTerraformModuleVersions fixture = TerraformModulesCatalogFixtures.terraformModuleVersions();

        assertThat(GitLabTerraformModuleVersionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
