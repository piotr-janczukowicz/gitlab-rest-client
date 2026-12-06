package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ContainerRegistryProtectionTagRulesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenContainerTagRuleCreatePayloadIsCopied() {
        final GitLabContainerTagRuleCreatePayload fixture =
                ContainerRegistryProtectionTagRulesCatalogFixtures.containerTagRuleCreatePayload();

        assertThat(GitLabContainerTagRuleCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerTagRuleUpdatePayloadIsCopied() {
        final GitLabContainerTagRuleUpdatePayload fixture =
                ContainerRegistryProtectionTagRulesCatalogFixtures.containerTagRuleUpdatePayload();

        assertThat(GitLabContainerTagRuleUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectContainerRegistryProtectionTagRuleIsCopied() {
        final GitLabProjectContainerRegistryProtectionTagRule fixture =
                ContainerRegistryProtectionTagRulesCatalogFixtures.projectContainerRegistryProtectionTagRule();

        assertThat(GitLabProjectContainerRegistryProtectionTagRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
