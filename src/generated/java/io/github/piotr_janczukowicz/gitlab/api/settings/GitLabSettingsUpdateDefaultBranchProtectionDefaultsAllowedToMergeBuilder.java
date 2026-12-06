package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder {

    private GitLabSettingsUpdateBranchProtectionMergeAccessLevel accessLevel;

    private GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder() {}

    public static GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder() {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder();
    }

    public static GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder(final GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge from) {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder accessLevel(final GitLabSettingsUpdateBranchProtectionMergeAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge build() {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge(accessLevel);
    }
}
