package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder {

    private List<GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush;
    private Boolean allowForcePush;
    private List<GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge;
    private Boolean codeOwnerApprovalRequired;
    private Boolean developerCanInitialPush;

    private GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder() {}

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder builder() {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder();
    }

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder builder(final GitLabGroupDetailDefaultBranchProtectionDefaults from) {
        return new GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder()
                .allowedToPush(from.allowedToPush())
                .allowForcePush(from.allowForcePush())
                .allowedToMerge(from.allowedToMerge())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired())
                .developerCanInitialPush(from.developerCanInitialPush());
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder allowedToPush(final List<GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder allowedToMerge(final List<GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder developerCanInitialPush(final Boolean developerCanInitialPush) {
        this.developerCanInitialPush = developerCanInitialPush;
        return this;
    }

    public GitLabGroupDetailDefaultBranchProtectionDefaults build() {
        return new GitLabGroupDetailDefaultBranchProtectionDefaults(allowedToPush, allowForcePush, allowedToMerge, codeOwnerApprovalRequired, developerCanInitialPush);
    }
}
