package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetApprovalSettingsFilterBuilder {

    private String targetBranch;

    private GitLabProjectGetApprovalSettingsFilterBuilder() {}

    public static GitLabProjectGetApprovalSettingsFilterBuilder builder() {
        return new GitLabProjectGetApprovalSettingsFilterBuilder();
    }

    public static GitLabProjectGetApprovalSettingsFilterBuilder builder(final GitLabProjectGetApprovalSettingsFilter from) {
        return new GitLabProjectGetApprovalSettingsFilterBuilder()
                .targetBranch(from.targetBranch());
    }

    public GitLabProjectGetApprovalSettingsFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectGetApprovalSettingsFilter build() {
        return new GitLabProjectGetApprovalSettingsFilter(targetBranch);
    }
}
