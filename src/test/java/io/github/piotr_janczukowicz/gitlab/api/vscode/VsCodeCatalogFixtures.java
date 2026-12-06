package io.github.piotr_janczukowicz.gitlab.api.vscode;

import java.util.Map;

public final class VsCodeCatalogFixtures {

    private VsCodeCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabApiVsCodeSettingsEntitiesVsCodeManifest apiVsCodeSettingsEntitiesVsCodeManifest() {
        return GitLabApiVsCodeSettingsEntitiesVsCodeManifestBuilder.builder()
                .latest(Map.of("key", "value"))
                .session("1")
                .build();
    }

    public static GitLabApiVsCodeSettingsEntitiesVsCodeSetting apiVsCodeSettingsEntitiesVsCodeSetting() {
        return GitLabApiVsCodeSettingsEntitiesVsCodeSettingBuilder.builder()
                .content("content")
                .machines("machines")
                .version("version")
                .machineId("machineId")
                .build();
    }

    public static GitLabApiVsCodeSettingsEntitiesVsCodeSettingReference
            apiVsCodeSettingsEntitiesVsCodeSettingReference() {
        return GitLabApiVsCodeSettingsEntitiesVsCodeSettingReferenceBuilder.builder()
                .url("url")
                .created("created")
                .build();
    }
}
