package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder {

    private GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel accessLevel;

    private GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder() {}

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder() {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder();
    }

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder(final GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge from) {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder accessLevel(final GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge build() {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge(accessLevel);
    }
}
