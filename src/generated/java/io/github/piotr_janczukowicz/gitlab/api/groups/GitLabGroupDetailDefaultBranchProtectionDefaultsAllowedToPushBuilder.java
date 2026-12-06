package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder {

    private GitLabGroupDetailBranchProtectionPushAccessLevel accessLevel;

    private GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder() {}

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder builder() {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder();
    }

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder builder(final GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPush from) {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder accessLevel(final GitLabGroupDetailBranchProtectionPushAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPush build() {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPush(accessLevel);
    }
}
