package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupLevelProtectedEnvironmentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupProtectedEnvironmentCreateApprovalRuleIsCopied() {
        final GitLabGroupProtectedEnvironmentCreateApprovalRule fixture =
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreateApprovalRule();

        assertThat(GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProtectedEnvironmentCreateDeployAccessLevelIsCopied() {
        final GitLabGroupProtectedEnvironmentCreateDeployAccessLevel fixture =
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreateDeployAccessLevel();

        assertThat(GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProtectedEnvironmentCreatePayloadIsCopied() {
        final GitLabGroupProtectedEnvironmentCreatePayload fixture =
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreatePayload();

        assertThat(GitLabGroupProtectedEnvironmentCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProtectedEnvironmentUpdateApprovalRuleIsCopied() {
        final GitLabGroupProtectedEnvironmentUpdateApprovalRule fixture =
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdateApprovalRule();

        assertThat(GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProtectedEnvironmentUpdateDeployAccessLevelIsCopied() {
        final GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel fixture =
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdateDeployAccessLevel();

        assertThat(GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProtectedEnvironmentUpdatePayloadIsCopied() {
        final GitLabGroupProtectedEnvironmentUpdatePayload fixture =
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdatePayload();

        assertThat(GitLabGroupProtectedEnvironmentUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
