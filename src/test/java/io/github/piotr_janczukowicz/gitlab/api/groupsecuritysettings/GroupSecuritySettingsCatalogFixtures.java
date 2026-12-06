package io.github.piotr_janczukowicz.gitlab.api.groupsecuritysettings;

import java.util.List;

public final class GroupSecuritySettingsCatalogFixtures {

    private GroupSecuritySettingsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupSecuritySettingsUpdatePayload groupSecuritySettingsUpdatePayload() {
        return GitLabGroupSecuritySettingsUpdatePayloadBuilder.builder()
                .secretPushProtectionEnabled(true)
                .projectsToExclude(List.of(3_000_000_000L))
                .build();
    }
}
