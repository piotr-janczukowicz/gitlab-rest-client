package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProtectedEnvironmentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedEnvironmentCreateApprovalRuleIsCopied() {
        final GitLabProjectProtectedEnvironmentCreateApprovalRule fixture =
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreateApprovalRule();

        assertThat(GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedEnvironmentCreateDeployAccessLevelIsCopied() {
        final GitLabProjectProtectedEnvironmentCreateDeployAccessLevel fixture =
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreateDeployAccessLevel();

        assertThat(GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedEnvironmentCreatePayloadIsCopied() {
        final GitLabProjectProtectedEnvironmentCreatePayload fixture =
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload();

        assertThat(GitLabProjectProtectedEnvironmentCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedEnvironmentUpdateApprovalRuleIsCopied() {
        final GitLabProjectProtectedEnvironmentUpdateApprovalRule fixture =
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdateApprovalRule();

        assertThat(GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedEnvironmentUpdateDeployAccessLevelIsCopied() {
        final GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel fixture =
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdateDeployAccessLevel();

        assertThat(GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedEnvironmentUpdatePayloadIsCopied() {
        final GitLabProjectProtectedEnvironmentUpdatePayload fixture =
                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdatePayload();

        assertThat(GitLabProjectProtectedEnvironmentUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
