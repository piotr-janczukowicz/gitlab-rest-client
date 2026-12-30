package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder {

    private List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush;
    private Boolean allowForcePush;
    private List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge;
    private Boolean codeOwnerApprovalRequired;
    private Boolean developerCanInitialPush;

    private GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder() {}

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder builder() {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder();
    }

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder builder(final GitLabGroupCreateDefaultBranchProtectionDefaults from) {
        return new GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder()
                .allowedToPush(from.allowedToPush())
                .allowForcePush(from.allowForcePush())
                .allowedToMerge(from.allowedToMerge())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired())
                .developerCanInitialPush(from.developerCanInitialPush());
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder allowedToPush(final List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder allowedToMerge(final List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder developerCanInitialPush(final Boolean developerCanInitialPush) {
        this.developerCanInitialPush = developerCanInitialPush;
        return this;
    }

    public GitLabGroupCreateDefaultBranchProtectionDefaults build() {
        return new GitLabGroupCreateDefaultBranchProtectionDefaults(allowedToPush, allowForcePush, allowedToMerge, codeOwnerApprovalRequired, developerCanInitialPush);
    }
}
