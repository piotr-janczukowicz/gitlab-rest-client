package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder {

    private Boolean enabled;
    private String preset;
    private Map<String, Object> customValues;

    private GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder() {}

    public static GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder builder() {
        return new GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder();
    }

    public static GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder builder(final GitLabSettingsUpdateVscodeExtensionMarketplace from) {
        return new GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder()
                .enabled(from.enabled())
                .preset(from.preset())
                .customValues(from.customValues());
    }

    public GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder preset(final String preset) {
        this.preset = preset;
        return this;
    }

    public GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder customValues(final Map<String, Object> customValues) {
        this.customValues = customValues;
        return this;
    }

    public GitLabSettingsUpdateVscodeExtensionMarketplace build() {
        return new GitLabSettingsUpdateVscodeExtensionMarketplace(enabled, preset, customValues);
    }
}
