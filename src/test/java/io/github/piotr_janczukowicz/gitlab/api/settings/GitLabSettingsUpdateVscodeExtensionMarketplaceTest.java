package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateVscodeExtensionMarketplaceTest {

    @Test
    void constructor_shouldLeaveCustomValuesNull_whenCustomValuesIsNull() {
        final GitLabSettingsUpdateVscodeExtensionMarketplace value =
                GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder.builder(
                                SettingsCatalogFixtures.settingsUpdateVscodeExtensionMarketplace())
                        .customValues(null)
                        .build();

        assertThat(value.customValues()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomValuesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabSettingsUpdateVscodeExtensionMarketplace value =
                GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder.builder(
                                SettingsCatalogFixtures.settingsUpdateVscodeExtensionMarketplace())
                        .customValues(values)
                        .build();

        assertThat(value.customValues()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomValues_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabSettingsUpdateVscodeExtensionMarketplace value =
                GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder.builder(
                                SettingsCatalogFixtures.settingsUpdateVscodeExtensionMarketplace())
                        .customValues(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.customValues()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
