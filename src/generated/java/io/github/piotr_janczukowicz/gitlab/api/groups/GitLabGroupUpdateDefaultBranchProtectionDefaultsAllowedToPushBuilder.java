package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder {

    private GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel accessLevel;

    private GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder() {}

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder builder() {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder();
    }

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder builder(final GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush from) {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder accessLevel(final GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush build() {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush(accessLevel);
    }
}
