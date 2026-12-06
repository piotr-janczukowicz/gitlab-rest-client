package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectUpdateApprovalSettingsRulePayloadTest {

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .users(source)
                        .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .userIds(source)
                        .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroups_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .groups(source)
                        .build();

        source.clear();

        assertThat(value.groups()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .groupIds(source)
                        .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .usernames(source)
                        .build();

        source.clear();

        assertThat(value.usernames()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyProtectedBranchIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .protectedBranchIds(source)
                        .build();

        source.clear();

        assertThat(value.protectedBranchIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyScanners_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .scanners(source)
                        .build();

        source.clear();

        assertThat(value.scanners()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopySeverityLevels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .severityLevels(source)
                        .build();

        source.clear();

        assertThat(value.severityLevels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyVulnerabilityStates_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectUpdateApprovalSettingsRulePayload value =
                GitLabProjectUpdateApprovalSettingsRulePayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateApprovalSettingsRulePayload())
                        .vulnerabilityStates(source)
                        .build();

        source.clear();

        assertThat(value.vulnerabilityStates()).isEqualTo(List.of("item-0"));
    }
}
