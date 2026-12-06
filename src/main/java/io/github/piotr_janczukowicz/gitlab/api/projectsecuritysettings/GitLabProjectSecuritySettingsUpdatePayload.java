package io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSecuritySettingsUpdatePayload(
        @Nullable Boolean secretPushProtectionEnabled,
        @Deprecated @Nullable Boolean preReceiveSecretDetectionEnabled,
        @Deprecated @Nullable Boolean fastDependencyPathsEnabled) {
    public GitLabProjectSecuritySettingsUpdatePayload {
        if (secretPushProtectionEnabled == null
                && preReceiveSecretDetectionEnabled == null
                && fastDependencyPathsEnabled == null) {
            throw new IllegalArgumentException(
                    "at least one of secretPushProtectionEnabled, preReceiveSecretDetectionEnabled or fastDependencyPathsEnabled is required");
        }
    }
}
