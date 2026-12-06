package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder {

    private GitLabApplicationSettingBranchProtectionMergeAccessLevel accessLevel;

    private GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder() {}

    public static GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder() {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder();
    }

    public static GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder(final GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMerge from) {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder accessLevel(final GitLabApplicationSettingBranchProtectionMergeAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMerge build() {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMerge(accessLevel);
    }
}
