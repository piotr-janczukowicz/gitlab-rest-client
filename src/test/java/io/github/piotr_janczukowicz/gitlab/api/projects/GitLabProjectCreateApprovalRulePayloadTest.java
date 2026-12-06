package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateApprovalRulePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectCreateApprovalRulePayloadBuilder builder =
                GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .users(source)
                .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .userIds(source)
                .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroups_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .groups(source)
                .build();

        source.clear();

        assertThat(value.groups()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .groupIds(source)
                .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .usernames(source)
                .build();

        source.clear();

        assertThat(value.usernames()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyProtectedBranchIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .protectedBranchIds(source)
                .build();

        source.clear();

        assertThat(value.protectedBranchIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyScanners_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .scanners(source)
                .build();

        source.clear();

        assertThat(value.scanners()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopySeverityLevels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .severityLevels(source)
                .build();

        source.clear();

        assertThat(value.severityLevels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyVulnerabilityStates_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalRulePayload value = GitLabProjectCreateApprovalRulePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectCreateApprovalRulePayload())
                .vulnerabilityStates(source)
                .build();

        source.clear();

        assertThat(value.vulnerabilityStates()).isEqualTo(List.of("item-0"));
    }
}
