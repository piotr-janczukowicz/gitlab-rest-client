package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder {

    private GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel accessLevel;

    private GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder() {}

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder() {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder();
    }

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder(final GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge from) {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder accessLevel(final GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge build() {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge(accessLevel);
    }
}
