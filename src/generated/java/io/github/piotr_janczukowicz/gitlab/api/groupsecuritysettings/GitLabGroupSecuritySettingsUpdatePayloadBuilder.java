package io.github.piotr_janczukowicz.gitlab.api.groupsecuritysettings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupSecuritySettingsUpdatePayloadBuilder {

    private boolean secretPushProtectionEnabled;
    private List<Long> projectsToExclude;

    private GitLabGroupSecuritySettingsUpdatePayloadBuilder() {}

    public static GitLabGroupSecuritySettingsUpdatePayloadBuilder builder() {
        return new GitLabGroupSecuritySettingsUpdatePayloadBuilder();
    }

    public static GitLabGroupSecuritySettingsUpdatePayloadBuilder builder(final GitLabGroupSecuritySettingsUpdatePayload from) {
        return new GitLabGroupSecuritySettingsUpdatePayloadBuilder()
                .secretPushProtectionEnabled(from.secretPushProtectionEnabled())
                .projectsToExclude(from.projectsToExclude());
    }

    public GitLabGroupSecuritySettingsUpdatePayloadBuilder secretPushProtectionEnabled(final boolean secretPushProtectionEnabled) {
        this.secretPushProtectionEnabled = secretPushProtectionEnabled;
        return this;
    }

    public GitLabGroupSecuritySettingsUpdatePayloadBuilder projectsToExclude(final List<Long> projectsToExclude) {
        this.projectsToExclude = projectsToExclude;
        return this;
    }

    public GitLabGroupSecuritySettingsUpdatePayload build() {
        return new GitLabGroupSecuritySettingsUpdatePayload(secretPushProtectionEnabled, projectsToExclude);
    }
}
