package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectProtectedEnvironmentUpdatePayloadTest {

    @Test
    void constructor_shouldCopyDeployAccessLevels_whenSourceChanges() {
        final List<GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel> source = new ArrayList<>(
                List.of(ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdateDeployAccessLevel()));
        final GitLabProjectProtectedEnvironmentUpdatePayload value =
                GitLabProjectProtectedEnvironmentUpdatePayloadBuilder.builder(
                                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdatePayload())
                        .deployAccessLevels(source)
                        .build();

        source.clear();

        assertThat(value.deployAccessLevels())
                .isEqualTo(List.of(
                        ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdateDeployAccessLevel()));
    }

    @Test
    void constructor_shouldCopyApprovalRules_whenSourceChanges() {
        final List<GitLabProjectProtectedEnvironmentUpdateApprovalRule> source = new ArrayList<>(
                List.of(ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdateApprovalRule()));
        final GitLabProjectProtectedEnvironmentUpdatePayload value =
                GitLabProjectProtectedEnvironmentUpdatePayloadBuilder.builder(
                                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdatePayload())
                        .approvalRules(source)
                        .build();

        source.clear();

        assertThat(value.approvalRules())
                .isEqualTo(
                        List.of(ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentUpdateApprovalRule()));
    }
}
