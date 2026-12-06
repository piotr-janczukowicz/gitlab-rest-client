package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupProtectedEnvironmentUpdatePayloadTest {

    @Test
    void constructor_shouldCopyDeployAccessLevels_whenSourceChanges() {
        final List<GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel> source = new ArrayList<>(List.of(
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdateDeployAccessLevel()));
        final GitLabGroupProtectedEnvironmentUpdatePayload value =
                GitLabGroupProtectedEnvironmentUpdatePayloadBuilder.builder(
                                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdatePayload())
                        .deployAccessLevels(source)
                        .build();

        source.clear();

        assertThat(value.deployAccessLevels())
                .isEqualTo(List.of(
                        GroupLevelProtectedEnvironmentsCatalogFixtures
                                .groupProtectedEnvironmentUpdateDeployAccessLevel()));
    }

    @Test
    void constructor_shouldCopyApprovalRules_whenSourceChanges() {
        final List<GitLabGroupProtectedEnvironmentUpdateApprovalRule> source = new ArrayList<>(
                List.of(GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdateApprovalRule()));
        final GitLabGroupProtectedEnvironmentUpdatePayload value =
                GitLabGroupProtectedEnvironmentUpdatePayloadBuilder.builder(
                                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdatePayload())
                        .approvalRules(source)
                        .build();

        source.clear();

        assertThat(value.approvalRules())
                .isEqualTo(List.of(
                        GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentUpdateApprovalRule()));
    }
}
