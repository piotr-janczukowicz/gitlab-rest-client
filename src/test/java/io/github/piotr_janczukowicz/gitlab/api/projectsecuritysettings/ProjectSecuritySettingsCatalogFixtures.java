package io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings;

public final class ProjectSecuritySettingsCatalogFixtures {

    private ProjectSecuritySettingsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectSecuritySettingsUpdatePayload projectSecuritySettingsUpdatePayload() {
        return GitLabProjectSecuritySettingsUpdatePayloadBuilder.builder()
                .secretPushProtectionEnabled(true)
                .build();
    }
}
