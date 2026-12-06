package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectProtectedEnvironmentCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectProtectedEnvironmentCreatePayloadBuilder builder =
                GitLabProjectProtectedEnvironmentCreatePayloadBuilder.builder(
                                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenDeployAccessLevelsIsNull() {
        final GitLabProjectProtectedEnvironmentCreatePayloadBuilder builder =
                GitLabProjectProtectedEnvironmentCreatePayloadBuilder.builder(
                                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload())
                        .deployAccessLevels(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("deployAccessLevels");
    }

    @Test
    void constructor_shouldCopyDeployAccessLevels_whenSourceChanges() {
        final List<GitLabProjectProtectedEnvironmentCreateDeployAccessLevel> source = new ArrayList<>(
                List.of(ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreateDeployAccessLevel()));
        final GitLabProjectProtectedEnvironmentCreatePayload value =
                GitLabProjectProtectedEnvironmentCreatePayloadBuilder.builder(
                                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload())
                        .deployAccessLevels(source)
                        .build();

        source.clear();

        assertThat(value.deployAccessLevels())
                .isEqualTo(List.of(
                        ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreateDeployAccessLevel()));
    }

    @Test
    void constructor_shouldCopyApprovalRules_whenSourceChanges() {
        final List<GitLabProjectProtectedEnvironmentCreateApprovalRule> source = new ArrayList<>(
                List.of(ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreateApprovalRule()));
        final GitLabProjectProtectedEnvironmentCreatePayload value =
                GitLabProjectProtectedEnvironmentCreatePayloadBuilder.builder(
                                ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreatePayload())
                        .approvalRules(source)
                        .build();

        source.clear();

        assertThat(value.approvalRules())
                .isEqualTo(
                        List.of(ProtectedEnvironmentsCatalogFixtures.projectProtectedEnvironmentCreateApprovalRule()));
    }
}
