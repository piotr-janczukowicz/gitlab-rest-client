package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateDuoTest {

    @Test
    void constructor_shouldCopyDuoNamespaceAccessRules_whenSourceChanges() {
        final List<GitLabSettingsUpdateDuoNamespaceAccessRule> source =
                new ArrayList<>(List.of(SettingsCatalogFixtures.settingsUpdateDuoNamespaceAccessRule()));
        final GitLabSettingsUpdateDuo value = GitLabSettingsUpdateDuoBuilder.builder(
                        SettingsCatalogFixtures.settingsUpdateDuo())
                .duoNamespaceAccessRules(source)
                .build();

        source.clear();

        assertThat(value.duoNamespaceAccessRules())
                .isEqualTo(List.of(SettingsCatalogFixtures.settingsUpdateDuoNamespaceAccessRule()));
    }
}
