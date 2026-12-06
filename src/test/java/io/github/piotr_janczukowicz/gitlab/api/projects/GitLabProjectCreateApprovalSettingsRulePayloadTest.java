package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateApprovalSettingsRulePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectCreateApprovalSettingsRulePayloadBuilder builder =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .users(source)
                        .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .userIds(source)
                        .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroups_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .groups(source)
                        .build();

        source.clear();

        assertThat(value.groups()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .groupIds(source)
                        .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .usernames(source)
                        .build();

        source.clear();

        assertThat(value.usernames()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyProtectedBranchIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .protectedBranchIds(source)
                        .build();

        source.clear();

        assertThat(value.protectedBranchIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyScanners_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .scanners(source)
                        .build();

        source.clear();

        assertThat(value.scanners()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopySeverityLevels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .severityLevels(source)
                        .build();

        source.clear();

        assertThat(value.severityLevels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyVulnerabilityStates_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectCreateApprovalSettingsRulePayload value =
                GitLabProjectCreateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateApprovalSettingsRulePayload())
                        .vulnerabilityStates(source)
                        .build();

        source.clear();

        assertThat(value.vulnerabilityStates()).isEqualTo(List.of("item-0"));
    }
}
