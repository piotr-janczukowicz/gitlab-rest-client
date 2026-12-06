package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder {

    private GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel accessLevel;

    private GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder() {}

    public static GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder builder() {
        return new GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder();
    }

    public static GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder builder(final GitLabGroupDefaultBranchProtectionDefaultsAllowedToPush from) {
        return new GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushBuilder accessLevel(final GitLabGroupDefaultBranchProtectionDefaultsAllowedToPushAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupDefaultBranchProtectionDefaultsAllowedToPush build() {
        return new GitLabGroupDefaultBranchProtectionDefaultsAllowedToPush(accessLevel);
    }
}
