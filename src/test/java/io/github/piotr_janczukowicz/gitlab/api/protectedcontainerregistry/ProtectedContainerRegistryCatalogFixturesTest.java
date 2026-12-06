package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProtectedContainerRegistryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenContainerRegistryRuleCreatePayloadIsCopied() {
        final GitLabContainerRegistryRuleCreatePayload fixture =
                ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload();

        assertThat(GitLabContainerRegistryRuleCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContainerRegistryRuleUpdatePayloadIsCopied() {
        final GitLabContainerRegistryRuleUpdatePayload fixture =
                ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleUpdatePayload();

        assertThat(GitLabContainerRegistryRuleUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectContainerRegistryProtectionRuleIsCopied() {
        final GitLabProjectContainerRegistryProtectionRule fixture =
                ProtectedContainerRegistryCatalogFixtures.projectContainerRegistryProtectionRule();

        assertThat(GitLabProjectContainerRegistryProtectionRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
