package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder {

    private List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush;
    private Boolean allowForcePush;
    private List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge;
    private Boolean codeOwnerApprovalRequired;
    private Boolean developerCanInitialPush;

    private GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder() {}

    public static GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder builder() {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder();
    }

    public static GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder builder(final GitLabSettingsUpdateDefaultBranchProtectionDefaults from) {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder()
                .allowedToPush(from.allowedToPush())
                .allowForcePush(from.allowForcePush())
                .allowedToMerge(from.allowedToMerge())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired())
                .developerCanInitialPush(from.developerCanInitialPush());
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder allowedToPush(final List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush) {
        this.allowedToPush = allowedToPush;
        return this;
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder allowedToMerge(final List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge) {
        this.allowedToMerge = allowedToMerge;
        return this;
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder developerCanInitialPush(final Boolean developerCanInitialPush) {
        this.developerCanInitialPush = developerCanInitialPush;
        return this;
    }

    public GitLabSettingsUpdateDefaultBranchProtectionDefaults build() {
        return new GitLabSettingsUpdateDefaultBranchProtectionDefaults(allowedToPush, allowForcePush, allowedToMerge, codeOwnerApprovalRequired, developerCanInitialPush);
    }
}
