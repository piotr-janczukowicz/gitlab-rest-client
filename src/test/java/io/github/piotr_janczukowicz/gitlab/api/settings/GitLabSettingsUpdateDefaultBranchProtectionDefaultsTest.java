package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateDefaultBranchProtectionDefaultsTest {

    @Test
    void constructor_shouldCopyAllowedToPush_whenSourceChanges() {
        final List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush> source = new ArrayList<>(
                List.of(SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaultsAllowedToPush()));
        final GitLabSettingsUpdateDefaultBranchProtectionDefaults value =
                GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder.builder(
                                SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaults())
                        .allowedToPush(source)
                        .build();

        source.clear();

        assertThat(value.allowedToPush())
                .isEqualTo(
                        List.of(SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaultsAllowedToPush()));
    }

    @Test
    void constructor_shouldCopyAllowedToMerge_whenSourceChanges() {
        final List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge> source = new ArrayList<>(
                List.of(SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge()));
        final GitLabSettingsUpdateDefaultBranchProtectionDefaults value =
                GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder.builder(
                                SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaults())
                        .allowedToMerge(source)
                        .build();

        source.clear();

        assertThat(value.allowedToMerge())
                .isEqualTo(
                        List.of(SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge()));
    }
}
