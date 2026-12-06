package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder {

    private GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel accessLevel;

    private GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder() {}

    public static GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder() {
        return new GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder();
    }

    public static GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder builder(final GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge from) {
        return new GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeBuilder accessLevel(final GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge build() {
        return new GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge(accessLevel);
    }
}
