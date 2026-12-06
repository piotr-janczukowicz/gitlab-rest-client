package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder {

    private List<GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush;
    private Boolean allowForcePush;
    private List<GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge;
    private Boolean codeOwnerApprovalRequired;
    private Boolean developerCanInitialPush;

    private GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder() {}

    public static GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder builder() {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder();
    }

    public static GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder builder(final GitLabApplicationSettingDefaultBranchProtectionDefaults from) {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder()
                .allowedToPush(from.allowedToPush())
                .allowForcePush(from.allowForcePush())
                .allowedToMerge(from.allowedToMerge())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired())
                .developerCanInitialPush(from.developerCanInitialPush());
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder allowedToPush(final List<GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder allowedToMerge(final List<GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder developerCanInitialPush(final Boolean developerCanInitialPush) {
        this.developerCanInitialPush = developerCanInitialPush;
        return this;
    }

    public GitLabApplicationSettingDefaultBranchProtectionDefaults build() {
        return new GitLabApplicationSettingDefaultBranchProtectionDefaults(allowedToPush, allowForcePush, allowedToMerge, codeOwnerApprovalRequired, developerCanInitialPush);
    }
}
