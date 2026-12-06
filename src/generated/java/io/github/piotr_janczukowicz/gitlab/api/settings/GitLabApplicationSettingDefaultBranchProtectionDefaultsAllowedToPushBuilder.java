package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder {

    private GitLabApplicationSettingBranchProtectionPushAccessLevel accessLevel;

    private GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder() {}

    public static GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder builder() {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder();
    }

    public static GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder builder(final GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPush from) {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder accessLevel(final GitLabApplicationSettingBranchProtectionPushAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPush build() {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPush(accessLevel);
    }
}
