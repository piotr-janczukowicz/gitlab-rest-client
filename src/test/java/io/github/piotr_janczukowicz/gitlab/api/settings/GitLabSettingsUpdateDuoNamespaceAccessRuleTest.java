package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateDuoNamespaceAccessRuleTest {

    @Test
    void constructor_shouldRefuseNull_whenFeaturesIsNull() {
        final GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder builder =
                GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder.builder(
                                SettingsCatalogFixtures.settingsUpdateDuoNamespaceAccessRule())
                        .features(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("features");
    }

    @Test
    void constructor_shouldCopyFeatures_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabSettingsUpdateDuoNamespaceAccessRule value =
                GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder.builder(
                                SettingsCatalogFixtures.settingsUpdateDuoNamespaceAccessRule())
                        .features(source)
                        .build();

        source.clear();

        assertThat(value.features()).isEqualTo(List.of("item-0"));
    }
}
