package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder {

    private GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel accessLevel;

    private GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder() {}

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder builder() {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder();
    }

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder builder(final GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush from) {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder accessLevel(final GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush build() {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush(accessLevel);
    }
}
