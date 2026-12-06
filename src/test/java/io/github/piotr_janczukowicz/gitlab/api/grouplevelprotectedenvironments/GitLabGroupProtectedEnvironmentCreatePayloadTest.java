package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupProtectedEnvironmentCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupProtectedEnvironmentCreatePayloadBuilder builder =
                GitLabGroupProtectedEnvironmentCreatePayloadBuilder.builder(
                                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenDeployAccessLevelsIsNull() {
        final GitLabGroupProtectedEnvironmentCreatePayloadBuilder builder =
                GitLabGroupProtectedEnvironmentCreatePayloadBuilder.builder(
                                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreatePayload())
                        .deployAccessLevels(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("deployAccessLevels");
    }

    @Test
    void constructor_shouldCopyDeployAccessLevels_whenSourceChanges() {
        final List<GitLabGroupProtectedEnvironmentCreateDeployAccessLevel> source = new ArrayList<>(List.of(
                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreateDeployAccessLevel()));
        final GitLabGroupProtectedEnvironmentCreatePayload value =
                GitLabGroupProtectedEnvironmentCreatePayloadBuilder.builder(
                                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreatePayload())
                        .deployAccessLevels(source)
                        .build();

        source.clear();

        assertThat(value.deployAccessLevels())
                .isEqualTo(List.of(
                        GroupLevelProtectedEnvironmentsCatalogFixtures
                                .groupProtectedEnvironmentCreateDeployAccessLevel()));
    }

    @Test
    void constructor_shouldCopyApprovalRules_whenSourceChanges() {
        final List<GitLabGroupProtectedEnvironmentCreateApprovalRule> source = new ArrayList<>(
                List.of(GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreateApprovalRule()));
        final GitLabGroupProtectedEnvironmentCreatePayload value =
                GitLabGroupProtectedEnvironmentCreatePayloadBuilder.builder(
                                GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreatePayload())
                        .approvalRules(source)
                        .build();

        source.clear();

        assertThat(value.approvalRules())
                .isEqualTo(List.of(
                        GroupLevelProtectedEnvironmentsCatalogFixtures.groupProtectedEnvironmentCreateApprovalRule()));
    }
}
