package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectApprovalSettingsBuilder {

    private List<GitLabProjectApprovalSettingRule> rules;
    private Integer fallbackApprovalsRequired;

    private GitLabProjectApprovalSettingsBuilder() {}

    public static GitLabProjectApprovalSettingsBuilder builder() {
        return new GitLabProjectApprovalSettingsBuilder();
    }

    public static GitLabProjectApprovalSettingsBuilder builder(final GitLabProjectApprovalSettings from) {
        return new GitLabProjectApprovalSettingsBuilder()
                .rules(from.rules())
                .fallbackApprovalsRequired(from.fallbackApprovalsRequired());
    }

    public GitLabProjectApprovalSettingsBuilder rules(final List<GitLabProjectApprovalSettingRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabProjectApprovalSettingsBuilder fallbackApprovalsRequired(final Integer fallbackApprovalsRequired) {
        this.fallbackApprovalsRequired = fallbackApprovalsRequired;
        return this;
    }

    public GitLabProjectApprovalSettings build() {
        return new GitLabProjectApprovalSettings(rules, fallbackApprovalsRequired);
    }
}
