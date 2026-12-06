package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder {

    private GitLabSettingsUpdateBranchProtectionPushAccessLevel accessLevel;

    private GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder() {}

    public static GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder builder() {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder();
    }

    public static GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder builder(final GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush from) {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder accessLevel(final GitLabSettingsUpdateBranchProtectionPushAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush build() {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush(accessLevel);
    }
}
