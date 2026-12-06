package io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecuritySettingsUpdatePayloadBuilder {

    private Boolean secretPushProtectionEnabled;
    private Boolean preReceiveSecretDetectionEnabled;
    private Boolean fastDependencyPathsEnabled;

    private GitLabProjectSecuritySettingsUpdatePayloadBuilder() {}

    public static GitLabProjectSecuritySettingsUpdatePayloadBuilder builder() {
        return new GitLabProjectSecuritySettingsUpdatePayloadBuilder();
    }

    public static GitLabProjectSecuritySettingsUpdatePayloadBuilder builder(final GitLabProjectSecuritySettingsUpdatePayload from) {
        return new GitLabProjectSecuritySettingsUpdatePayloadBuilder()
                .secretPushProtectionEnabled(from.secretPushProtectionEnabled())
                .preReceiveSecretDetectionEnabled(from.preReceiveSecretDetectionEnabled())
                .fastDependencyPathsEnabled(from.fastDependencyPathsEnabled());
    }

    public GitLabProjectSecuritySettingsUpdatePayloadBuilder secretPushProtectionEnabled(final Boolean secretPushProtectionEnabled) {
        this.secretPushProtectionEnabled = secretPushProtectionEnabled;
        return this;
    }

    public GitLabProjectSecuritySettingsUpdatePayloadBuilder preReceiveSecretDetectionEnabled(final Boolean preReceiveSecretDetectionEnabled) {
        this.preReceiveSecretDetectionEnabled = preReceiveSecretDetectionEnabled;
        return this;
    }

    public GitLabProjectSecuritySettingsUpdatePayloadBuilder fastDependencyPathsEnabled(final Boolean fastDependencyPathsEnabled) {
        this.fastDependencyPathsEnabled = fastDependencyPathsEnabled;
        return this;
    }

    public GitLabProjectSecuritySettingsUpdatePayload build() {
        return new GitLabProjectSecuritySettingsUpdatePayload(secretPushProtectionEnabled, preReceiveSecretDetectionEnabled, fastDependencyPathsEnabled);
    }
}
