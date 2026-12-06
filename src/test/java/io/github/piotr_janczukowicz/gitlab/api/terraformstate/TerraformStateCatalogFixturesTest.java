package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TerraformStateCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectTerraformStateCallStateFilterIsCopied() {
        final GitLabProjectTerraformStateCallStateFilter fixture =
                TerraformStateCatalogFixtures.projectTerraformStateCallStateFilter();

        assertThat(GitLabProjectTerraformStateCallStateFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTerraformStateCreateStateLockPayloadIsCopied() {
        final GitLabProjectTerraformStateCreateStateLockPayload fixture =
                TerraformStateCatalogFixtures.projectTerraformStateCreateStateLockPayload();

        assertThat(GitLabProjectTerraformStateCreateStateLockPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTerraformStateDeleteStateLockFilterIsCopied() {
        final GitLabProjectTerraformStateDeleteStateLockFilter fixture =
                TerraformStateCatalogFixtures.projectTerraformStateDeleteStateLockFilter();

        assertThat(GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTerraformStateRuleCreatePayloadIsCopied() {
        final GitLabProjectTerraformStateRuleCreatePayload fixture =
                TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload();

        assertThat(GitLabProjectTerraformStateRuleCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectTerraformStateRuleUpdatePayloadIsCopied() {
        final GitLabProjectTerraformStateRuleUpdatePayload fixture =
                TerraformStateCatalogFixtures.projectTerraformStateRuleUpdatePayload();

        assertThat(GitLabProjectTerraformStateRuleUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTerraformStateProtectionRuleIsCopied() {
        final GitLabTerraformStateProtectionRule fixture = TerraformStateCatalogFixtures.terraformStateProtectionRule();

        assertThat(GitLabTerraformStateProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
