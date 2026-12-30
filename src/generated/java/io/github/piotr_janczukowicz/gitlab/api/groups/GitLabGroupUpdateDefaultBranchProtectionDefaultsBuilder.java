package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder {

    private List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush;
    private Boolean allowForcePush;
    private List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge;
    private Boolean codeOwnerApprovalRequired;
    private Boolean developerCanInitialPush;

    private GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder() {}

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder builder() {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder();
    }

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder builder(final GitLabGroupUpdateDefaultBranchProtectionDefaults from) {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder()
                .allowedToPush(from.allowedToPush())
                .allowForcePush(from.allowForcePush())
                .allowedToMerge(from.allowedToMerge())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired())
                .developerCanInitialPush(from.developerCanInitialPush());
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder allowedToPush(final List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder allowedToMerge(final List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder developerCanInitialPush(final Boolean developerCanInitialPush) {
        this.developerCanInitialPush = developerCanInitialPush;
        return this;
    }

    public GitLabGroupUpdateDefaultBranchProtectionDefaults build() {
        return new GitLabGroupUpdateDefaultBranchProtectionDefaults(allowedToPush, allowForcePush, allowedToMerge, codeOwnerApprovalRequired, developerCanInitialPush);
    }
}
