package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder {

    private GitLabGroupDetailBranchProtectionMergeAccessLevel accessLevel;

    private GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder() {}

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder() {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder();
    }

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder(final GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMerge from) {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder accessLevel(final GitLabGroupDetailBranchProtectionMergeAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMerge build() {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMerge(accessLevel);
    }
}
